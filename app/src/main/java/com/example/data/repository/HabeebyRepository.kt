package com.example.data.repository

import com.example.data.local.AddressDao
import com.example.data.local.AddressEntity
import com.example.data.local.CartDao
import com.example.data.local.CartEntity
import com.example.data.local.OrderDao
import com.example.data.local.OrderEntity
import com.example.data.local.WishlistDao
import com.example.data.local.WishlistEntity
import com.example.data.model.Address
import com.example.data.model.CartItem
import com.example.data.model.CatalogData
import com.example.data.model.Category
import com.example.data.model.Order
import com.example.data.model.Product
import com.example.data.model.PromoCode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HabeebyRepository(
    private val cartDao: CartDao,
    private val wishlistDao: WishlistDao,
    private val orderDao: OrderDao,
    private val addressDao: AddressDao
) {
    fun getCategories(): List<Category> = CatalogData.categories

    fun getProducts(): List<Product> = CatalogData.products

    fun getProductById(id: String): Product? = CatalogData.products.find { it.id == id }

    fun getPromoCodes(): List<PromoCode> = CatalogData.promoCodes

    // Cart
    val cartItems: Flow<List<CartItem>> = cartDao.getAllCartItems().map { list ->
        list.map { it.toCartItem() }
    }

    suspend fun addToCart(product: Product, size: String, color: String? = null, quantity: Int = 1) {
        val cartItemId = "${product.id}_${size}_${color ?: "none"}"
        val entity = CartEntity(
            id = cartItemId,
            productId = product.id,
            title = product.title,
            brand = product.brand,
            priceAed = product.priceAed,
            originalPriceAed = product.originalPriceAed,
            selectedSize = size,
            selectedColor = color,
            quantity = quantity,
            imageType = product.imageType
        )
        cartDao.insertOrUpdate(entity)
    }

    suspend fun updateCartQuantity(id: String, quantity: Int) {
        if (quantity <= 0) {
            cartDao.deleteById(id)
        } else {
            cartDao.updateQuantity(id, quantity)
        }
    }

    suspend fun removeFromCart(id: String) {
        cartDao.deleteById(id)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }

    // Wishlist
    val wishlistProductIds: Flow<Set<String>> = wishlistDao.getAllWishlistItems().map { list ->
        list.map { it.productId }.toSet()
    }

    suspend fun toggleWishlist(productId: String, isCurrentlyWishlisted: Boolean) {
        if (isCurrentlyWishlisted) {
            wishlistDao.deleteByProductId(productId)
        } else {
            wishlistDao.insert(WishlistEntity(productId = productId, addedAt = System.currentTimeMillis()))
        }
    }

    // Orders
    val orders: Flow<List<Order>> = orderDao.getAllOrders().map { list ->
        list.map { it.toOrder() }
    }

    suspend fun placeOrder(order: Order) {
        orderDao.insert(OrderEntity.fromOrder(order))
        cartDao.clearCart()
    }

    // Addresses
    val addresses: Flow<List<Address>> = addressDao.getAllAddresses().map { list ->
        list.map { it.toAddress() }
    }

    suspend fun addAddress(address: Address) {
        addressDao.insert(AddressEntity.fromAddress(address))
        if (address.isDefault) {
            addressDao.setDefault(address.id)
        }
    }

    suspend fun setDefaultAddress(id: String) {
        addressDao.setDefault(id)
    }

    suspend fun deleteAddress(id: String) {
        addressDao.delete(id)
    }
}
