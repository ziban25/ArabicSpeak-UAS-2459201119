package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.ArabicSpeakBottomBar
import com.example.ui.components.BottomNavTab
import com.example.ui.components.KidAvatarView
import com.example.ui.components.KidCard
import com.example.ui.components.StarBadgePill
import com.example.ui.components.DziibanSpeechBanner
import com.example.ui.theme.BgSkyLight
import com.example.ui.theme.BlueDark
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.LavenderDark
import com.example.ui.theme.MintDark
import com.example.ui.theme.PastelBlueLight
import com.example.ui.theme.PastelLavender
import com.example.ui.theme.PastelMintLight
import com.example.ui.theme.PastelYellowLight
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.ArabicSpeakViewModel

@Composable
fun DashboardScreen(
    viewModel: ArabicSpeakViewModel,
    onOpenBelajar: () -> Unit,
    onOpenLatihan: () -> Unit,
    onOpenPermainan: () -> Unit,
    onOpenProgres: () -> Unit,
    onOpenProfil: () -> Unit,
    onBottomTabSelected: (BottomNavTab) -> Unit
) {
    val user by viewModel.currentUser.collectAsStateWithLifecycle()
    val totalBintang by viewModel.totalBintang.collectAsStateWithLifecycle()
    val countSelesai by viewModel.countMateriSelesai.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = BgSkyLight,
        bottomBar = {
            ArabicSpeakBottomBar(
                currentRoute = BottomNavTab.BERANDA.route,
                onSelectTab = onBottomTabSelected
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                // Header: Salam + Nama Anak + Star Badge + Profil Avatar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Assalamu'alaikum,",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = TextSecondary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                        Text(
                            text = "${user?.namaAnak ?: "Sahabat"}!",
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextDark
                            )
                        )
                    }
                    StarBadgePill(
                        stars = totalBintang,
                        onClick = onOpenProgres
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Surface(
                        shape = CircleShape,
                        border = BorderStroke(2.dp, BorderSoft),
                        color = SurfaceWhite,
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .clickable { onOpenProfil() }
                            .testTag("dashboard_profile_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            KidAvatarView(
                                avatarId = user?.avatar ?: "avatar_1",
                                size = 46.dp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                DziibanSpeechBanner(
                    message = "Ayo belajar hari ini! Dziiban menunggumu. ($countSelesai dari 9 materi selesai)",
                    backgroundColor = PastelYellowLight
                )

                Spacer(modifier = Modifier.height(22.dp))

                // Menu utama 2x2
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DashboardMenuCard(
                        title = "Belajar",
                        subtitle = "Huruf & kata",
                        icon = Icons.Rounded.MenuBook,
                        containerColor = PastelBlueLight,
                        iconTint = BlueDark,
                        onClick = onOpenBelajar,
                        modifier = Modifier.weight(1f).testTag("card_belajar")
                    )
                    DashboardMenuCard(
                        title = "Latihan Bicara",
                        subtitle = "Mikrofon",
                        icon = Icons.Rounded.Mic,
                        containerColor = PastelMintLight,
                        iconTint = MintDark,
                        onClick = onOpenLatihan,
                        modifier = Modifier.weight(1f).testTag("card_latihan")
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    DashboardMenuCard(
                        title = "Permainan",
                        subtitle = "Kuis seru",
                        icon = Icons.Rounded.SportsEsports,
                        containerColor = PastelYellowLight,
                        iconTint = Color(0xFFD97706),
                        onClick = onOpenPermainan,
                        modifier = Modifier.weight(1f).testTag("card_permainan")
                    )
                    DashboardMenuCard(
                        title = "Progres",
                        subtitle = "Capaianku",
                        icon = Icons.Rounded.Analytics,
                        containerColor = PastelLavender,
                        iconTint = LavenderDark,
                        onClick = onOpenProgres,
                        modifier = Modifier.weight(1f).testTag("card_progres")
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Profil Anak shortcut card
                KidCard(
                    onClick = onOpenProfil,
                    containerColor = SurfaceWhite,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("card_profil_shortcut")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        KidAvatarView(
                            avatarId = user?.avatar ?: "avatar_1",
                            size = 48.dp
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Profil & Panel Orang Tua",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Kelas ${user?.kelas ?: 1} SD • Batas harian ${user?.batasMenitHarian ?: 30} menit",
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DashboardMenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    iconTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    KidCard(
        onClick = onClick,
        containerColor = containerColor,
        modifier = modifier.height(166.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                shape = CircleShape,
                color = SurfaceWhite.copy(alpha = 0.78f),
                modifier = Modifier.size(60.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTint,
                        modifier = Modifier.size(34.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium.copy(
                    color = TextSecondary
                )
            )
        }
    }
}
