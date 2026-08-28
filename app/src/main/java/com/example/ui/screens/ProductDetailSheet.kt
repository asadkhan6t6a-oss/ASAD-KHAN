package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CatalogData
import com.example.data.model.Product
import com.example.ui.components.ProductArtwork
import com.example.ui.theme.HabeebyChampagneBorder
import com.example.ui.theme.HabeebyEmerald
import com.example.ui.theme.HabeebyEmeraldDark
import com.example.ui.theme.HabeebyGold
import com.example.ui.theme.HabeebyGoldAccent
import com.example.ui.theme.HabeebyGoldDark
import com.example.ui.theme.HabeebyGoldLight
import com.example.ui.theme.HabeebySaleRed
import com.example.ui.theme.HabeebyTabbyGreen
import com.example.ui.viewmodel.HabeebyViewModel
import java.util.Locale

@Composable
fun ProductDetailSheet(
    product: Product,
    viewModel: HabeebyViewModel,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val wishlistIds by viewModel.wishlistProductIds.collectAsState()
    val isWishlisted = wishlistIds.contains(product.id)
    val selectedSize by viewModel.selectedSizeOption.collectAsState()
    val selectedColor by viewModel.selectedColorOption.collectAsState()
    val quantity by viewModel.quantityToAdd.collectAsState()

    val installment = (product.priceAed * quantity) / 4.0

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .testTag("product_detail_sheet")
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
        ) {
            // Header Image Box with Close & Wishlist Overlay
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                ) {
                    ProductArtwork(
                        imageType = product.imageType,
                        modifier = Modifier.fillMaxSize()
                    )

                    // Top Bar overlay
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.9f))
                                .clickable { onClose() }
                                .testTag("product_detail_close_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = HabeebyEmeraldDark
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.9f))
                                    .clickable { viewModel.toggleWishlist(product) }
                                    .testTag("product_detail_wishlist_button"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Wishlist",
                                    tint = if (isWishlisted) HabeebySaleRed else HabeebyEmeraldDark
                                )
                            }
                        }
                    }
                }
            }

            // Product Details Content
            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Brand & Arabic Title
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = product.brand.uppercase(Locale.getDefault()),
                            color = HabeebyGoldDark,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                        Text(
                            text = product.titleAr,
                            color = HabeebyGoldDark,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = product.title,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = HabeebyEmeraldDark,
                        lineHeight = 26.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Rating & Verified reviews
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            repeat(5) { index ->
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = if (index < product.rating.toInt()) HabeebyGold else Color(0xFFD4AF37).copy(alpha = 0.3f),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${product.rating} (${product.reviewCount} reviews)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = HabeebyEmeraldDark
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = HabeebyEmerald.copy(alpha = 0.1f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = HabeebyEmerald,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "100% Authentic UAE",
                                    color = HabeebyEmerald,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Price Section
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "AED ${String.format(Locale.US, "%.0f", product.priceAed)}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = HabeebyEmeraldDark
                        )
                        if (product.originalPriceAed != null) {
                            Text(
                                text = "AED ${String.format(Locale.US, "%.0f", product.originalPriceAed)}",
                                fontSize = 16.sp,
                                color = Color.Gray,
                                textDecoration = TextDecoration.LineThrough
                            )
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = HabeebySaleRed
                            ) {
                                Text(
                                    text = "SAVE ${product.discountPercent}%",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = "Inclusive of 5% UAE VAT",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Tabby / Tamara Installment Widget
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFF3FAF7),
                        border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyTabbyGreen.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Split in 4 payments of ",
                                        fontSize = 12.sp,
                                        color = HabeebyEmeraldDark
                                    )
                                    Text(
                                        text = "AED ${String.format(Locale.US, "%.2f", installment)}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = HabeebyEmeraldDark
                                    )
                                }
                                Text(
                                    text = "No interest. No extra fees. Shariah compliant.",
                                    fontSize = 10.sp,
                                    color = Color(0xFF4C7567)
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = HabeebyTabbyGreen
                            ) {
                                Text(
                                    text = "tabby",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = HabeebyEmeraldDark,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Size / Volume Selection
                    if (product.sizes.isNotEmpty()) {
                        Text(
                            text = if (product.category == "fragrance") "Select Volume:" else "Select Size:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = HabeebyEmeraldDark
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            product.sizes.forEach { size ->
                                val isSelected = selectedSize == size
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isSelected) HabeebyEmerald else Color.White,
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (isSelected) HabeebyEmerald else HabeebyChampagneBorder
                                    ),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { viewModel.selectedSizeOption.value = size }
                                        .testTag("size_option_$size")
                                ) {
                                    Text(
                                        text = size,
                                        color = if (isSelected) Color.White else HabeebyEmeraldDark,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    // Description
                    Text(
                        text = "Description & Heritage",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = HabeebyEmeraldDark
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = product.description,
                        color = Color(0xFF4A5652),
                        fontSize = 13.sp,
                        lineHeight = 20.sp
                    )

                    // Fragrance Pyramid Notes (if fragrance)
                    if (product.fragranceNotes != null) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFF9F6EE),
                            border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "Fragrance Olfactory Pyramid",
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = HabeebyEmeraldDark
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                NoteRow("Top Notes", product.fragranceNotes.top)
                                NoteRow("Heart Notes", product.fragranceNotes.heart)
                                NoteRow("Base Notes", product.fragranceNotes.base)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Express Delivery Callout
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFFAF8F2)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalShipping,
                                contentDescription = null,
                                tint = HabeebyGoldDark,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Express Delivery Available",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = HabeebyEmeraldDark
                                )
                                Text(
                                    text = product.deliveryEstimate,
                                    fontSize = 11.sp,
                                    color = Color(0xFF5E6B65)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Reviews Section
                    Text(
                        text = "Verified UAE Client Reviews",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = HabeebyEmeraldDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    CatalogData.sampleReviews.forEach { review ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFFAF9F6),
                            border = androidx.compose.foundation.BorderStroke(1.dp, HabeebyChampagneBorder)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = review.author,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = HabeebyEmeraldDark
                                    )
                                    Text(
                                        text = review.city,
                                        fontSize = 10.sp,
                                        color = HabeebyGoldDark
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    repeat(5) {
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = null,
                                            tint = HabeebyGold,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = review.date,
                                        fontSize = 10.sp,
                                        color = Color.Gray
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = review.comment,
                                    fontSize = 12.sp,
                                    color = Color(0xFF333333)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Sticky Bottom Bar with Quantity & Add to Bag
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
                // Quantity Selector
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .border(1.dp, HabeebyChampagneBorder, RoundedCornerShape(8.dp))
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                ) {
                    IconButton(
                        onClick = {
                            if (quantity > 1) viewModel.quantityToAdd.value = quantity - 1
                        },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = HabeebyEmeraldDark)
                    }

                    Text(
                        text = "$quantity",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = HabeebyEmeraldDark,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    IconButton(
                        onClick = { viewModel.quantityToAdd.value = quantity + 1 },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase", tint = HabeebyEmeraldDark)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Add to Bag Button
                Button(
                    onClick = {
                        viewModel.addToCart(
                            product = product,
                            size = selectedSize,
                            color = selectedColor,
                            quantity = quantity
                        )
                        onClose()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = HabeebyEmerald,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("add_to_bag_confirm_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = null,
                        tint = HabeebyGoldLight,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Add to Bag • AED ${String.format(Locale.US, "%.0f", product.priceAed * quantity)}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun NoteRow(title: String, notes: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Text(
            text = "$title: ",
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            color = HabeebyEmeraldDark,
            modifier = Modifier.width(85.dp)
        )
        Text(
            text = notes,
            fontSize = 11.sp,
            color = Color(0xFF4D5954)
        )
    }
}
