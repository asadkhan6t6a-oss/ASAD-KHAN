package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.data.model.Address
import com.example.data.model.CartItem
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.data.model.WishlistItem

@Entity(tableName = "cart_items")
data class CartEntity(
    @PrimaryKey val id: String,
    val productId: String,
    val title: String,
    val brand: String,
    val priceAed: Double,
    val originalPriceAed: Double?,
    val selectedSize: String,
    val selectedColor: String?,
    val quantity: Int,
    val imageType: String
) {
    fun toCartItem(): CartItem = CartItem(
        id = id,
        productId = productId,
        title = title,
        brand = brand,
        priceAed = priceAed,
        originalPriceAed = originalPriceAed,
        selectedSize = selectedSize,
        selectedColor = selectedColor,
        quantity = quantity,
        imageType = imageType
    )

    companion object {
        fun fromCartItem(item: CartItem): CartEntity = CartEntity(
            id = item.id,
            productId = item.productId,
            title = item.title,
            brand = item.brand,
            priceAed = item.priceAed,
            originalPriceAed = item.originalPriceAed,
            selectedSize = item.selectedSize,
            selectedColor = item.selectedColor,
            quantity = item.quantity,
            imageType = item.imageType
        )
    }
}

@Entity(tableName = "wishlist_items")
data class WishlistEntity(
    @PrimaryKey val productId: String,
    val addedAt: Long
) {
    fun toWishlistItem(): WishlistItem = WishlistItem(productId = productId, addedAt = addedAt)

    companion object {
        fun fromWishlistItem(item: WishlistItem): WishlistEntity =
            WishlistEntity(productId = item.productId, addedAt = item.addedAt)
    }
}

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val id: String,
    val orderNumber: String,
    val date: String,
    val itemCount: Int,
    val itemTitlesRaw: String, // Comma separated
    val subtotalAed: Double,
    val discountAed: Double,
    val shippingAed: Double,
    val vatAed: Double,
    val totalAed: Double,
    val statusName: String,
    val paymentMethod: String,
    val deliveryAddress: String,
    val trackingNumber: String
) {
    fun toOrder(): Order = Order(
        id = id,
        orderNumber = orderNumber,
        date = date,
        itemCount = itemCount,
        itemTitles = itemTitlesRaw.split("|||").filter { it.isNotBlank() },
        subtotalAed = subtotalAed,
        discountAed = discountAed,
        shippingAed = shippingAed,
        vatAed = vatAed,
        totalAed = totalAed,
        status = try { OrderStatus.valueOf(statusName) } catch (e: Exception) { OrderStatus.CONFIRMED },
        paymentMethod = paymentMethod,
        deliveryAddress = deliveryAddress,
        trackingNumber = trackingNumber
    )

    companion object {
        fun fromOrder(order: Order): OrderEntity = OrderEntity(
            id = order.id,
            orderNumber = order.orderNumber,
            date = order.date,
            itemCount = order.itemCount,
            itemTitlesRaw = order.itemTitles.joinToString("|||"),
            subtotalAed = order.subtotalAed,
            discountAed = order.discountAed,
            shippingAed = order.shippingAed,
            vatAed = order.vatAed,
            totalAed = order.totalAed,
            statusName = order.status.name,
            paymentMethod = order.paymentMethod,
            deliveryAddress = order.deliveryAddress,
            trackingNumber = order.trackingNumber
        )
    }
}

@Entity(tableName = "addresses")
data class AddressEntity(
    @PrimaryKey val id: String,
    val label: String,
    val fullName: String,
    val phone: String,
    val street: String,
    val buildingOrVilla: String,
    val area: String,
    val emirate: String,
    val isDefault: Boolean
) {
    fun toAddress(): Address = Address(
        id = id,
        label = label,
        fullName = fullName,
        phone = phone,
        street = street,
        buildingOrVilla = buildingOrVilla,
        area = area,
        emirate = emirate,
        isDefault = isDefault
    )

    companion object {
        fun fromAddress(address: Address): AddressEntity = AddressEntity(
            id = address.id,
            label = address.label,
            fullName = address.fullName,
            phone = address.phone,
            street = address.street,
            buildingOrVilla = address.buildingOrVilla,
            area = address.area,
            emirate = address.emirate,
            isDefault = address.isDefault
        )
    }
}
