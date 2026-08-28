package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ProductArtwork(
    imageType: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            when (imageType) {
                "perfume_royal" -> drawRoyalPerfume(w, h)
                "perfume_oud" -> drawOudPerfume(w, h)
                "perfume_saffron" -> drawSaffronPerfume(w, h)
                "perfume_musk" -> drawMuskPerfume(w, h)
                "perfume_citrus" -> drawCitrusPerfume(w, h)
                "fashion_abaya" -> drawAbaya(w, h, Color(0xFF0F382C), Color(0xFFD4AF37))
                "fashion_kaftan" -> drawKaftan(w, h)
                "fashion_gown" -> drawGown(w, h)
                "fashion_noir_abaya" -> drawAbaya(w, h, Color(0xFF141414), Color(0xFFC0A060))
                "men_kandora" -> drawKandora(w, h)
                "men_sandals" -> drawSandals(w, h)
                "men_jacket" -> drawJacket(w, h)
                "men_cufflinks" -> drawCufflinks(w, h)
                "beauty_serum" -> drawSerum(w, h)
                "beauty_mist" -> drawMist(w, h)
                "beauty_lip" -> drawLipGloss(w, h)
                "home_mabkhara" -> drawMabkhara(w, h)
                "home_bakhoor_chips" -> drawBakhoor(w, h)
                "jewel_watch" -> drawWatch(w, h)
                "jewel_necklace" -> drawNecklace(w, h)
                else -> drawRoyalPerfume(w, h)
            }
        }
    }
}

private fun DrawScope.drawRoyalPerfume(w: Float, h: Float) {
    // Backdrop gradient
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2E2214), Color(0xFF14100A)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )

    // Gold Cap
    val capWidth = w * 0.28f
    val capHeight = h * 0.16f
    drawRoundRect(
        brush = Brush.linearGradient(
            listOf(Color(0xFFFFF2B2), Color(0xFFD4AF37), Color(0xFF8C6D15))
        ),
        topLeft = Offset((w - capWidth) / 2f, h * 0.2f),
        size = Size(capWidth, capHeight),
        cornerRadius = CornerRadius(8f, 8f)
    )

    // Cap Ring
    drawRect(
        color = Color(0xFFFFE082),
        topLeft = Offset((w - capWidth * 1.15f) / 2f, h * 0.34f),
        size = Size(capWidth * 1.15f, h * 0.04f)
    )

    // Bottle Glass Body (Faceted Crystal Flacon)
    val bodyPath = Path().apply {
        moveTo(w * 0.30f, h * 0.38f)
        lineTo(w * 0.70f, h * 0.38f)
        lineTo(w * 0.78f, h * 0.78f)
        cubicTo(w * 0.76f, h * 0.84f, w * 0.68f, h * 0.85f, w * 0.50f, h * 0.85f)
        cubicTo(w * 0.32f, h * 0.85f, w * 0.24f, h * 0.84f, w * 0.22f, h * 0.78f)
        close()
    }

    drawPath(
        path = bodyPath,
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xFF8B263E), Color(0xFF531120), Color(0xFF22060C))
        )
    )
    drawPath(
        path = bodyPath,
        color = Color(0xFFD4AF37),
        style = Stroke(width = 3.5f)
    )

    // Golden Crest in Center
    drawCircle(
        brush = Brush.linearGradient(listOf(Color(0xFFFFF6D6), Color(0xFFD4AF37), Color(0xFF947313))),
        radius = w * 0.13f,
        center = Offset(w * 0.5f, h * 0.60f)
    )
    drawCircle(
        color = Color(0xFF22060C),
        radius = w * 0.10f,
        center = Offset(w * 0.5f, h * 0.60f)
    )
    // H initial
    drawLine(
        color = Color(0xFFD4AF37),
        start = Offset(w * 0.45f, h * 0.56f),
        end = Offset(w * 0.45f, h * 0.64f),
        strokeWidth = 3f
    )
    drawLine(
        color = Color(0xFFD4AF37),
        start = Offset(w * 0.55f, h * 0.56f),
        end = Offset(w * 0.55f, h * 0.64f),
        strokeWidth = 3f
    )
    drawLine(
        color = Color(0xFFD4AF37),
        start = Offset(w * 0.45f, h * 0.60f),
        end = Offset(w * 0.55f, h * 0.60f),
        strokeWidth = 3f
    )
}

private fun DrawScope.drawOudPerfume(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2C1E15), Color(0xFF0F0B07)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Traditional Tola / Crystal Dehn Vial
    val capPath = Path().apply {
        moveTo(w * 0.42f, h * 0.15f)
        lineTo(w * 0.58f, h * 0.15f)
        lineTo(w * 0.62f, h * 0.30f)
        lineTo(w * 0.38f, h * 0.30f)
        close()
    }
    drawPath(capPath, brush = Brush.linearGradient(listOf(Color(0xFFFFDF7D), Color(0xFFC99B22), Color(0xFF7A5908))))

    // Octagonal Glass Crystal
    val vialPath = Path().apply {
        moveTo(w * 0.35f, h * 0.32f)
        lineTo(w * 0.65f, h * 0.32f)
        lineTo(w * 0.74f, h * 0.50f)
        lineTo(w * 0.70f, h * 0.82f)
        lineTo(w * 0.30f, h * 0.82f)
        lineTo(w * 0.26f, h * 0.50f)
        close()
    }
    drawPath(
        vialPath,
        brush = Brush.verticalGradient(
            listOf(Color(0xFF5C3317), Color(0xFF331806), Color(0xFF1E0E03))
        )
    )
    drawPath(vialPath, color = Color(0xFFD4AF37), style = Stroke(width = 3f))

    // Golden Arabesque Filigree Lines
    drawLine(Color(0xFFE5C158), Offset(w * 0.38f, h * 0.40f), Offset(w * 0.62f, h * 0.40f), strokeWidth = 2f)
    drawLine(Color(0xFFE5C158), Offset(w * 0.34f, h * 0.55f), Offset(w * 0.66f, h * 0.55f), strokeWidth = 2f)
    drawLine(Color(0xFFE5C158), Offset(w * 0.38f, h * 0.70f), Offset(w * 0.62f, h * 0.70f), strokeWidth = 2f)
}

private fun DrawScope.drawSaffronPerfume(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2A1512), Color(0xFF100908)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Matte Obsidian Rectangular Bottle with Red Saffron Plaque
    val capWidth = w * 0.32f
    drawRoundRect(
        color = Color(0xFF1A1A1A),
        topLeft = Offset((w - capWidth) / 2f, h * 0.18f),
        size = Size(capWidth, h * 0.14f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    val bodyWidth = w * 0.54f
    drawRoundRect(
        color = Color(0xFF141414),
        topLeft = Offset((w - bodyWidth) / 2f, h * 0.34f),
        size = Size(bodyWidth, h * 0.52f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    // Saffron Gold Plaque
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFC93B2B), Color(0xFF8B180C))),
        topLeft = Offset(w * 0.30f, h * 0.45f),
        size = Size(w * 0.40f, h * 0.30f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    drawRoundRect(
        color = Color(0xFFD4AF37),
        topLeft = Offset(w * 0.30f, h * 0.45f),
        size = Size(w * 0.40f, h * 0.30f),
        cornerRadius = CornerRadius(4f, 4f),
        style = Stroke(width = 2f)
    )
}

private fun DrawScope.drawMuskPerfume(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2D2E33), Color(0xFF16181B)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Pearlescent White Oval Bottle
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE0E5E8), Color(0xFFB0B8BE))),
        topLeft = Offset(w * 0.25f, h * 0.32f),
        size = Size(w * 0.50f, h * 0.54f)
    )
    drawOval(
        color = Color(0xFFC0A060),
        topLeft = Offset(w * 0.25f, h * 0.32f),
        size = Size(w * 0.50f, h * 0.54f),
        style = Stroke(width = 2.5f)
    )
    // Silver/Gold Sphere Cap
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFFFFFF), Color(0xFFD4AF37), Color(0xFF856A18)),
            center = Offset(w * 0.46f, h * 0.22f)
        ),
        radius = w * 0.12f,
        center = Offset(w * 0.5f, h * 0.24f)
    )
}

private fun DrawScope.drawCitrusPerfume(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF332912), Color(0xFF141006)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Sunlit Amber-Gold Cylinder
    drawRoundRect(
        brush = Brush.horizontalGradient(
            listOf(Color(0xFFE89A24), Color(0xFFFFCD38), Color(0xFFB57010))
        ),
        topLeft = Offset(w * 0.28f, h * 0.35f),
        size = Size(w * 0.44f, h * 0.48f),
        cornerRadius = CornerRadius(16f, 16f)
    )
    drawRoundRect(
        color = Color(0xFF1E1E1E),
        topLeft = Offset(w * 0.38f, h * 0.18f),
        size = Size(w * 0.24f, h * 0.15f),
        cornerRadius = CornerRadius(6f, 6f)
    )
}

private fun DrawScope.drawAbaya(w: Float, h: Float, baseColor: Color, trimColor: Color) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF1D2622), Color(0xFF0D1210)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Flowing Abaya Silhouette
    val path = Path().apply {
        moveTo(w * 0.44f, h * 0.16f)
        lineTo(w * 0.56f, h * 0.16f)
        lineTo(w * 0.78f, h * 0.32f)
        lineTo(w * 0.70f, h * 0.42f)
        lineTo(w * 0.62f, h * 0.38f)
        lineTo(w * 0.78f, h * 0.86f)
        lineTo(w * 0.22f, h * 0.86f)
        lineTo(w * 0.38f, h * 0.38f)
        lineTo(w * 0.30f, h * 0.42f)
        lineTo(w * 0.22f, h * 0.32f)
        close()
    }
    drawPath(path, color = baseColor)
    drawPath(path, color = trimColor.copy(alpha = 0.6f), style = Stroke(width = 2f))

    // Center Gold Embroidered Trim
    drawLine(
        color = trimColor,
        start = Offset(w * 0.50f, h * 0.18f),
        end = Offset(w * 0.50f, h * 0.86f),
        strokeWidth = 4f
    )
    // Sleeve Trims
    drawLine(trimColor, Offset(w * 0.70f, h * 0.38f), Offset(w * 0.76f, h * 0.44f), strokeWidth = 3f)
    drawLine(trimColor, Offset(w * 0.30f, h * 0.38f), Offset(w * 0.24f, h * 0.44f), strokeWidth = 3f)
}

private fun DrawScope.drawKaftan(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2E1C22), Color(0xFF140B0F)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Shimmering Rose & Crystal Kaftan
    val path = Path().apply {
        moveTo(w * 0.42f, h * 0.18f)
        lineTo(w * 0.58f, h * 0.18f)
        lineTo(w * 0.82f, h * 0.36f)
        lineTo(w * 0.72f, h * 0.84f)
        lineTo(w * 0.28f, h * 0.84f)
        lineTo(w * 0.18f, h * 0.36f)
        close()
    }
    drawPath(
        path,
        brush = Brush.verticalGradient(listOf(Color(0xFFE29578), Color(0xFFB56576), Color(0xFF6D3040)))
    )
    // Crystal Collar
    drawCircle(color = Color(0xFFFFFFFF), radius = 4f, center = Offset(w * 0.5f, h * 0.22f))
    drawCircle(color = Color(0xFFFFFFFF), radius = 4f, center = Offset(w * 0.46f, h * 0.26f))
    drawCircle(color = Color(0xFFFFFFFF), radius = 4f, center = Offset(w * 0.54f, h * 0.26f))
}

private fun DrawScope.drawGown(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2E2718), Color(0xFF141108)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Liquid Gold Silk Gown
    val path = Path().apply {
        moveTo(w * 0.45f, h * 0.16f)
        lineTo(w * 0.55f, h * 0.16f)
        lineTo(w * 0.58f, h * 0.34f)
        lineTo(w * 0.42f, h * 0.34f)
        close()
    }
    drawPath(path, brush = Brush.linearGradient(listOf(Color(0xFFFFECB3), Color(0xFFD4AF37))))
    val skirt = Path().apply {
        moveTo(w * 0.42f, h * 0.34f)
        lineTo(w * 0.58f, h * 0.34f)
        lineTo(w * 0.82f, h * 0.88f)
        lineTo(w * 0.18f, h * 0.88f)
        close()
    }
    drawPath(
        skirt,
        brush = Brush.verticalGradient(listOf(Color(0xFFD4AF37), Color(0xFF9E7E1E), Color(0xFF57420A)))
    )
}

private fun DrawScope.drawKandora(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF262624), Color(0xFF121211)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Desert Sand Tailored Kandora
    val path = Path().apply {
        moveTo(w * 0.44f, h * 0.15f)
        lineTo(w * 0.56f, h * 0.15f)
        lineTo(w * 0.76f, h * 0.30f)
        lineTo(w * 0.70f, h * 0.40f)
        lineTo(w * 0.62f, h * 0.36f)
        lineTo(w * 0.72f, h * 0.88f)
        lineTo(w * 0.28f, h * 0.88f)
        lineTo(w * 0.38f, h * 0.36f)
        lineTo(w * 0.30f, h * 0.40f)
        lineTo(w * 0.24f, h * 0.30f)
        close()
    }
    drawPath(path, color = Color(0xFFF3E9D2))
    // Collar & Tarboosha Tassel
    drawRoundRect(
        color = Color(0xFFE2D4B7),
        topLeft = Offset(w * 0.45f, h * 0.14f),
        size = Size(w * 0.10f, h * 0.05f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    // Tassel line
    drawLine(Color(0xFFC4B28F), Offset(w * 0.50f, h * 0.19f), Offset(w * 0.50f, h * 0.40f), strokeWidth = 3f)
    drawCircle(Color(0xFFB39F7A), radius = 5f, center = Offset(w * 0.50f, h * 0.40f))
}

private fun DrawScope.drawSandals(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2B2016), Color(0xFF130E09)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Camel Leather Traditional Arabic Sandal
    val sole = Path().apply {
        moveTo(w * 0.30f, h * 0.25f)
        cubicTo(w * 0.45f, h * 0.22f, w * 0.65f, h * 0.22f, w * 0.72f, h * 0.32f)
        lineTo(w * 0.72f, h * 0.75f)
        cubicTo(w * 0.65f, h * 0.82f, w * 0.40f, h * 0.82f, w * 0.30f, h * 0.75f)
        close()
    }
    drawPath(sole, brush = Brush.verticalGradient(listOf(Color(0xFF965F37), Color(0xFF6B3E1D))))
    // Leather Straps & Toe Ring
    drawRoundRect(
        color = Color(0xFF522E14),
        topLeft = Offset(w * 0.32f, h * 0.45f),
        size = Size(w * 0.38f, h * 0.14f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawCircle(color = Color(0xFFD4AF37), radius = 6f, center = Offset(w * 0.51f, h * 0.52f))
}

private fun DrawScope.drawJacket(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF1A1D24), Color(0xFF0B0D10)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Velvet Tuxedo Blazer with Gold Frogging
    val path = Path().apply {
        moveTo(w * 0.38f, h * 0.20f)
        lineTo(w * 0.62f, h * 0.20f)
        lineTo(w * 0.80f, h * 0.38f)
        lineTo(w * 0.74f, h * 0.84f)
        lineTo(w * 0.26f, h * 0.84f)
        lineTo(w * 0.20f, h * 0.38f)
        close()
    }
    drawPath(path, color = Color(0xFF14181B))
    // Shawl Lapels
    val lapel = Path().apply {
        moveTo(w * 0.42f, h * 0.20f)
        lineTo(w * 0.50f, h * 0.52f)
        lineTo(w * 0.58f, h * 0.20f)
    }
    drawPath(lapel, color = Color(0xFFD4AF37), style = Stroke(width = 3.5f))
    // Gold Frog Buttons
    drawCircle(Color(0xFFD4AF37), radius = 4f, center = Offset(w * 0.50f, h * 0.58f))
    drawCircle(Color(0xFFD4AF37), radius = 4f, center = Offset(w * 0.50f, h * 0.68f))
}

private fun DrawScope.drawCufflinks(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF282315), Color(0xFF100E08)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Gold Octagon Cufflink with Onyx Center
    drawCircle(
        brush = Brush.linearGradient(listOf(Color(0xFFFFECB3), Color(0xFFD4AF37), Color(0xFF8C6D15))),
        radius = w * 0.24f,
        center = Offset(w * 0.5f, h * 0.5f)
    )
    drawCircle(
        color = Color(0xFF141414),
        radius = w * 0.17f,
        center = Offset(w * 0.5f, h * 0.5f)
    )
    // Gold Gazelle Silhouette Icon
    drawCircle(Color(0xFFD4AF37), radius = 5f, center = Offset(w * 0.5f, h * 0.44f))
    drawLine(Color(0xFFD4AF37), Offset(w * 0.50f, h * 0.46f), Offset(w * 0.50f, h * 0.56f), strokeWidth = 2.5f)
}

private fun DrawScope.drawSerum(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2D2716), Color(0xFF121008)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Pipette Dropper Cap
    drawRoundRect(
        color = Color(0xFFFFFFFF),
        topLeft = Offset(w * 0.43f, h * 0.14f),
        size = Size(w * 0.14f, h * 0.12f),
        cornerRadius = CornerRadius(8f, 8f)
    )
    drawRoundRect(
        color = Color(0xFFD4AF37),
        topLeft = Offset(w * 0.38f, h * 0.26f),
        size = Size(w * 0.24f, h * 0.08f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    // Amber Glass Dropper Bottle
    val body = Path().apply {
        moveTo(w * 0.34f, h * 0.34f)
        lineTo(w * 0.66f, h * 0.34f)
        lineTo(w * 0.68f, h * 0.82f)
        cubicTo(w * 0.66f, h * 0.86f, w * 0.58f, h * 0.86f, w * 0.50f, h * 0.86f)
        cubicTo(w * 0.42f, h * 0.86f, w * 0.34f, h * 0.86f, w * 0.32f, h * 0.82f)
        close()
    }
    drawPath(
        body,
        brush = Brush.verticalGradient(listOf(Color(0xFFD4AF37), Color(0xFF8F6310), Color(0xFF4A3205)))
    )
    drawPath(body, color = Color(0xFFFFDF7D), style = Stroke(width = 2f))

    // 24K Gold Flakes suspended
    drawCircle(Color(0xFFFFFFFF), radius = 3f, center = Offset(w * 0.42f, h * 0.52f))
    drawCircle(Color(0xFFFFECB3), radius = 4f, center = Offset(w * 0.55f, h * 0.60f))
    drawCircle(Color(0xFFFFFFFF), radius = 2.5f, center = Offset(w * 0.46f, h * 0.72f))
}

private fun DrawScope.drawMist(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2C191E), Color(0xFF12080B)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Tall Rosewater Cylinder Bottle with Sprayer
    drawRoundRect(
        color = Color(0xFFD4AF37),
        topLeft = Offset(w * 0.44f, h * 0.18f),
        size = Size(w * 0.12f, h * 0.10f),
        cornerRadius = CornerRadius(2f, 2f)
    )
    drawRoundRect(
        brush = Brush.horizontalGradient(listOf(Color(0xFFF28482), Color(0xFFF7CAD0), Color(0xFFF28482))),
        topLeft = Offset(w * 0.34f, h * 0.28f),
        size = Size(w * 0.32f, h * 0.58f),
        cornerRadius = CornerRadius(12f, 12f)
    )
}

private fun DrawScope.drawLipGloss(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2A1C16), Color(0xFF120A07)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Gold & Rose Lip Wand
    drawRoundRect(
        brush = Brush.linearGradient(listOf(Color(0xFFFFECB3), Color(0xFFD4AF37))),
        topLeft = Offset(w * 0.40f, h * 0.16f),
        size = Size(w * 0.20f, h * 0.24f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFE29578), Color(0xFFC85A32))),
        topLeft = Offset(w * 0.40f, h * 0.40f),
        size = Size(w * 0.20f, h * 0.46f),
        cornerRadius = CornerRadius(4f, 4f)
    )
}

private fun DrawScope.drawMabkhara(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF2A2216), Color(0xFF120E08)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Arabesque Brass Mabkhara (Incense Burner)
    // Base
    val base = Path().apply {
        moveTo(w * 0.25f, h * 0.85f)
        lineTo(w * 0.75f, h * 0.85f)
        lineTo(w * 0.65f, h * 0.72f)
        lineTo(w * 0.35f, h * 0.72f)
        close()
    }
    drawPath(base, brush = Brush.linearGradient(listOf(Color(0xFFFFDF7D), Color(0xFFB8860B))))

    // Stem
    drawRect(
        brush = Brush.horizontalGradient(listOf(Color(0xFF8C6D15), Color(0xFFE5C158), Color(0xFF8C6D15))),
        topLeft = Offset(w * 0.42f, h * 0.55f),
        size = Size(w * 0.16f, h * 0.18f)
    )

    // Top Cup
    val cup = Path().apply {
        moveTo(w * 0.30f, h * 0.55f)
        lineTo(w * 0.70f, h * 0.55f)
        lineTo(w * 0.80f, h * 0.34f)
        lineTo(w * 0.20f, h * 0.34f)
        close()
    }
    drawPath(cup, brush = Brush.linearGradient(listOf(Color(0xFFFFDF7D), Color(0xFFB8860B))))

    // Incense Smoke Swirls
    val smoke = Path().apply {
        moveTo(w * 0.50f, h * 0.32f)
        cubicTo(w * 0.42f, h * 0.24f, w * 0.58f, h * 0.20f, w * 0.48f, h * 0.12f)
    }
    drawPath(smoke, color = Color(0x99FFFFFF), style = Stroke(width = 2.5f))
}

private fun DrawScope.drawBakhoor(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF271C15), Color(0xFF100A06)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Crystal Glass Jar with Dark Oud Chips & Gold Lid
    drawRoundRect(
        brush = Brush.linearGradient(listOf(Color(0xFFFFECB3), Color(0xFFD4AF37))),
        topLeft = Offset(w * 0.32f, h * 0.26f),
        size = Size(w * 0.36f, h * 0.10f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRoundRect(
        color = Color(0x33FFFFFF),
        topLeft = Offset(w * 0.26f, h * 0.36f),
        size = Size(w * 0.48f, h * 0.48f),
        cornerRadius = CornerRadius(10f, 10f)
    )
    drawRoundRect(
        color = Color(0xFFD4AF37),
        topLeft = Offset(w * 0.26f, h * 0.36f),
        size = Size(w * 0.48f, h * 0.48f),
        cornerRadius = CornerRadius(10f, 10f),
        style = Stroke(width = 2f)
    )
    // Dark Agarwood chunks inside
    drawCircle(Color(0xFF331806), radius = 10f, center = Offset(w * 0.42f, h * 0.58f))
    drawCircle(Color(0xFF4A250B), radius = 12f, center = Offset(w * 0.56f, h * 0.62f))
    drawCircle(Color(0xFF241003), radius = 8f, center = Offset(w * 0.48f, h * 0.70f))
}

private fun DrawScope.drawWatch(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF16251E), Color(0xFF0B1410)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Gold Link Strap
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(Color(0xFFFFDF7D), Color(0xFFB8860B))),
        topLeft = Offset(w * 0.38f, h * 0.12f),
        size = Size(w * 0.24f, h * 0.76f),
        cornerRadius = CornerRadius(4f, 4f)
    )
    // Gold Watch Case
    drawCircle(
        brush = Brush.radialGradient(listOf(Color(0xFFFFECB3), Color(0xFFD4AF37), Color(0xFF8C6D15))),
        radius = w * 0.24f,
        center = Offset(w * 0.5f, h * 0.5f)
    )
    // Sunburst Emerald Green Dial
    drawCircle(
        brush = Brush.radialGradient(listOf(Color(0xFF1A6B4F), Color(0xFF0F382C), Color(0xFF071B15))),
        radius = w * 0.18f,
        center = Offset(w * 0.5f, h * 0.5f)
    )
    // Gold Hands
    drawLine(Color(0xFFD4AF37), Offset(w * 0.5f, h * 0.5f), Offset(w * 0.5f, h * 0.38f), strokeWidth = 2.5f)
    drawLine(Color(0xFFD4AF37), Offset(w * 0.5f, h * 0.5f), Offset(w * 0.60f, h * 0.53f), strokeWidth = 2f)
    drawCircle(Color(0xFFFFDF7D), radius = 3.5f, center = Offset(w * 0.5f, h * 0.5f))
}

private fun DrawScope.drawNecklace(w: Float, h: Float) {
    drawRect(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF282218), Color(0xFF100D09)),
            center = Offset(w * 0.5f, h * 0.5f),
            radius = w * 0.7f
        )
    )
    // Gold Chain V-curve
    val chain = Path().apply {
        moveTo(w * 0.28f, h * 0.14f)
        cubicTo(w * 0.38f, h * 0.40f, w * 0.46f, h * 0.52f, w * 0.50f, h * 0.54f)
        cubicTo(w * 0.54f, h * 0.52f, w * 0.62f, h * 0.40f, w * 0.72f, h * 0.14f)
    }
    drawPath(chain, color = Color(0xFFD4AF37), style = Stroke(width = 2.5f))

    // Palm Leaf Pendant
    val palm = Path().apply {
        moveTo(w * 0.50f, h * 0.54f)
        lineTo(w * 0.50f, h * 0.80f)
    }
    drawPath(palm, color = Color(0xFFD4AF37), style = Stroke(width = 3f))

    // Leaf Fronds
    drawCircle(Color(0xFFFFFFFF), radius = 3.5f, center = Offset(w * 0.44f, h * 0.60f))
    drawCircle(Color(0xFFFFFFFF), radius = 3.5f, center = Offset(w * 0.56f, h * 0.60f))
    drawCircle(Color(0xFFFFFFFF), radius = 3.5f, center = Offset(w * 0.42f, h * 0.68f))
    drawCircle(Color(0xFFFFFFFF), radius = 3.5f, center = Offset(w * 0.58f, h * 0.68f))
    drawCircle(Color(0xFFFFFFFF), radius = 3.5f, center = Offset(w * 0.45f, h * 0.76f))
    drawCircle(Color(0xFFFFFFFF), radius = 3.5f, center = Offset(w * 0.55f, h * 0.76f))
}
