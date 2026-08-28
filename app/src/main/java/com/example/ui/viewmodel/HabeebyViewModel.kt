package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.HabeebyDatabase
import com.example.data.model.Address
import com.example.data.model.CartItem
import com.example.data.model.Category
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.data.model.Product
import com.example.data.model.PromoCode
import com.example.data.repository.HabeebyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class ChatMessage(
    val id: String,
    val sender: String,
    val message: String,
    val time: String,
    val isFromUser: Boolean
)

class HabeebyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HabeebyRepository

    init {
        val db = HabeebyDatabase.getDatabase(application)
        repository = HabeebyRepository(
            cartDao = db.cartDao(),
            wishlistDao = db.wishlistDao(),
            orderDao = db.orderDao(),
            addressDao = db.addressDao()
        )
    }

    // Categories
    val categories: List<Category> = repository.getCategories()
    val availablePromoCodes: List<PromoCode> = repository.getPromoCodes()

    // Navigation & Screen selection
    private val _selectedTab = MutableStateFlow(0) // 0: Home, 1: Explore/Catalog, 2: Wishlist, 3: Cart, 4: Account
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    fun setSelectedTab(tab: Int) {
        _selectedTab.value = tab
    }

    // Filter & Search State
    val searchQuery = MutableStateFlow("")
    val selectedCategoryId = MutableStateFlow("all")
    val selectedSortOption = MutableStateFlow("popular") // popular, price_low, price_high, rating
    val maxPriceFilter = MutableStateFlow(2000f)

    // Current Emirate / Location
    val currentEmirate = MutableStateFlow("Dubai, Downtown")

    fun setEmirate(emirate: String) {
        currentEmirate.value = emirate
    }

    // Currency & Language
    val selectedCurrency = MutableStateFlow("AED")
    val isArabicLanguage = MutableStateFlow(false)

    // Active Promo Code
    val appliedPromoCode = MutableStateFlow<PromoCode?>(null)
    val promoError = MutableStateFlow<String?>(null)

    // Product Detail Sheet / Modal
    val selectedProduct = MutableStateFlow<Product?>(null)
    val selectedSizeOption = MutableStateFlow("")
    val selectedColorOption = MutableStateFlow<String?>(null)
    val quantityToAdd = MutableStateFlow(1)

    fun openProductDetails(product: Product) {
        selectedProduct.value = product
        selectedSizeOption.value = product.sizes.firstOrNull() ?: "Standard"
        selectedColorOption.value = product.colors.firstOrNull()
        quantityToAdd.value = 1
    }

    fun closeProductDetails() {
        selectedProduct.value = null
    }

    // Cart Items from Room
    val cartItems: StateFlow<List<CartItem>> = repository.cartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Wishlist from Room
    val wishlistProductIds: StateFlow<Set<String>> = repository.wishlistProductIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    // Orders from Room
    val orders: StateFlow<List<Order>> = repository.orders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Addresses from Room
    val addresses: StateFlow<List<Address>> = repository.addresses
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Filtered Products
    val allProducts = repository.getProducts()

    val filteredProducts: StateFlow<List<Product>> = combine(
        searchQuery,
        selectedCategoryId,
        selectedSortOption,
        maxPriceFilter
    ) { query, categoryId, sort, maxPrice ->
        var list = allProducts.filter { product ->
            val matchesCategory = (categoryId == "all") || (product.category == categoryId)
            val matchesQuery = query.isBlank() ||
                    product.title.contains(query, ignoreCase = true) ||
                    product.brand.contains(query, ignoreCase = true) ||
                    product.subcategory.contains(query, ignoreCase = true) ||
                    product.description.contains(query, ignoreCase = true)
            val matchesPrice = product.priceAed <= maxPrice
            matchesCategory && matchesQuery && matchesPrice
        }

        when (sort) {
            "price_low" -> list.sortedBy { it.priceAed }
            "price_high" -> list.sortedByDescending { it.priceAed }
            "rating" -> list.sortedByDescending { it.rating }
            else -> list.sortedByDescending { if (it.isBestseller) 1 else 0 }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), allProducts)

    // Cart Calculations
    val cartSubtotal: StateFlow<Double> = cartItems.combine(appliedPromoCode) { items, _ ->
        items.sumOf { it.priceAed * it.quantity }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val cartDiscount: StateFlow<Double> = combine(cartSubtotal, appliedPromoCode) { subtotal, promo ->
        if (promo != null && subtotal >= promo.minSpendAed) {
            subtotal * (promo.discountPercent / 100.0)
        } else {
            0.0
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val cartShipping: StateFlow<Double> = cartSubtotal.combine(appliedPromoCode) { subtotal, promo ->
        if (subtotal == 0.0) 0.0
        else if (subtotal >= 250.0 || promo?.code == "DUBAIEXPRESS") 0.0
        else 25.0 // Flat UAE shipping fee under AED 250
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val cartVat: StateFlow<Double> = combine(cartSubtotal, cartDiscount) { subtotal, discount ->
        val taxable = (subtotal - discount).coerceAtLeast(0.0)
        taxable * 0.05 // UAE 5% VAT
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val cartTotal: StateFlow<Double> = combine(
        cartSubtotal, cartDiscount, cartShipping, cartVat
    ) { subtotal, discount, shipping, vat ->
        if (subtotal == 0.0) 0.0
        else (subtotal - discount + shipping + vat).coerceAtLeast(0.0)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    // Notification toast / Snack feedback
    val userNotification = MutableStateFlow<String?>(null)

    fun showNotification(msg: String) {
        userNotification.value = msg
    }

    fun dismissNotification() {
        userNotification.value = null
    }

    // Cart actions
    fun addToCart(product: Product, size: String = "100 ml", color: String? = null, quantity: Int = 1) {
        viewModelScope.launch {
            repository.addToCart(product, size, color, quantity)
            showNotification("Added \"${product.title}\" to Bag")
        }
    }

    fun updateCartQuantity(cartItemId: String, newQty: Int) {
        viewModelScope.launch {
            repository.updateCartQuantity(cartItemId, newQty)
        }
    }

    fun removeFromCart(cartItemId: String) {
        viewModelScope.launch {
            repository.removeFromCart(cartItemId)
        }
    }

    fun applyPromoCode(codeStr: String) {
        val trimmed = codeStr.trim().uppercase(Locale.getDefault())
        val found = availablePromoCodes.find { it.code == trimmed }
        if (found != null) {
            appliedPromoCode.value = found
            promoError.value = null
            showNotification("Promo code ${found.code} applied! (${found.discountPercent}% OFF)")
        } else {
            promoError.value = "Invalid or expired promo code"
        }
    }

    fun removePromoCode() {
        appliedPromoCode.value = null
        promoError.value = null
    }

    // Wishlist action
    fun toggleWishlist(product: Product) {
        viewModelScope.launch {
            val isCurrentlyWishlisted = wishlistProductIds.value.contains(product.id)
            repository.toggleWishlist(product.id, isCurrentlyWishlisted)
            if (isCurrentlyWishlisted) {
                showNotification("Removed from Wishlist")
            } else {
                showNotification("Saved to Wishlist")
            }
        }
    }

    // Checkout & Orders
    val checkoutSuccessOrder = MutableStateFlow<Order?>(null)

    fun placeOrder(
        address: Address,
        paymentMethod: String,
        deliverySpeed: String
    ) {
        viewModelScope.launch {
            val currentItems = cartItems.value
            if (currentItems.isEmpty()) return@launch

            val subtotal = cartSubtotal.value
            val discount = cartDiscount.value
            val shipping = if (deliverySpeed.contains("Express")) 35.0 else cartShipping.value
            val vat = cartVat.value
            val total = subtotal - discount + shipping + vat

            val orderNumber = "HBE-${(10000..99999).random()}-DXB"
            val trackingNumber = "HB-EXP-DXB-${(10000..99999).random()}"
            val dateFormat = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())
            val dateStr = dateFormat.format(Date())

            val newOrder = Order(
                id = UUID.randomUUID().toString(),
                orderNumber = orderNumber,
                date = dateStr,
                itemCount = currentItems.sumOf { it.quantity },
                itemTitles = currentItems.map { "${it.title} (${it.selectedSize}) x${it.quantity}" },
                subtotalAed = subtotal,
                discountAed = discount,
                shippingAed = shipping,
                vatAed = vat,
                totalAed = total,
                status = OrderStatus.CONFIRMED,
                paymentMethod = paymentMethod,
                deliveryAddress = "${address.buildingOrVilla}, ${address.street}, ${address.area}, ${address.emirate}",
                trackingNumber = trackingNumber
            )

            repository.placeOrder(newOrder)
            checkoutSuccessOrder.value = newOrder
            removePromoCode()
        }
    }

    fun dismissCheckoutSuccess() {
        checkoutSuccessOrder.value = null
    }

    // Address actions
    fun addNewAddress(address: Address) {
        viewModelScope.launch {
            repository.addAddress(address)
            showNotification("Address saved successfully")
        }
    }

    fun setDefaultAddress(id: String) {
        viewModelScope.launch {
            repository.setDefaultAddress(id)
        }
    }

    fun deleteAddress(id: String) {
        viewModelScope.launch {
            repository.deleteAddress(id)
        }
    }

    // Live Concierge Support Messages
    val conciergeMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage("1", "Habeeby Concierge", "Marhaba! Welcome to Habeeby UAE VIP Support. How may I assist your luxury shopping today?", "Just now", false)
        )
    )

    fun sendConciergeMessage(text: String) {
        if (text.isBlank()) return
        val userMsg = ChatMessage(UUID.randomUUID().toString(), "You", text, "Just now", true)
        conciergeMessages.value = conciergeMessages.value + userMsg

        // Automated smart luxury reply
        viewModelScope.launch {
            kotlinx.coroutines.delay(1000)
            val replyText = when {
                text.contains("perfume", ignoreCase = true) || text.contains("oud", ignoreCase = true) ->
                    "Our Private Blend Taif Rose & Cambodian Aged Oud are customer favorites with guaranteed 24-hour sillage and express same-day Dubai delivery."
                text.contains("delivery", ignoreCase = true) || text.contains("shipping", ignoreCase = true) ->
                    "We offer 3-hour express courier delivery in Dubai, and next-day insured delivery across Abu Dhabi, Sharjah, and all Emirates. Orders above AED 250 ship free!"
                text.contains("tabby", ignoreCase = true) || text.contains("installment", ignoreCase = true) ->
                    "Yes! You can split any order into 4 interest-free monthly payments with Tabby or Tamara at checkout."
                else ->
                    "Thank you for contacting Habeeby Concierge. Your personal luxury shopper is reviewing your request."
            }
            val replyMsg = ChatMessage(UUID.randomUUID().toString(), "Habeeby Concierge", replyText, "Just now", false)
            conciergeMessages.value = conciergeMessages.value + replyMsg
        }
    }
}
