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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyEmeraldLight
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldAccent
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyGoldLight
import com.example.ui.theme.HabeebyTabbyGreen
import com.example.ui.viewmodel.ChatMessage
import com.example.ui.viewmodel.HabeebyViewModel

@Composable
fun AccountScreen(
    viewModel: HabeebyViewModel,
    modifier: Modifier = Modifier
) {
    val addresses by viewModel.addresses.collectAsState()
    val isArabic by viewModel.isArabicLanguage.collectAsState()
    val currency by viewModel.selectedCurrency.collectAsState()

    var showConciergeChat by remember { mutableStateOf(false) }
    var showAddressManager by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFBFBF9))
            .testTag("account_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // VIP Profile Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(HabeebyEmeraldDark, Color(0xFF193B2F), Color(0xFF0F241C))
                            )
                        )
                        .border(1.dp, HabeebyGold.copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(CircleShape)
                                        .background(Brush.linearGradient(listOf(HabeebyGold, HabeebyGoldDark))),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "AK",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 20.sp,
                                        color = HabeebyEmeraldDark,
                                        fontFamily = FontFamily.Serif
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = "Asad Khan",
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "asad.khan@habeeby.vip",
                                        fontSize = 12.sp,
                                        color = Color(0xFFBDD0C9)
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = HabeebyGold.copy(alpha = 0.2f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyGold)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = HabeebyGold,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "GOLD VIP",
                                        color = HabeebyGold,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Divider(color = Color.White.copy(alpha = 0.15f))

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Habeeby Pearls", color = Color(0xFFBDD0C9), fontSize = 11.sp)
                                Text("4,850 Pts", color = HabeebyGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            }
                            Column {
                                Text("VIP Benefit", color = Color(0xFFBDD0C9), fontSize = 11.sp)
                                Text("Free Same-Day DXB", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            }
                            Column {
                                Text("Personal Curator", color = Color(0xFFBDD0C9), fontSize = 11.sp)
                                Text("Assigned", color = HabeebyGold, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }
        }

        // Account Services Group
        item {
            AccountSection(title = "Shopping & Preferences") {
                AccountOptionRow(
                    icon = Icons.Default.LocationOn,
                    title = "Saved UAE Addresses",
                    subtitle = "${addresses.size} addresses configured",
                    onClick = { showAddressManager = true }
                )
                Divider(color = HabeebyChampagneBorder)
                AccountOptionRow(
                    icon = Icons.Default.Payments,
                    title = "Currency Preference",
                    subtitle = "$currency (United Arab Emirates Dirham)",
                    onClick = { showCurrencyDialog = true }
                )
                Divider(color = HabeebyChampagneBorder)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = null,
                            tint = HabeebyEmerald,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (isArabic) "Language: العربية" else "Language: English",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = HabeebyEmeraldDark
                            )
                            Text(
                                text = "Toggle Arabic / English interface",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                        }
                    }
                    Switch(
                        checked = isArabic,
                        onCheckedChange = { viewModel.isArabicLanguage.value = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = HabeebyGold,
                            checkedTrackColor = HabeebyEmerald
                        )
                    )
                }
            }
        }

        // VIP Concierge & Support Group
        item {
            AccountSection(title = "VIP Concierge & Client Care") {
                AccountOptionRow(
                    icon = Icons.Default.HeadsetMic,
                    title = "24/7 Habeeby VIP Concierge",
                    subtitle = "Live chat with your personal fragrance stylist",
                    badge = "ACTIVE",
                    onClick = { showConciergeChat = true }
                )
                Divider(color = HabeebyChampagneBorder)
                AccountOptionRow(
                    icon = Icons.Default.Shield,
                    title = "100% Authenticity Guarantee",
                    subtitle = "UAE Ministry of Economy certified luxury products",
                    onClick = { viewModel.showNotification("All products are 100% direct from verified master houses.") }
                )
                Divider(color = HabeebyChampagneBorder)
                AccountOptionRow(
                    icon = Icons.Default.Call,
                    title = "Dubai Concierge Phone",
                    subtitle = "+971 4 800 HABEEBY (800-4223329)",
                    onClick = { viewModel.showNotification("Calling Habeeby Dubai Client Care (+971 4 800 HABEEBY)") }
                )
            }
        }

        // About & Version
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "HABEEBY UAE • LUXURY REDEFINED",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = HabeebyGoldDark,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Version 2.4.0 (Dubai, United Arab Emirates)",
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }
    }

    // Live Concierge Chat Modal
    if (showConciergeChat) {
        ConciergeChatDialog(
            viewModel = viewModel,
            onClose = { showConciergeChat = false }
        )
    }

    // Address Manager Modal
    if (showAddressManager) {
        SavedAddressesDialog(
            viewModel = viewModel,
            onClose = { showAddressManager = false }
        )
    }

    // Currency Switcher Dialog
    if (showCurrencyDialog) {
        CurrencySelectorDialog(
            currentCurrency = currency,
            onSelect = {
                viewModel.selectedCurrency.value = it
                showCurrencyDialog = false
            },
            onDismiss = { showCurrencyDialog = false }
        )
    }
}

@Composable
private fun AccountSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column {
        Text(
            text = title,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = HabeebyEmeraldDark,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
        ) {
            Column {
                content()
            }
        }
    }
}

@Composable
private fun AccountOptionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    badge: String? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = HabeebyEmerald,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        color = HabeebyEmeraldDark
                    )
                    if (badge != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(3.dp),
                            color = HabeebyTabbyGreen.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = badge,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0C6B52),
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color.Gray,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
fun ConciergeChatDialog(
    viewModel: HabeebyViewModel,
    onClose: () -> Unit
) {
    val messages by viewModel.conciergeMessages.collectAsState()
    var inputText by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f)),
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(580.dp),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFBFBF9))
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Header
                    Surface(
                        color = HabeebyEmeraldDark,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(HabeebyGold),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.HeadsetMic,
                                        contentDescription = null,
                                        tint = HabeebyEmeraldDark,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "Habeeby VIP Concierge",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = "Online • 24/7 Dubai Luxury Support",
                                        color = HabeebyGoldAccent,
                                        fontSize = 10.sp
                                    )
                                }
                            }
                            IconButton(onClick = onClose) {
                                Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                            }
                        }
                    }

                    // Messages List
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(messages) { msg ->
                            val isUser = msg.isFromUser
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(
                                        topStart = 12.dp,
                                        topEnd = 12.dp,
                                        bottomStart = if (isUser) 12.dp else 2.dp,
                                        bottomEnd = if (isUser) 2.dp else 12.dp
                                    ),
                                    color = if (isUser) HabeebyEmerald else Color.White,
                                    border = if (isUser) null else androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder),
                                    shadowElevation = 1.dp,
                                    modifier = Modifier.widthIn(max = 280.dp)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Text(
                                            text = msg.sender,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isUser) HabeebyGoldLight else HabeebyGoldDark
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = msg.message,
                                            fontSize = 12.sp,
                                            color = if (isUser) Color.White else HabeebyEmeraldDark,
                                            lineHeight = 16.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Input field
                    Surface(
                        color = Color.White,
                        shadowElevation = 4.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = inputText,
                                onValueChange = { inputText = it },
                                placeholder = { Text("Ask about fragrance notes, sizing, delivery...", fontSize = 12.sp) },
                                singleLine = true,
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(HabeebyEmerald)
                                    .clickable {
                                        if (inputText.isNotBlank()) {
                                            viewModel.sendConciergeMessage(inputText)
                                            inputText = ""
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Send, contentDescription = "Send", tint = HabeebyGoldLight, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SavedAddressesDialog(
    viewModel: HabeebyViewModel,
    onClose: () -> Unit
) {
    val addresses by viewModel.addresses.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f)),
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(0.92f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Saved UAE Addresses",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = HabeebyEmeraldDark
                        )
                        IconButton(onClick = onClose, modifier = Modifier.size(24.dp)) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(
                        modifier = Modifier.height(260.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(addresses) { addr ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFFAF9F6),
                                border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(addr.label, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = HabeebyEmeraldDark)
                                        Text("${addr.fullName} • ${addr.phone}", fontSize = 11.sp, color = Color.DarkGray)
                                        Text("${addr.buildingOrVilla}, ${addr.street}, ${addr.area}, ${addr.emirate}", fontSize = 11.sp, color = Color.Gray)
                                    }
                                    IconButton(
                                        onClick = { viewModel.deleteAddress(addr.id) },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", tint = Color.Gray)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = { showAddDialog = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HabeebyEmerald,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("+ Add New UAE Address", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddNewAddressDialog(
            onDismiss = { showAddDialog = false },
            onSave = { newAddr ->
                viewModel.addNewAddress(newAddr)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun CurrencySelectorDialog(
    currentCurrency: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val currencies = listOf(
        "AED" to "United Arab Emirates Dirham (د.إ)",
        "SAR" to "Saudi Riyal (ر.س)",
        "USD" to "US Dollar ($)"
    )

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
                modifier = Modifier.fillMaxWidth(0.85f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Select Currency",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = HabeebyEmeraldDark
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    currencies.forEach { (code, name) ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onSelect(code) },
                            color = if (currentCurrency == code) Color(0xFFF3F8F6) else Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (currentCurrency == code) HabeebyEmerald else HabeebyChampagneBorder
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(code, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = HabeebyEmeraldDark)
                                    Text(name, fontSize = 11.sp, color = Color.Gray)
                                }
                                if (currentCurrency == code) {
                                    Icon(Icons.Default.Verified, contentDescription = null, tint = HabeebyEmerald, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
