package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.Backpack
import androidx.compose.material.icons.rounded.Chair
import androidx.compose.material.icons.rounded.ColorLens
import androidx.compose.material.icons.rounded.Create
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.Diversity1
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiNature
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PanTool
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.TableRestaurant
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WavingHand
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BlueDark
import com.example.ui.theme.LavenderDark
import com.example.ui.theme.MintDark
import com.example.ui.theme.PastelBlueLight
import com.example.ui.theme.PastelLavender
import com.example.ui.theme.PastelMintLight
import com.example.ui.theme.PastelPeach
import com.example.ui.theme.PastelPinkSoft
import com.example.ui.theme.PastelYellowLight
import com.example.ui.theme.TextDark
import com.example.ui.theme.YellowDark

/**
 * Ilustrasi visual pastel ramah anak untuk 35 kosakata pada Detail Kosakata & Kuis Tebak Gambar.
 */
@Composable
fun KosakataIllustration(
    gambarKey: String,
    labelDescription: String,
    size: Dp = 120.dp,
    modifier: Modifier = Modifier
) {
    val bgTint = when (gambarKey) {
        "kucing", "anjing", "burung", "ikan", "singa" -> PastelBlueLight
        "apel", "pisang", "jeruk", "anggur" -> PastelMintLight
        "merah", "biru", "hijau", "kuning" -> PastelYellowLight
        "satu", "dua", "tiga", "empat", "lima" -> PastelLavender
        "kepala", "mata", "tangan", "kaki" -> PastelPeach
        "buku", "pena", "meja", "kursi", "tas" -> PastelBlueLight
        "ayah", "ibu", "saudara_lk", "saudara_pr" -> PastelPinkSoft
        else -> PastelYellowLight
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(26.dp))
            .background(bgTint)
            .semantics { contentDescription = labelDescription }
    ) {
        when (gambarKey) {
            "kucing" -> CuteCatDrawing(Modifier.fillMaxSize(0.75f))
            "ikan" -> CuteFishDrawing(Modifier.fillMaxSize(0.75f))
            "burung" -> CuteBirdDrawing(Modifier.fillMaxSize(0.75f))
            "singa" -> CuteLionDrawing(Modifier.fillMaxSize(0.75f))
            "anjing" -> Icon(Icons.Rounded.Pets, contentDescription = null, tint = Color(0xFF8D6E63), modifier = Modifier.size(size * 0.52f))
            "apel" -> CuteAppleDrawing(Modifier.fillMaxSize(0.75f))
            "jeruk" -> CuteOrangeDrawing(Modifier.fillMaxSize(0.75f))
            "pisang" -> CuteBananaDrawing(Modifier.fillMaxSize(0.75f))
            "anggur" -> CuteGrapesDrawing(Modifier.fillMaxSize(0.75f))
            "merah" -> ColorSwatchDrawing(Color(0xFFEF4444), Modifier.fillMaxSize(0.65f))
            "biru" -> ColorSwatchDrawing(Color(0xFF3B82F6), Modifier.fillMaxSize(0.65f))
            "hijau" -> ColorSwatchDrawing(Color(0xFF22C55E), Modifier.fillMaxSize(0.65f))
            "kuning" -> ColorSwatchDrawing(Color(0xFFFACC15), Modifier.fillMaxSize(0.65f))
            "satu" -> NumberBadge("١", "1")
            "dua" -> NumberBadge("٢", "2")
            "tiga" -> NumberBadge("٣", "3")
            "empat" -> NumberBadge("٤", "4")
            "lima" -> NumberBadge("٥", "5")
            "kepala" -> Icon(Icons.Rounded.Face, contentDescription = null, tint = BlueDark, modifier = Modifier.size(size * 0.52f))
            "mata" -> Icon(Icons.Rounded.Visibility, contentDescription = null, tint = BlueDark, modifier = Modifier.size(size * 0.52f))
            "tangan" -> Icon(Icons.Rounded.PanTool, contentDescription = null, tint = YellowDark, modifier = Modifier.size(size * 0.50f))
            "kaki" -> Icon(Icons.Rounded.DirectionsWalk, contentDescription = null, tint = MintDark, modifier = Modifier.size(size * 0.52f))
            "buku" -> Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = BlueDark, modifier = Modifier.size(size * 0.52f))
            "pena" -> Icon(Icons.Rounded.Edit, contentDescription = null, tint = LavenderDark, modifier = Modifier.size(size * 0.50f))
            "meja" -> Icon(Icons.Rounded.TableRestaurant, contentDescription = null, tint = Color(0xFF8D6E63), modifier = Modifier.size(size * 0.52f))
            "kursi" -> Icon(Icons.Rounded.Chair, contentDescription = null, tint = MintDark, modifier = Modifier.size(size * 0.52f))
            "tas" -> Icon(Icons.Rounded.Backpack, contentDescription = null, tint = BlueDark, modifier = Modifier.size(size * 0.52f))
            "ayah" -> KidAvatarView("avatar_3", size = size * 0.72f)
            "ibu" -> KidAvatarView("avatar_2", size = size * 0.72f)
            "saudara_lk" -> KidAvatarView("avatar_1", size = size * 0.72f)
            "saudara_pr" -> KidAvatarView("avatar_4", size = size * 0.72f)
            "salam", "sampai_jumpa" -> Icon(Icons.Rounded.WavingHand, contentDescription = null, tint = YellowDark, modifier = Modifier.size(size * 0.50f))
            "pagi" -> Icon(Icons.Rounded.WbSunny, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(size * 0.54f))
            "syukran" -> Icon(Icons.Rounded.Favorite, contentDescription = null, tint = Color(0xFFEC4899), modifier = Modifier.size(size * 0.52f))
            else -> Icon(Icons.Rounded.School, contentDescription = null, tint = BlueDark, modifier = Modifier.size(size * 0.50f))
        }
    }
}

@Composable
private fun NumberBadge(arabicDigit: String, latinDigit: String) {
    Box(contentAlignment = Alignment.Center) {
        Text(
            text = "$arabicDigit  ($latinDigit)",
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = LavenderDark
            )
        )
    }
}

@Composable
private fun ColorSwatchDrawing(color: Color, modifier: Modifier) {
    Canvas(modifier = modifier) {
        drawRoundRect(
            color = color,
            cornerRadius = CornerRadius(size.width * 0.35f, size.width * 0.35f)
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.35f),
            radius = size.width * 0.14f,
            center = Offset(size.width * 0.32f, size.height * 0.30f)
        )
    }
}

@Composable
private fun CuteCatDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h * 0.56f
        val catOrange = Color(0xFFF5C79E)

        // Left ear
        drawPath(
            path = Path().apply {
                moveTo(cx - w * 0.28f, cy - h * 0.08f)
                lineTo(cx - w * 0.24f, cy - h * 0.40f)
                lineTo(cx - w * 0.05f, cy - h * 0.22f)
                close()
            },
            color = catOrange
        )
        // Right ear
        drawPath(
            path = Path().apply {
                moveTo(cx + w * 0.28f, cy - h * 0.08f)
                lineTo(cx + w * 0.24f, cy - h * 0.40f)
                lineTo(cx + w * 0.05f, cy - h * 0.22f)
                close()
            },
            color = catOrange
        )
        // Head
        drawCircle(color = catOrange, radius = w * 0.30f, center = Offset(cx, cy))
        // Eyes
        drawCircle(color = TextDark, radius = w * 0.036f, center = Offset(cx - w * 0.11f, cy - h * 0.04f))
        drawCircle(color = TextDark, radius = w * 0.036f, center = Offset(cx + w * 0.11f, cy - h * 0.04f))
        // Nose
        drawCircle(color = Color(0xFFF472B6), radius = w * 0.03f, center = Offset(cx, cy + h * 0.04f))
        // Whiskers
        drawLine(TextDark, Offset(cx - w * 0.20f, cy + h * 0.03f), Offset(cx - w * 0.36f, cy), strokeWidth = 3f)
        drawLine(TextDark, Offset(cx - w * 0.20f, cy + h * 0.08f), Offset(cx - w * 0.36f, cy + h * 0.10f), strokeWidth = 3f)
        drawLine(TextDark, Offset(cx + w * 0.20f, cy + h * 0.03f), Offset(cx + w * 0.36f, cy), strokeWidth = 3f)
        drawLine(TextDark, Offset(cx + w * 0.20f, cy + h * 0.08f), Offset(cx + w * 0.36f, cy + h * 0.10f), strokeWidth = 3f)
    }
}

@Composable
private fun CuteFishDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cy = h / 2f
        // Tail
        drawPath(
            path = Path().apply {
                moveTo(w * 0.26f, cy)
                lineTo(w * 0.08f, cy - h * 0.18f)
                lineTo(w * 0.08f, cy + h * 0.18f)
                close()
            },
            color = Color(0xFF38BDF8)
        )
        // Body
        drawOval(
            color = Color(0xFF60A5FA),
            topLeft = Offset(w * 0.22f, cy - h * 0.24f),
            size = Size(w * 0.66f, h * 0.48f)
        )
        // Eye
        drawCircle(color = Color.White, radius = w * 0.06f, center = Offset(w * 0.72f, cy - h * 0.05f))
        drawCircle(color = TextDark, radius = w * 0.03f, center = Offset(w * 0.73f, cy - h * 0.05f))
    }
}

@Composable
private fun CuteBirdDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color = Color(0xFF38BDF8), radius = w * 0.24f, center = Offset(w * 0.48f, h * 0.54f))
        drawCircle(color = Color(0xFF7DD3FC), radius = w * 0.13f, center = Offset(w * 0.42f, h * 0.56f))
        // Beak
        drawPath(
            path = Path().apply {
                moveTo(w * 0.70f, h * 0.48f)
                lineTo(w * 0.86f, h * 0.53f)
                lineTo(w * 0.70f, h * 0.58f)
                close()
            },
            color = Color(0xFFF59E0B)
        )
        drawCircle(color = TextDark, radius = w * 0.032f, center = Offset(w * 0.58f, h * 0.47f))
    }
}

@Composable
private fun CuteLionDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        drawCircle(color = Color(0xFFD97706), radius = w * 0.34f, center = Offset(cx, cy))
        drawCircle(color = Color(0xFFFBBF24), radius = w * 0.23f, center = Offset(cx, cy))
        drawCircle(color = TextDark, radius = w * 0.032f, center = Offset(cx - w * 0.08f, cy - h * 0.04f))
        drawCircle(color = TextDark, radius = w * 0.032f, center = Offset(cx + w * 0.08f, cy - h * 0.04f))
        drawCircle(color = Color(0xFF92400E), radius = w * 0.036f, center = Offset(cx, cy + h * 0.04f))
    }
}

@Composable
private fun CuteAppleDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color = Color(0xFFEF4444), radius = w * 0.28f, center = Offset(w * 0.5f, h * 0.56f))
        drawRect(color = Color(0xFF78350F), topLeft = Offset(w * 0.48f, h * 0.18f), size = Size(w * 0.05f, h * 0.14f))
        drawOval(color = Color(0xFF22C55E), topLeft = Offset(w * 0.52f, h * 0.18f), size = Size(w * 0.18f, h * 0.10f))
    }
}

@Composable
private fun CuteOrangeDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        drawCircle(color = Color(0xFFF97316), radius = w * 0.29f, center = Offset(w * 0.5f, h * 0.55f))
        drawOval(color = Color(0xFF22C55E), topLeft = Offset(w * 0.48f, h * 0.18f), size = Size(w * 0.16f, h * 0.09f))
    }
}

@Composable
private fun CuteBananaDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.24f, h * 0.70f)
            quadraticTo(w * 0.65f, h * 0.72f, w * 0.76f, h * 0.25f)
        }
        drawPath(
            path = path,
            color = Color(0xFFFACC15),
            style = Stroke(width = w * 0.18f, cap = StrokeCap.Round)
        )
    }
}

@Composable
private fun CuteGrapesDrawing(modifier: Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val purple = Color(0xFF8B5CF6)
        val r = w * 0.10f
        listOf(
            Offset(w * 0.40f, h * 0.40f),
            Offset(w * 0.58f, h * 0.40f),
            Offset(w * 0.34f, h * 0.54f),
            Offset(w * 0.50f, h * 0.54f),
            Offset(w * 0.66f, h * 0.54f),
            Offset(w * 0.42f, h * 0.68f),
            Offset(w * 0.58f, h * 0.68f),
            Offset(w * 0.50f, h * 0.80f)
        ).forEach { center ->
            drawCircle(color = purple, radius = r, center = center)
        }
        drawRect(color = Color(0xFF22C55E), topLeft = Offset(w * 0.47f, h * 0.20f), size = Size(w * 0.06f, h * 0.12f))
    }
}
