package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Product
import com.example.ui.theme.HabeebyBadgeGold
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyEmeraldLight
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldAccent
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyGoldLight
import com.example.ui.theme.HabeebySaleRed
import com.example.ui.theme.HabeebyTabbyGreen
import com.example.ui.theme.HabeebyTamaraOrange
import java.util.Locale

@Composable
fun HabeebyTopBar(
    currentEmirate: String,
    onLocationClick: () -> Unit,
    wishlistCount: Int,
    cartCount: Int,
    onWishlistClick: () -> Unit,
    onCartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = HabeebyEmeraldDark,
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Habeeby Brand Wordmark & UAE Flag
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.testTag("brand_logo_row")
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(HabeebyGold, HabeebyGoldDark)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "H",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = HabeebyEmeraldDark,
                            fontSize = 20.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "HABEEBY",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                color = HabeebyGold,
                                fontSize = 18.sp,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = Color(0x33FFFFFF)
                            ) {
                                Text(
                                    text = "🇦🇪 UAE",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = "حبيبي • Luxury Fashion & Oud",
                            color = Color(0xFFC7D5CF),
                            fontSize = 10.sp
                        )
                    }
                }

                // Wishlist and Cart Badges
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onWishlistClick,
                        modifier = Modifier.testTag("topbar_wishlist_button")
                    ) {
                        BadgedBox(
                            badge = {
                                if (wishlistCount > 0) {
                                    Badge(
                                        containerColor = HabeebyGold,
                                        contentColor = HabeebyEmeraldDark
                                    ) {
                                        Text(wishlistCount.toString(), fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (wishlistCount > 0) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Wishlist",
                                tint = HabeebyGold
                            )
                        }
                    }

                    IconButton(
                        onClick = onCartClick,
                        modifier = Modifier.testTag("topbar_cart_button")
                    ) {
                        BadgedBox(
                            badge = {
                                if (cartCount > 0) {
                                    Badge(
                                        containerColor = HabeebyGold,
                                        contentColor = HabeebyEmeraldDark
                                    ) {
                                        Text(cartCount.toString(), fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingBag,
                                contentDescription = "Shopping Bag",
                                tint = HabeebyGold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Location Bar ("Deliver to: Dubai, Downtown (Same-Day Delivery)")
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onLocationClick() }
                    .testTag("location_selector_bar"),
                color = Color(0xFF144638)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location",
                            tint = HabeebyGoldAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Deliver to: ",
                            color = Color(0xFFB0C4BC),
                            fontSize = 12.sp
                        )
                        Text(
                            text = "$currentEmirate • Express Delivery",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Change Location",
                        tint = HabeebyGoldAccent,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PromoHeroBanner(
    onShopNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    var bannerIndex by remember { mutableIntStateOf(0) }

    val banners = listOf(
        Triple(
            "EID & AUTUMN LUXURY",
            "Up to 25% OFF with code: HABEEBY20",
            "Exclusive Taif Roses, Royal Cambodian Oud & Haute Abayas"
        ),
        Triple(
            "EXPRESS 3-HOUR DUBAI",
            "Same-day luxury hand delivery",
            "Complimentary luxury gold signature gift wrapping"
        ),
        Triple(
            "SPLIT IN 4 WITH TABBY",
            "0% Interest • No Hidden Fees",
            "Shop today, pay across 4 easy monthly installments"
        )
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .testTag("promo_hero_banner"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = if (bannerIndex == 0) listOf(
                            HabeebyEmeraldDark,
                            Color(0xFF1E4637),
                            Color(0xFF11261E)
                        )
                        else if (bannerIndex == 1) listOf(
                            Color(0xFF2B1D0E),
                            Color(0xFF4A3419),
                            Color(0xFF1E1408)
                        )
                        else listOf(
                            Color(0xFF152A2E),
                            Color(0xFF1F484E),
                            Color(0xFF0F1E21)
                        )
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
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = HabeebyGold.copy(alpha = 0.2f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyGold)
                    ) {
                        Text(
                            text = banners[bannerIndex].first,
                            color = HabeebyGoldLight,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    // Indicator dots
                    Row {
                        banners.indices.forEach { index ->
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 2.dp)
                                    .size(if (index == bannerIndex) 16.dp else 6.dp, 6.dp)
                                    .clip(CircleShape)
                                    .background(if (index == bannerIndex) HabeebyGold else Color.White.copy(alpha = 0.3f))
                                    .clickable { bannerIndex = index }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = banners[bannerIndex].second,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = banners[bannerIndex].third,
                    color = Color(0xFFE0E7E4),
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onShopNow,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HabeebyGold,
                            contentColor = HabeebyEmeraldDark
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("hero_shop_now_button")
                    ) {
                        Text(
                            text = "Explore Collection",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }

                    Text(
                        text = "Swipe to view more ›",
                        color = HabeebyGoldAccent,
                        fontSize = 11.sp,
                        modifier = Modifier.clickable {
                            bannerIndex = (bannerIndex + 1) % banners.size
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    isWishlisted: Boolean,
    onProductClick: () -> Unit,
    onWishlistToggle: () -> Unit,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onProductClick() }
            .testTag("product_card_${product.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // Artwork Image Box with Wishlist Button & Badges
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) {
                ProductArtwork(
                    imageType = product.imageType,
                    modifier = Modifier.fillMaxSize()
                )

                // Badges top left
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (product.isBestseller) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = HabeebyGold,
                            shadowElevation = 2.dp
                        ) {
                            Text(
                                text = "BESTSELLER",
                                color = HabeebyEmeraldDark,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (product.isSale && product.discountPercent > 0) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = HabeebySaleRed,
                            shadowElevation = 2.dp
                        ) {
                            Text(
                                text = "-${product.discountPercent}%",
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (product.isNew) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = HabeebyEmerald,
                            shadowElevation = 2.dp
                        ) {
                            Text(
                                text = "NEW",
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Wishlist Icon Top Right
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.9f))
                        .clickable { onWishlistToggle() }
                        .testTag("wishlist_toggle_${product.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Wishlist",
                        tint = if (isWishlisted) HabeebySaleRed else HabeebyGoldDark,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Product Details
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Text(
                    text = product.brand.uppercase(Locale.getDefault()),
                    color = HabeebyGoldDark,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = product.title,
                    color = HabeebyEmeraldDark,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Serif,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 17.sp,
                    modifier = Modifier.height(34.dp)
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Rating & Review Count
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = HabeebyGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "${product.rating}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = HabeebyEmeraldDark
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "(${product.reviewCount})",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Price and Add to Bag
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "AED ",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = HabeebyEmerald
                            )
                            Text(
                                text = String.format(Locale.US, "%.0f", product.priceAed),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = HabeebyEmeraldDark
                            )
                        }
                        if (product.originalPriceAed != null) {
                            Text(
                                text = "AED ${String.format(Locale.US, "%.0f", product.originalPriceAed)}",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                    }

                    // Quick Add to Cart Button
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(HabeebyEmerald)
                            .clickable { onAddToCart() }
                            .testTag("quick_add_cart_${product.id}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingBag,
                            contentDescription = "Add to Bag",
                            tint = HabeebyGoldLight,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Tabby 4-installment micro note
                val installment = product.priceAed / 4.0
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "or 4x AED ${String.format(Locale.US, "%.1f", installment)} with ",
                        fontSize = 9.sp,
                        color = Color(0xFF6B7B75)
                    )
                    Surface(
                        shape = RoundedCornerShape(2.dp),
                        color = HabeebyTabbyGreen.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "tabby",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0C6B52),
                            modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TrustPerksRow(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFF7F4EC),
        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TrustPerkItem(
                icon = Icons.Default.Verified,
                title = "100% Authentic",
                subtitle = "UAE Certified"
            )
            TrustPerkItem(
                icon = Icons.Default.LocalShipping,
                title = "Same-Day DXB",
                subtitle = "Express Handover"
            )
            TrustPerkItem(
                icon = Icons.Default.Lock,
                title = "Secure Pay",
                subtitle = "Tabby / Apple Pay"
            )
        }
    }
}

@Composable
private fun TrustPerkItem(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(HabeebyEmerald.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = HabeebyEmerald,
                modifier = Modifier.size(16.dp)
            )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Column {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                color = HabeebyEmeraldDark
            )
            Text(
                text = subtitle,
                fontSize = 9.sp,
                color = Color(0xFF6B7B75)
            )
        }
    }
}
