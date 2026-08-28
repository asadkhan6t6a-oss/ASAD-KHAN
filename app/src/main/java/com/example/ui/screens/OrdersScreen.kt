package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Order
import com.example.data.model.OrderStatus
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldBadge
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyTabbyGreen
import com.example.ui.viewmodel.HabeebyViewModel
import java.util.Locale

@Composable
fun OrdersScreen(
    viewModel: HabeebyViewModel,
    modifier: Modifier = Modifier
) {
    val orders by viewModel.orders.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFBFBF9))
            .testTag("orders_screen")
    ) {
        if (orders.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(HabeebyEmerald.copy(alpha = 0.08f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalShipping,
                            contentDescription = null,
                            tint = HabeebyGoldDark,
                            modifier = Modifier.size(38.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "No Orders Placed Yet",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = HabeebyEmeraldDark
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Your active and past Habeeby luxury deliveries will be tracked here in real-time.",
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
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Start Shopping", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 90.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(orders) { order ->
                    OrderTrackingCard(
                        order = order,
                        onCopyTracking = {
                            viewModel.showNotification("Tracking number copied: ${order.trackingNumber}")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun OrderTrackingCard(
    order: Order,
    onCopyTracking: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("order_card_${order.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top Order bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = order.orderNumber,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = HabeebyEmeraldDark
                    )
                    Text(
                        text = order.date,
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = when (order.status) {
                        OrderStatus.DELIVERED -> HabeebyTabbyGreen.copy(alpha = 0.15f)
                        OrderStatus.OUT_FOR_DELIVERY -> HabeebyGoldBadge
                        else -> HabeebyEmerald.copy(alpha = 0.1f)
                    }
                ) {
                    Text(
                        text = order.status.title,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = when (order.status) {
                            OrderStatus.DELIVERED -> Color(0xFF0D6953)
                            OrderStatus.OUT_FOR_DELIVERY -> HabeebyGoldDark
                            else -> HabeebyEmerald
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Visual Progress Steps
            val steps = listOf("Confirmed", "Preparing", "Out for Delivery", "Delivered")
            val currentStepIdx = order.status.stepIndex

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                steps.indices.forEach { idx ->
                    val isCompleted = idx <= currentStepIdx
                    val isCurrent = idx == currentStepIdx

                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(
                                if (isCompleted) HabeebyEmerald else Color(0xFFE2E2E2)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(12.dp)
                            )
                        }
                    }

                    if (idx < steps.size - 1) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(3.dp)
                                .background(
                                    if (idx < currentStepIdx) HabeebyEmerald else Color(0xFFE2E2E2)
                                )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = order.status.description,
                fontSize = 11.sp,
                color = HabeebyEmeraldDark,
                fontWeight = FontWeight.Medium
            )

            Divider(
                color = HabeebyChampagneBorder,
                modifier = Modifier.padding(vertical = 10.dp)
            )

            // Items breakdown
            Text(
                text = "Items (${order.itemCount}):",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = HabeebyEmeraldDark
            )
            order.itemTitles.forEach { itemTitle ->
                Text(
                    text = "• $itemTitle",
                    fontSize = 11.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(vertical = 1.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Delivery destination & Tracking
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = HabeebyGoldDark,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = order.deliveryAddress,
                        fontSize = 11.sp,
                        color = Color.Gray,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Tracking number row
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFF7F5EE),
                modifier = Modifier.clickable { onCopyTracking() }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalShipping,
                            contentDescription = null,
                            tint = HabeebyGoldDark,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Tracking: ${order.trackingNumber}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = HabeebyEmeraldDark
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "Copy",
                        tint = HabeebyGoldDark,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Price & Payment
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Paid via ${order.paymentMethod}",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
                Text(
                    text = "AED ${String.format(Locale.US, "%.2f", order.totalAed)}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = HabeebyEmeraldDark
                )
            }
        }
    }
}
