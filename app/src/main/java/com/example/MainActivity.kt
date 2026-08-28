package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.HabeebyTopBar
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CheckoutSheet
import com.example.ui.screens.ExploreCatalogScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OrdersScreen
import com.example.ui.screens.ProductDetailSheet
import com.example.ui.screens.WishlistScreen
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyTheme
import com.example.ui.viewmodel.HabeebyViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabeebyTheme {
                val viewModel: HabeebyViewModel = viewModel()
                HabeebyApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun HabeebyApp(
    viewModel: HabeebyViewModel,
    modifier: Modifier = Modifier
) {
    val selectedTab by viewModel.selectedTab.collectAsState()
    val currentEmirate by viewModel.currentEmirate.collectAsState()
    val wishlistProductIds by viewModel.wishlistProductIds.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val selectedProduct by viewModel.selectedProduct.collectAsState()
    val userNotification by viewModel.userNotification.collectAsState()

    var showLocationSelector by remember { mutableStateOf(false) }
    var showCheckoutSheet by remember { mutableStateOf(false) }
    var showOrdersScreen by remember { mutableStateOf(false) }

    val totalCartCount = cartItems.sumOf { it.quantity }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(userNotification) {
        userNotification?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.dismissNotification()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(HabeebyEmeraldDark)
            .statusBarsPadding()
            .testTag("habeeby_main_app")
    ) {
        Scaffold(
            topBar = {
                HabeebyTopBar(
                    currentEmirate = currentEmirate,
                    onLocationClick = { showLocationSelector = true },
                    wishlistCount = wishlistProductIds.size,
                    cartCount = totalCartCount,
                    onWishlistClick = { viewModel.setSelectedTab(2) },
                    onCartClick = { viewModel.setSelectedTab(3) }
                )
            },
            bottomBar = {
                HabeebyBottomNavigationBar(
                    selectedTab = selectedTab,
                    onTabSelected = { tab ->
                        showOrdersScreen = false
                        viewModel.setSelectedTab(tab)
                    },
                    wishlistCount = wishlistProductIds.size,
                    cartCount = totalCartCount
                )
            },
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.padding(bottom = 70.dp)
                ) { data ->
                    Snackbar(
                        containerColor = HabeebyEmeraldDark,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(data.visuals.message, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    }
                }
            },
            containerColor = Color(0xFFFBFBF9)
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showOrdersScreen) {
                    OrdersScreen(viewModel = viewModel)
                } else {
                    when (selectedTab) {
                        0 -> HomeScreen(viewModel = viewModel)
                        1 -> ExploreCatalogScreen(viewModel = viewModel)
                        2 -> WishlistScreen(viewModel = viewModel)
                        3 -> CartScreen(
                            viewModel = viewModel,
                            onProceedToCheckout = { showCheckoutSheet = true }
                        )
                        4 -> AccountScreen(viewModel = viewModel)
                    }
                }
            }
        }

        // Product Detail Full Modal Sheet
        AnimatedVisibility(
            visible = selectedProduct != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
        ) {
            selectedProduct?.let { product ->
                ProductDetailSheet(
                    product = product,
                    viewModel = viewModel,
                    onClose = { viewModel.closeProductDetails() }
                )
            }
        }

        // Checkout Sheet
        AnimatedVisibility(
            visible = showCheckoutSheet,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
        ) {
            CheckoutSheet(
                viewModel = viewModel,
                onClose = { showCheckoutSheet = false },
                onOrderSuccessViewTracking = {
                    showCheckoutSheet = false
                    showOrdersScreen = true
                    viewModel.setSelectedTab(4)
                }
            )
        }

        // UAE Emirate Location Selector Modal
        if (showLocationSelector) {
            LocationSelectorDialog(
                currentEmirate = currentEmirate,
                onSelectEmirate = { emirate ->
                    viewModel.setEmirate(emirate)
                    showLocationSelector = false
                    viewModel.showNotification("Delivery location set to $emirate")
                },
                onDismiss = { showLocationSelector = false }
            )
        }
    }
}

@Composable
fun HabeebyBottomNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    wishlistCount: Int,
    cartCount: Int,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier
            .navigationBarsPadding()
            .testTag("habeeby_bottom_navigation"),
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        val items = listOf(
            Triple(0, "Home", Icons.Outlined.Home to Icons.Default.Home),
            Triple(1, "Catalog", Icons.Outlined.GridView to Icons.Default.GridView),
            Triple(2, "Wishlist", Icons.Default.FavoriteBorder to Icons.Default.Favorite),
            Triple(3, "Bag", Icons.Outlined.ShoppingBag to Icons.Default.ShoppingBag),
            Triple(4, "VIP Account", Icons.Default.PersonOutline to Icons.Default.Person)
        )

        items.forEach { (index, label, icons) ->
            val isSelected = selectedTab == index
            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(index) },
                icon = {
                    when (index) {
                        2 -> BadgedBox(
                            badge = {
                                if (wishlistCount > 0) {
                                    Badge(
                                        containerColor = HabeebyGold,
                                        contentColor = HabeebyEmeraldDark
                                    ) {
                                        Text("$wishlistCount", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isSelected) icons.second else icons.first,
                                contentDescription = label
                            )
                        }
                        3 -> BadgedBox(
                            badge = {
                                if (cartCount > 0) {
                                    Badge(
                                        containerColor = HabeebyGold,
                                        contentColor = HabeebyEmeraldDark
                                    ) {
                                        Text("$cartCount", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isSelected) icons.second else icons.first,
                                contentDescription = label
                            )
                        }
                        else -> Icon(
                            imageVector = if (isSelected) icons.second else icons.first,
                            contentDescription = label
                        )
                    }
                },
                label = {
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = HabeebyEmerald,
                    selectedTextColor = HabeebyEmerald,
                    unselectedIconColor = Color(0xFF6B7B75),
                    unselectedTextColor = Color(0xFF6B7B75),
                    indicatorColor = HabeebyGold.copy(alpha = 0.2f)
                ),
                modifier = Modifier.testTag("nav_tab_$index")
            )
        }
    }
}

@Composable
fun LocationSelectorDialog(
    currentEmirate: String,
    onSelectEmirate: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val emirates = listOf(
        "Dubai, Downtown" to "3-Hour Same Day Express Available",
        "Dubai, Marina & JBR" to "3-Hour Same Day Express Available",
        "Dubai, Palm Jumeirah" to "3-Hour Same Day Express Available",
        "Abu Dhabi, Corniche & Al Reem" to "Next-Day Insured Luxury Handover",
        "Abu Dhabi, Saadiyat Island" to "Next-Day Insured Luxury Handover",
        "Sharjah, Al Majaz" to "Same-Day / Next-Day Delivery",
        "Ajman, Marina" to "Next-Day Delivery across UAE",
        "Ras Al Khaimah" to "Next-Day Delivery across UAE",
        "Fujairah" to "Next-Day Delivery across UAE",
        "Umm Al Quwain" to "Next-Day Delivery across UAE"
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
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .clickable(enabled = false) {},
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = HabeebyEmerald,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Select UAE Delivery Destination",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = HabeebyEmeraldDark
                            )
                        }
                        IconButton(onClick = onDismiss, modifier = Modifier.size(24.dp)) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    LazyColumn(
                        modifier = Modifier.height(300.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(emirates) { (locName, speedNote) ->
                            val isSelected = currentEmirate == locName
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { onSelectEmirate(locName) },
                                color = if (isSelected) Color(0xFFF3F8F6) else Color(0xFFFAF9F6),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) HabeebyEmerald else HabeebyChampagneBorder
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) HabeebyEmerald else Color.LightGray)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = locName,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = HabeebyEmeraldDark
                                        )
                                        Text(
                                            text = speedNote,
                                            fontSize = 10.sp,
                                            color = if (speedNote.contains("3-Hour")) HabeebyGoldDark else Color.Gray
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
