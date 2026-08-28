package com.example.data.model

data class FragranceNotes(
    val top: String,
    val heart: String,
    val base: String
)

data class Product(
    val id: String,
    val title: String,
    val titleAr: String,
    val brand: String,
    val category: String,
    val subcategory: String,
    val priceAed: Double,
    val originalPriceAed: Double? = null,
    val rating: Float = 4.8f,
    val reviewCount: Int = 124,
    val isBestseller: Boolean = false,
    val isNew: Boolean = false,
    val isSale: Boolean = false,
    val discountPercent: Int = 0,
    val description: String,
    val fragranceNotes: FragranceNotes? = null,
    val sizes: List<String> = listOf("50 ml", "100 ml"),
    val colors: List<String> = emptyList(),
    val inStock: Boolean = true,
    val stockCount: Int = 15,
    val deliveryEstimate: String = "Same-day in Dubai • 1-2 days across UAE",
    val imageType: String = "perfume_royal",
    val tags: List<String> = listOf("Authentic", "UAE Exclusive")
)

data class Category(
    val id: String,
    val name: String,
    val nameAr: String,
    val iconName: String,
    val bannerText: String,
    val productCount: Int
)

data class CartItem(
    val id: String,
    val productId: String,
    val title: String,
    val brand: String,
    val priceAed: Double,
    val originalPriceAed: Double? = null,
    val selectedSize: String,
    val selectedColor: String? = null,
    val quantity: Int = 1,
    val imageType: String = "perfume_royal"
)

data class WishlistItem(
    val productId: String,
    val addedAt: Long = System.currentTimeMillis()
)

data class Address(
    val id: String,
    val label: String, // Home, Office, Palm Villa
    val fullName: String,
    val phone: String,
    val street: String,
    val buildingOrVilla: String,
    val area: String,
    val emirate: String, // Dubai, Abu Dhabi, Sharjah, Ajman, RAK, Fujairah, UAQ
    val isDefault: Boolean = false
)

data class Order(
    val id: String,
    val orderNumber: String,
    val date: String,
    val itemCount: Int,
    val itemTitles: List<String>,
    val subtotalAed: Double,
    val discountAed: Double,
    val shippingAed: Double,
    val vatAed: Double,
    val totalAed: Double,
    val status: OrderStatus,
    val paymentMethod: String,
    val deliveryAddress: String,
    val trackingNumber: String
)

enum class OrderStatus(val title: String, val stepIndex: Int, val description: String) {
    CONFIRMED("Order Confirmed", 0, "Your order has been placed with Habeeby Concierge"),
    PREPARING("Preparing at Dubai Hub", 1, "Carefully wrapped & packed in signature Habeeby gold box"),
    OUT_FOR_DELIVERY("Out for Delivery", 2, "Habeeby Express driver is on the way to your door"),
    DELIVERED("Delivered", 3, "Delivered safely with verified handover")
}

data class PromoCode(
    val code: String,
    val discountPercent: Int,
    val minSpendAed: Double,
    val description: String
)

data class ProductReview(
    val id: String,
    val author: String,
    val city: String,
    val rating: Float,
    val date: String,
    val comment: String,
    val verified: Boolean = true
)
