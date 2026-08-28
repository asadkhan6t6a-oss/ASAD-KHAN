package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CartItem
import com.example.data.model.PromoCode
import com.example.ui.components.ProductArtwork
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyGoldLight
import com.example.ui.theme.HabeebySaleRed
import com.example.ui.theme.HabeebyTabbyGreen
import com.example.ui.viewmodel.HabeebyViewModel
import java.util.Locale

@Composable
fun CartScreen(
    viewModel: HabeebyViewModel,
    onProceedToCheckout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val subtotal by viewModel.cartSubtotal.collectAsState()
    val discount by viewModel.cartDiscount.collectAsState()
    val shipping by viewModel.cartShipping.collectAsState()
    val vat by viewModel.cartVat.collectAsState()
    val total by viewModel.cartTotal.collectAsState()
    val appliedPromo by viewModel.appliedPromoCode.collectAsState()
    val promoError by viewModel.promoError.collectAsState()

    var promoInput by remember { mutableStateOf("") }

    val freeShippingThreshold = 250.0
    val progressToFreeShipping = (subtotal / freeShippingThreshold).coerceIn(0.0, 1.0).toFloat()
    val remainingForFreeShipping = (freeShippingThreshold - subtotal).coerceAtLeast(0.0)

    if (cartItems.isEmpty()) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFBFBF9))
                .padding(24.dp)
                .testTag("empty_cart_view"),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(HabeebyEmerald.copy(alpha = 0.08f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = null,
                        tint = HabeebyGoldDark,
                        modifier = Modifier.size(40.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Your Shopping Bag is Empty",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = HabeebyEmeraldDark
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Explore Habeeby's exclusive Taif roses, aged oud, and Dubai haute couture collections.",
                    color = Color.Gray,
                    fontSize = 13.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { viewModel.setSelectedTab(1) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HabeebyEmerald,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("empty_cart_explore_button")
                ) {
                    Text(
                        text = "Discover Collections",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFBFBF9))
                .testTag("cart_screen_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 90.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Free Shipping Meter
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF6F9F8),
                    border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.LocalShipping,
                                    contentDescription = null,
                                    tint = HabeebyEmerald,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (remainingForFreeShipping == 0.0)
                                        "You've unlocked FREE Express UAE Delivery!"
                                    else
                                        "Add AED ${String.format(Locale.US, "%.0f", remainingForFreeShipping)} more for FREE Delivery",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = HabeebyEmeraldDark
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        LinearProgressIndicator(
                            progress = { progressToFreeShipping },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = HabeebyEmerald,
                            trackColor = Color(0xFFE2ECE8)
                        )
                    }
                }
            }

            // Cart Items
            items(cartItems) { item ->
                CartItemRow(
                    item = item,
                    onIncrease = { viewModel.updateCartQuantity(item.id, item.quantity + 1) },
                    onDecrease = { viewModel.updateCartQuantity(item.id, item.quantity - 1) },
                    onDelete = { viewModel.removeFromCart(item.id) }
                )
            }

            // Promo Code Section
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Percent,
                                contentDescription = null,
                                tint = HabeebyGoldDark,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Have a Promo or VIP Code?",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = HabeebyEmeraldDark
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        if (appliedPromo != null) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = HabeebyEmerald.copy(alpha = 0.1f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyEmerald)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = HabeebyEmerald,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Column {
                                            Text(
                                                text = "${appliedPromo?.code} Applied",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 12.sp,
                                                color = HabeebyEmerald
                                            )
                                            Text(
                                                text = appliedPromo?.description ?: "",
                                                fontSize = 10.sp,
                                                color = Color.DarkGray
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = { viewModel.removePromoCode() },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Remove",
                                            tint = Color.Gray
                                        )
                                    }
                                }
                            }
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = promoInput,
                                    onValueChange = { promoInput = it },
                                    placeholder = { Text("e.g. HABEEBY20", fontSize = 12.sp) },
                                    singleLine = true,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = HabeebyEmerald,
                                        unfocusedBorderColor = HabeebyChampagneBorder
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("promo_code_input")
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = {
                                        viewModel.applyPromoCode(promoInput)
                                        promoInput = ""
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = HabeebyEmerald,
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.testTag("apply_promo_button")
                                ) {
                                    Text("Apply", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            if (promoError != null) {
                                Text(
                                    text = promoError ?: "",
                                    color = HabeebySaleRed,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Quick available promo chips
                            Text(
                                text = "Available Coupons:",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                items(viewModel.availablePromoCodes) { promo ->
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color(0xFFF9F6EE),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyGold.copy(alpha = 0.5f)),
                                        modifier = Modifier.clickable {
                                            viewModel.applyPromoCode(promo.code)
                                        }
                                    ) {
                                        Text(
                                            text = "${promo.code} (${promo.discountPercent}% OFF)",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = HabeebyGoldDark,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Order Summary Breakdown
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Order Summary",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = HabeebyEmeraldDark
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        SummaryRow("Subtotal", "AED ${String.format(Locale.US, "%.2f", subtotal)}")

                        if (discount > 0) {
                            SummaryRow(
                                "Promo Discount (${appliedPromo?.code})",
                                "- AED ${String.format(Locale.US, "%.2f", discount)}",
                                isDiscount = true
                            )
                        }

                        SummaryRow(
                            "Delivery (UAE)",
                            if (shipping == 0.0) "FREE" else "AED ${String.format(Locale.US, "%.2f", shipping)}"
                        )

                        SummaryRow(
                            "Estimated 5% UAE VAT",
                            "AED ${String.format(Locale.US, "%.2f", vat)}"
                        )

                        Divider(
                            color = HabeebyChampagneBorder,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Total Amount",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = HabeebyEmeraldDark
                                )
                                Text(
                                    text = "Inclusive of all taxes & duties",
                                    fontSize = 10.sp,
                                    color = Color.Gray
                                )
                            }
                            Text(
                                text = "AED ${String.format(Locale.US, "%.2f", total)}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = HabeebyEmeraldDark
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Checkout Button
                        Button(
                            onClick = onProceedToCheckout,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HabeebyEmerald,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("proceed_to_checkout_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = HabeebyGoldLight,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Proceed to Secure Checkout",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cart_item_${item.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Artwork thumbnail
            Box(
                modifier = Modifier
                    .size(74.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                ProductArtwork(
                    imageType = item.imageType,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Details
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.brand.uppercase(Locale.getDefault()),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = HabeebyGoldDark,
                    letterSpacing = 1.sp
                )
                Text(
                    text = item.title,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = HabeebyEmeraldDark,
                    maxLines = 1
                )
                Text(
                    text = "Size: ${item.selectedSize}",
                    fontSize = 11.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "AED ${String.format(Locale.US, "%.0f", item.priceAed)}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = HabeebyEmeraldDark
                    )
                    if (item.originalPriceAed != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "AED ${String.format(Locale.US, "%.0f", item.originalPriceAed)}",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }
                }
            }

            // Quantity buttons
            Column(horizontalAlignment = Alignment.End) {
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete",
                        tint = Color.Gray,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .border(1.dp, HabeebyChampagneBorder, RoundedCornerShape(6.dp))
                        .padding(horizontal = 4.dp)
                ) {
                    IconButton(
                        onClick = onDecrease,
                        modifier = Modifier.size(22.dp)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "-", modifier = Modifier.size(14.dp))
                    }
                    Text(
                        text = "${item.quantity}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )
                    IconButton(
                        onClick = onIncrease,
                        modifier = Modifier.size(22.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "+", modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryRow(
    title: String,
    value: String,
    isDiscount: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontSize = 12.sp,
            color = if (isDiscount) HabeebyTabbyGreen else Color(0xFF5A6662),
            fontWeight = if (isDiscount) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = value,
            fontSize = 12.sp,
            color = if (isDiscount) HabeebyTabbyGreen else HabeebyEmeraldDark,
            fontWeight = FontWeight.SemiBold
        )
    }
}
