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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocalAtm
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Address
import com.example.data.model.Order
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldAccent
import com.example.ui.theme.HabeebyGoldBadge
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyGoldLight
import com.example.ui.theme.HabeebySaleRed
import com.example.ui.theme.HabeebyTabbyGreen
import com.example.ui.viewmodel.HabeebyViewModel
import java.util.Locale
import java.util.UUID

@Composable
fun CheckoutSheet(
    viewModel: HabeebyViewModel,
    onClose: () -> Unit,
    onOrderSuccessViewTracking: () -> Unit,
    modifier: Modifier = Modifier
) {
    val addresses by viewModel.addresses.collectAsState()
    val total by viewModel.cartTotal.collectAsState()
    val subtotal by viewModel.cartSubtotal.collectAsState()
    val discount by viewModel.cartDiscount.collectAsState()
    val shipping by viewModel.cartShipping.collectAsState()
    val vat by viewModel.cartVat.collectAsState()
    val successOrder by viewModel.checkoutSuccessOrder.collectAsState()

    var selectedAddressId by remember {
        mutableStateOf(addresses.firstOrNull { it.isDefault }?.id ?: addresses.firstOrNull()?.id ?: "")
    }
    var selectedDeliverySpeed by remember { mutableStateOf("Dubai Express (3-Hour Handover)") }
    var selectedPaymentMethod by remember { mutableStateOf("Apple Pay") }
    var isGiftPackaging by remember { mutableStateOf(true) }
    var giftMessage by remember { mutableStateOf("With warmest wishes & love") }

    var showNewAddressModal by remember { mutableStateOf(false) }

    if (successOrder != null) {
        // Order Confirmation Screen
        OrderConfirmedCelebration(
            order = successOrder!!,
            onTrackOrder = {
                viewModel.dismissCheckoutSuccess()
                onOrderSuccessViewTracking()
            },
            onContinueShopping = {
                viewModel.dismissCheckoutSuccess()
                onClose()
            }
        )
    } else {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFBFBF9))
                .testTag("checkout_sheet")
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 85.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header Bar
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = onClose) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close",
                                    tint = HabeebyEmeraldDark
                                )
                            }
                            Text(
                                text = "Luxury Checkout",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = HabeebyEmeraldDark
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = HabeebyGold.copy(alpha = 0.15f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = HabeebyGoldDark,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "256-BIT SSL",
                                    color = HabeebyGoldDark,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // 1. Delivery Address Selection
                item {
                    CheckoutSectionCard(title = "1. Delivery Destination (UAE)") {
                        if (addresses.isEmpty()) {
                            Text(
                                text = "No saved addresses found. Please add one below.",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        } else {
                            addresses.forEach { addr ->
                                val isSelected = (selectedAddressId == addr.id)
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { selectedAddressId = addr.id },
                                    color = if (isSelected) Color(0xFFF3F8F6) else Color.White,
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (isSelected) HabeebyEmerald else HabeebyChampagneBorder
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { selectedAddressId = addr.id },
                                            colors = RadioButtonDefaults.colors(
                                                selectedColor = HabeebyEmerald,
                                                unselectedColor = Color.Gray
                                            )
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Column {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = addr.label,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 12.sp,
                                                    color = HabeebyEmeraldDark
                                                )
                                                if (addr.isDefault) {
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Surface(
                                                        shape = RoundedCornerShape(2.dp),
                                                        color = HabeebyGoldBadge
                                                    ) {
                                                        Text(
                                                            text = "DEFAULT",
                                                            fontSize = 9.sp,
                                                            color = HabeebyGoldDark,
                                                            fontWeight = FontWeight.Bold,
                                                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                                        )
                                                    }
                                                }
                                            }
                                            Text(
                                                text = "${addr.fullName} • ${addr.phone}",
                                                fontSize = 11.sp,
                                                color = Color.DarkGray
                                            )
                                            Text(
                                                text = "${addr.buildingOrVilla}, ${addr.street}, ${addr.area}, ${addr.emirate}",
                                                fontSize = 11.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Button(
                            onClick = { showNewAddressModal = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFF4EFE6),
                                contentColor = HabeebyEmeraldDark
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Add New UAE Address", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // 2. Delivery Speed
                item {
                    CheckoutSectionCard(title = "2. Delivery Speed & Handling") {
                        val deliveryOptions = listOf(
                            "Dubai Express (3-Hour Handover)" to "Delivered today by Habeeby White-Glove Courier (+AED 35)",
                            "Standard Next-Day UAE" to "Delivered tomorrow across Abu Dhabi, Dubai & Emirates (FREE)"
                        )

                        deliveryOptions.forEach { (title, sub) ->
                            val isSelected = selectedDeliverySpeed == title
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { selectedDeliverySpeed = title },
                                color = if (isSelected) Color(0xFFF3F8F6) else Color.White,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) HabeebyEmerald else HabeebyChampagneBorder
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { selectedDeliverySpeed = title },
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = HabeebyEmerald,
                                            unselectedColor = Color.Gray
                                        )
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text(
                                            text = title,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = HabeebyEmeraldDark
                                        )
                                        Text(
                                            text = sub,
                                            fontSize = 11.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 3. Payment Method
                item {
                    CheckoutSectionCard(title = "3. Payment Method") {
                        val methods = listOf(
                            Triple("Apple Pay", Icons.Default.PhoneAndroid, "Instant 1-tap checkout"),
                            Triple("Credit / Debit Card", Icons.Default.CreditCard, "Visa, Mastercard, AMEX"),
                            Triple("Tabby (Pay in 4)", Icons.Default.Verified, "4 interest-free payments of AED ${String.format(Locale.US, "%.2f", total / 4.0)}"),
                            Triple("Cash on Delivery (COD)", Icons.Default.LocalAtm, "Pay upon handover across UAE")
                        )

                        methods.forEach { (name, icon, subtitle) ->
                            val isSelected = selectedPaymentMethod == name
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { selectedPaymentMethod = name }
                                    .testTag("payment_option_$name"),
                                color = if (isSelected) Color(0xFFF3F8F6) else Color.White,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) HabeebyEmerald else HabeebyChampagneBorder
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { selectedPaymentMethod = name },
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = HabeebyEmerald,
                                            unselectedColor = Color.Gray
                                        )
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = null,
                                        tint = if (name.contains("Tabby")) HabeebyTabbyGreen else HabeebyEmeraldDark,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = name,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = HabeebyEmeraldDark
                                        )
                                        Text(
                                            text = subtitle,
                                            fontSize = 10.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 4. Complimentary Luxury Gift Wrapping
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFFAF6EE),
                        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyGold.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.CardGiftcard,
                                        contentDescription = null,
                                        tint = HabeebyGoldDark,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = "Complimentary Luxury Gift Box",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = HabeebyEmeraldDark
                                        )
                                        Text(
                                            text = "Signature gold satin ribbon & calligraphy gift card",
                                            fontSize = 10.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                                Checkbox(
                                    checked = isGiftPackaging,
                                    onCheckedChange = { isGiftPackaging = it },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = HabeebyEmerald,
                                        checkmarkColor = Color.White
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Sticky Bottom Pay Bar
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Grand Total",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                        Text(
                            text = "AED ${String.format(Locale.US, "%.2f", total)}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = HabeebyEmeraldDark
                        )
                    }

                    val chosenAddr = addresses.find { it.id == selectedAddressId } ?: addresses.firstOrNull()
                    Button(
                        onClick = {
                            if (chosenAddr != null) {
                                viewModel.placeOrder(
                                    address = chosenAddr,
                                    paymentMethod = selectedPaymentMethod,
                                    deliverySpeed = selectedDeliverySpeed
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HabeebyEmerald,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("confirm_place_order_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = HabeebyGoldLight,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Pay & Place Order",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }

    // Modal to Add New Address
    if (showNewAddressModal) {
        AddNewAddressDialog(
            onDismiss = { showNewAddressModal = false },
            onSave = { newAddr ->
                viewModel.addNewAddress(newAddr)
                selectedAddressId = newAddr.id
                showNewAddressModal = false
            }
        )
    }
}

@Composable
private fun CheckoutSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = title,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = HabeebyEmeraldDark
            )
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
fun OrderConfirmedCelebration(
    order: Order,
    onTrackOrder: () -> Unit,
    onContinueShopping: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF8F5))
            .padding(24.dp)
            .testTag("order_confirmed_view"),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(HabeebyEmerald),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Success",
                        tint = HabeebyGold,
                        modifier = Modifier.size(42.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Mabrook! Order Confirmed",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = HabeebyEmeraldDark
                )

                Text(
                    text = "Order Number: ${order.orderNumber}",
                    color = HabeebyGoldDark,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF7F4EC)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Paid:", fontSize = 12.sp, color = Color.Gray)
                            Text("AED ${String.format(Locale.US, "%.2f", order.totalAed)}", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = HabeebyEmeraldDark)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Payment:", fontSize = 12.sp, color = Color.Gray)
                            Text(order.paymentMethod, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = HabeebyEmeraldDark)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Delivery Tracking:", fontSize = 12.sp, color = Color.Gray)
                            Text(order.trackingNumber, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = HabeebyGoldDark)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onTrackOrder,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HabeebyEmerald,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .testTag("track_order_success_button")
                ) {
                    Icon(Icons.Default.LocalShipping, contentDescription = null, tint = HabeebyGoldLight, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Track Order Progress", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onContinueShopping,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF2ECE0),
                        contentColor = HabeebyEmeraldDark
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                ) {
                    Text("Continue Shopping", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun AddNewAddressDialog(
    onDismiss: () -> Unit,
    onSave: (Address) -> Unit
) {
    var label by remember { mutableStateOf("Villa Jumeirah") }
    var fullName by remember { mutableStateOf("Asad Khan") }
    var phone by remember { mutableStateOf("+971 50 123 4567") }
    var street by remember { mutableStateOf("Al Wasl Road") }
    var building by remember { mutableStateOf("Villa 42") }
    var area by remember { mutableStateOf("Jumeirah 2") }
    var emirate by remember { mutableStateOf("Dubai") }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable { onDismiss() },
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .clickable(enabled = false) {},
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Add UAE Delivery Address",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = HabeebyEmeraldDark
                        )
                        IconButton(onClick = onDismiss, modifier = Modifier.size(24.dp)) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }

                    OutlinedTextField(
                        value = label,
                        onValueChange = { label = it },
                        label = { Text("Address Label (e.g. Home, Office, Villa)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = { Text("Recipient Full Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("UAE Mobile Number (+971)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = street,
                        onValueChange = { street = it },
                        label = { Text("Street Name / Road") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = building,
                            onValueChange = { building = it },
                            label = { Text("Building / Villa") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = area,
                            onValueChange = { area = it },
                            label = { Text("Area / District") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    OutlinedTextField(
                        value = emirate,
                        onValueChange = { emirate = it },
                        label = { Text("Emirate (Dubai, Abu Dhabi, etc.)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            val newAddress = Address(
                                id = UUID.randomUUID().toString(),
                                label = label,
                                fullName = fullName,
                                phone = phone,
                                street = street,
                                buildingOrVilla = building,
                                area = area,
                                emirate = emirate,
                                isDefault = false
                            )
                            onSave(newAddress)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HabeebyEmerald,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp)
                    ) {
                        Text("Save Delivery Address", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}
