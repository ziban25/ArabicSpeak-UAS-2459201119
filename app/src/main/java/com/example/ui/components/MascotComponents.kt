package com.example.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BlueDark
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.MintDark
import com.example.ui.theme.PastelBlue
import com.example.ui.theme.PastelBlueLight
import com.example.ui.theme.PastelLavender
import com.example.ui.theme.PastelMint
import com.example.ui.theme.PastelPeach
import com.example.ui.theme.PastelPinkSoft
import com.example.ui.theme.PastelYellow
import com.example.ui.theme.PastelYellowLight
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.YellowDark

/**
 * Maskot Dziiban dan 4 Pilihan Avatar Anak yang digambar presisi memakai Compose Canvas.
 */
@Composable
fun KidAvatarView(
    avatarId: String = "avatar_1",
    size: Dp = 84.dp,
    modifier: Modifier = Modifier
) {
    val (bgColor, shirtColor, hatColor, isGirl) = when (avatarId) {
        "avatar_2" -> Quadruple(PastelYellowLight, PastelPinkSoft, Color(0xFF8C7AE6), true)
        "avatar_3" -> Quadruple(Color(0xFFD9F7E8), PastelBlue, Color(0xFF3E5C76), false)
        "avatar_4" -> Quadruple(PastelLavender, PastelMint, Color(0xFFE07A9B), true)
        else -> Quadruple(PastelBlueLight, PastelMint, TextDark, false)
    }

    val desc = when (avatarId) {
        "avatar_2" -> "Avatar anak perempuan berhijab ungu"
        "avatar_3" -> "Avatar anak laki-laki berkopiah biru"
        "avatar_4" -> "Avatar anak perempuan berhijab merah muda"
        else -> "Maskot Dziiban anak Muslim ramah"
    }

    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = desc }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f

        // Circle background
        drawCircle(color = bgColor, radius = w / 2f)

        // Hijab outer wrap for girl avatars
        if (isGirl) {
            drawCircle(
                color = hatColor,
                radius = w * 0.28f,
                center = Offset(cx, cy * 0.88f)
            )
        }

        // Shoulders / shirt
        drawRoundRect(
            color = shirtColor,
            topLeft = Offset(cx - w * 0.28f, cy + h * 0.14f),
            size = Size(w * 0.56f, h * 0.30f),
            cornerRadius = CornerRadius(w * 0.24f, w * 0.24f)
        )

        // Face
        val faceRadius = w * 0.21f
        val faceCenter = Offset(cx, cy * 0.90f)
        drawCircle(
            color = Color(0xFFFFD8B8),
            radius = faceRadius,
            center = faceCenter
        )

        // Boy Peci/Kopiah or Girl Hijab Top
        if (!isGirl) {
            drawRoundRect(
                color = hatColor,
                topLeft = Offset(cx - faceRadius * 0.98f, faceCenter.y - faceRadius * 1.12f),
                size = Size(faceRadius * 1.96f, faceRadius * 0.72f),
                cornerRadius = CornerRadius(faceRadius * 0.45f, faceRadius * 0.45f)
            )
            // Subtle gold band on peci
            drawRect(
                color = PastelYellow,
                topLeft = Offset(cx - faceRadius * 0.88f, faceCenter.y - faceRadius * 0.48f),
                size = Size(faceRadius * 1.76f, faceRadius * 0.10f)
            )
        } else {
            // Hijab arch frame
            val hijabPath = Path().apply {
                moveTo(cx - faceRadius * 1.05f, faceCenter.y)
                quadraticTo(cx, faceCenter.y - faceRadius * 1.35f, cx + faceRadius * 1.05f, faceCenter.y)
                quadraticTo(cx, faceCenter.y - faceRadius * 0.60f, cx - faceRadius * 1.05f, faceCenter.y)
                close()
            }
            drawPath(path = hijabPath, color = hatColor)
        }

        // Rosy cheeks
        drawCircle(
            color = Color(0xFFFFAEC0),
            radius = faceRadius * 0.17f,
            center = Offset(cx - faceRadius * 0.52f, faceCenter.y + faceRadius * 0.24f)
        )
        drawCircle(
            color = Color(0xFFFFAEC0),
            radius = faceRadius * 0.17f,
            center = Offset(cx + faceRadius * 0.52f, faceCenter.y + faceRadius * 0.24f)
        )

        // Eyes
        drawCircle(
            color = TextDark,
            radius = faceRadius * 0.12f,
            center = Offset(cx - faceRadius * 0.36f, faceCenter.y + faceRadius * 0.04f)
        )
        drawCircle(
            color = TextDark,
            radius = faceRadius * 0.12f,
            center = Offset(cx + faceRadius * 0.36f, faceCenter.y + faceRadius * 0.04f)
        )

        // Friendly Smile
        val smilePath = Path().apply {
            moveTo(cx - faceRadius * 0.30f, faceCenter.y + faceRadius * 0.36f)
            quadraticTo(
                cx,
                faceCenter.y + faceRadius * 0.65f,
                cx + faceRadius * 0.30f,
                faceCenter.y + faceRadius * 0.36f
            )
        }
        drawPath(
            path = smilePath,
            color = TextDark,
            style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
        )
    }
}

private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
fun DziibanSpeechBanner(
    message: String,
    backgroundColor: Color = PastelYellowLight,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = backgroundColor,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            KidAvatarView(avatarId = "avatar_1", size = 50.dp)
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark
                )
            )
        }
    }
}

@Composable
fun KidPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = PastelBlue,
    contentColor: Color = TextDark,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    testTag: String? = null
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .let { if (testTag != null) it.testTag(testTag) else it },
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = BorderSoft,
            disabledContentColor = TextSecondary
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun KidTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    trailingContent: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(SurfaceWhite)
                    .border(1.dp, BorderSoft, CircleShape)
                    .testTag("back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Kembali",
                    tint = TextDark
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            ),
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        trailingContent()
    }
}

@Composable
fun StarBadgePill(
    stars: Int,
    onClick: (() -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = PastelYellowLight,
        border = BorderStroke(1.dp, PastelYellow),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .let { if (onClick != null) it.clickable { onClick() } else it }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Bintang",
                tint = YellowDark,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stars.toString(),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            )
        }
    }
}

@Composable
fun StarDisplayRow(
    earnedStars: Int,
    maxStars: Int = 3,
    starSize: Dp = 40.dp
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..maxStars) {
            val filled = i <= earnedStars
            Icon(
                imageVector = if (filled) Icons.Rounded.Star else Icons.Rounded.StarOutline,
                contentDescription = if (filled) "Bintang terisi" else "Bintang kosong",
                tint = if (filled) Color(0xFFF59E0B) else BorderSoft,
                modifier = Modifier.size(starSize)
            )
        }
    }
}

enum class BottomNavTab(
    val route: String,
    val label: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector
) {
    BERANDA("dashboard", "Beranda", Icons.Rounded.Home, Icons.Outlined.Home),
    BELAJAR("menu_belajar", "Belajar", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    LATIHAN("kategori_latihan", "Latihan", Icons.Rounded.Mic, Icons.Outlined.Mic),
    PROGRES("progres", "Progres", Icons.Rounded.Analytics, Icons.Outlined.Analytics)
}

@Composable
fun ArabicSpeakBottomBar(
    currentRoute: String,
    onSelectTab: (BottomNavTab) -> Unit
) {
    Surface(
        color = SurfaceWhite,
        shadowElevation = 8.dp
    ) {
        NavigationBar(
            modifier = Modifier.navigationBarsPadding(),
            containerColor = SurfaceWhite,
            tonalElevation = 0.dp
        ) {
            BottomNavTab.entries.forEach { tab ->
                val selected = currentRoute == tab.route
                NavigationBarItem(
                    selected = selected,
                    onClick = { onSelectTab(tab) },
                    icon = {
                        Icon(
                            imageVector = if (selected) tab.activeIcon else tab.inactiveIcon,
                            contentDescription = tab.label,
                            modifier = Modifier.size(26.dp)
                        )
                    },
                    label = {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                                fontSize = 13.sp
                            ),
                            maxLines = 1
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = BlueDark,
                        selectedTextColor = BlueDark,
                        indicatorColor = PastelBlueLight,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary
                    ),
                    modifier = Modifier.testTag("nav_${tab.route}")
                )
            }
        }
    }
}

@Composable
fun PulsingMicButton(
    isListening: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "mic_pulse")
    val pulseScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (isListening) 1.24f else 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (isListening) 650 else 1400),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(160.dp)
    ) {
        if (isListening) {
            Box(
                modifier = Modifier
                    .size(144.dp * pulseScale)
                    .clip(CircleShape)
                    .background(PastelMint.copy(alpha = 0.45f))
            )
        } else {
            Box(
                modifier = Modifier
                    .size(134.dp)
                    .clip(CircleShape)
                    .background(PastelBlueLight.copy(alpha = 0.7f))
            )
        }
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = if (isListening) MintDark else BlueDark,
            shadowElevation = 6.dp,
            modifier = Modifier
                .size(110.dp)
                .testTag("mic_button")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Mic,
                    contentDescription = if (isListening) "Hentikan rekaman" else "Tekan dan bicara",
                    tint = SurfaceWhite,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    }
}

@Composable
fun KidCard(
    modifier: Modifier = Modifier,
    containerColor: Color = SurfaceWhite,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(24.dp)
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            content()
        }
    } else {
        Card(
            modifier = modifier,
            shape = shape,
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            content()
        }
    }
}
