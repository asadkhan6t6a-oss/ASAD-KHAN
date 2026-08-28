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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Fireplace
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Man
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CatalogData
import com.example.data.model.Category
import com.example.data.model.Product
import com.example.ui.components.ProductArtwork
import com.example.ui.components.ProductCard
import com.example.ui.components.PromoHeroBanner
import com.example.ui.components.TrustPerksRow
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldAccent
import com.example.ui.theme.HabeebyGoldBadge
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebySaleRed
import com.example.ui.viewmodel.HabeebyViewModel

@Composable
fun HomeScreen(
    viewModel: HabeebyViewModel,
    modifier: Modifier = Modifier
) {
    val wishlistIds by viewModel.wishlistProductIds.collectAsState()
    val allProducts = viewModel.allProducts
    val categories = viewModel.categories

    val flashSaleProducts = allProducts.filter { it.isSale }
    val bestSellerProducts = allProducts.filter { it.isBestseller }
    val newArrivals = allProducts.filter { it.isNew || it.rating >= 4.9f }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("home_screen_lazy_column"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Search trigger bar
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { viewModel.setSelectedTab(1) }
                    .testTag("home_search_trigger"),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder),
                shadowElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = HabeebyGoldDark,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Search Taif Rose, Oud, Silk Abayas, 24K Serum...",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }
            }
        }

        // Hero Promotional Banner Carousel
        item {
            PromoHeroBanner(
                onShopNow = { viewModel.setSelectedTab(1) }
            )
        }

        // Trust Perks strip
        item {
            TrustPerksRow()
        }

        // Department Categories Horizontal Row
        item {
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                PaddingHeader(
                    title = "Shop by Department",
                    actionLabel = "View All",
                    onActionClick = {
                        viewModel.selectedCategoryId.value = "all"
                        viewModel.setSelectedTab(1)
                    }
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    items(categories) { category ->
                        CategoryPillItem(
                            category = category,
                            onClick = {
                                viewModel.selectedCategoryId.value = category.id
                                viewModel.setSelectedTab(1)
                            }
                        )
                    }
                }
            }
        }

        // Flash Sale Section with Countdown
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFFAF6EE),
                border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyGold.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = HabeebySaleRed
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Timer,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "FLASH SALE",
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Ends in 04:18:22",
                                color = HabeebyEmeraldDark,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = "Up to 25% OFF",
                            color = HabeebyGoldDark,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(flashSaleProducts) { product ->
                            Box(modifier = Modifier.width(180.dp)) {
                                ProductCard(
                                    product = product,
                                    isWishlisted = wishlistIds.contains(product.id),
                                    onProductClick = { viewModel.openProductDetails(product) },
                                    onWishlistToggle = { viewModel.toggleWishlist(product) },
                                    onAddToCart = { viewModel.addToCart(product) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bestsellers in UAE
        item {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                PaddingHeader(
                    title = "Most Loved in Dubai & UAE",
                    actionLabel = "See All",
                    onActionClick = {
                        viewModel.selectedCategoryId.value = "all"
                        viewModel.setSelectedTab(1)
                    }
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(top = 10.dp)
                ) {
                    items(bestSellerProducts) { product ->
                        Box(modifier = Modifier.width(180.dp)) {
                            ProductCard(
                                product = product,
                                isWishlisted = wishlistIds.contains(product.id),
                                onProductClick = { viewModel.openProductDetails(product) },
                                onWishlistToggle = { viewModel.toggleWishlist(product) },
                                onAddToCart = { viewModel.addToCart(product) }
                            )
                        }
                    }
                }
            }
        }

        // Habeeby VIP Experience Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = HabeebyEmeraldDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = HabeebyGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "HABEEBY PEARLS VIP",
                                color = HabeebyGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Earn 5% cashback on every luxury order",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                        Text(
                            text = "Redeemable instantly at checkout across UAE.",
                            color = Color(0xFFBDD0C9),
                            fontSize = 11.sp
                        )
                    }
                    Button(
                        onClick = { viewModel.setSelectedTab(4) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HabeebyGold,
                            contentColor = HabeebyEmeraldDark
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("My Tier", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // New Arrivals & Curated Haute Couture
        item {
            Column(modifier = Modifier.padding(top = 4.dp)) {
                PaddingHeader(
                    title = "New Arrivals & Exclusives",
                    actionLabel = "Browse All",
                    onActionClick = {
                        viewModel.selectedCategoryId.value = "all"
                        viewModel.setSelectedTab(1)
                    }
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(top = 10.dp)
                ) {
                    items(newArrivals) { product ->
                        Box(modifier = Modifier.width(180.dp)) {
                            ProductCard(
                                product = product,
                                isWishlisted = wishlistIds.contains(product.id),
                                onProductClick = { viewModel.openProductDetails(product) },
                                onWishlistToggle = { viewModel.toggleWishlist(product) },
                                onAddToCart = { viewModel.addToCart(product) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PaddingHeader(
    title: String,
    actionLabel: String,
    onActionClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            color = HabeebyEmeraldDark,
            fontSize = 16.sp
        )
        Row(
            modifier = Modifier.clickable { onActionClick() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = actionLabel,
                color = HabeebyGoldDark,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.width(2.dp))
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = null,
                tint = HabeebyGoldDark,
                modifier = Modifier.size(12.dp)
            )
        }
    }
}

@Composable
fun CategoryPillItem(
    category: Category,
    onClick: () -> Unit
) {
    val icon: ImageVector = when (category.id) {
        "fragrance" -> Icons.Default.LocalFlorist
        "women" -> Icons.Default.Checkroom
        "men" -> Icons.Default.Man
        "beauty" -> Icons.Default.Spa
        "home_bakhoor" -> Icons.Default.Fireplace
        "jewelry" -> Icons.Default.Watch
        else -> Icons.Default.GridView
    }

    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .testTag("category_pill_${category.id}"),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder),
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(HabeebyEmerald.copy(alpha = 0.08f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = category.name,
                    tint = HabeebyEmerald,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = category.name,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = HabeebyEmeraldDark,
                textAlign = TextAlign.Center
            )
            Text(
                text = category.nameAr,
                fontSize = 10.sp,
                color = HabeebyGoldDark,
                textAlign = TextAlign.Center
            )
        }
    }
}
