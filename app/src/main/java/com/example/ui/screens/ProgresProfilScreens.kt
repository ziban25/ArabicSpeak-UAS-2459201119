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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.ArabicSpeakBottomBar
import com.example.ui.components.BottomNavTab
import com.example.ui.components.KidAvatarView
import com.example.ui.components.KidCard
import com.example.ui.components.KidPrimaryButton
import com.example.ui.components.KidTopBar
import com.example.ui.theme.BgSkyLight
import com.example.ui.theme.BlueDark
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.ErrorBgSoft
import com.example.ui.theme.ErrorTextDark
import com.example.ui.theme.MintDark
import com.example.ui.theme.PastelBlue
import com.example.ui.theme.PastelBlueLight
import com.example.ui.theme.PastelLavender
import com.example.ui.theme.PastelMint
import com.example.ui.theme.PastelMintLight
import com.example.ui.theme.PastelYellow
import com.example.ui.theme.PastelYellowLight
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextSecondary
import com.example.utils.Constants
import com.example.viewmodel.ArabicSpeakViewModel
import kotlinx.coroutines.launch

@Composable
fun ProgresScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit,
    onBottomTabSelected: (BottomNavTab) -> Unit
) {
    val countSelesai by viewModel.countMateriSelesai.collectAsStateWithLifecycle()
    val countLatihan by viewModel.countLatihan.collectAsStateWithLifecycle()
    val avgSkor by viewModel.avgSkorKuis.collectAsStateWithLifecycle()
    val totalBintang by viewModel.totalBintang.collectAsStateWithLifecycle()
    val riwayatLatihan by viewModel.riwayatLatihan.collectAsStateWithLifecycle()
    val hasilKuis by viewModel.hasilKuisList.collectAsStateWithLifecycle()

    val totalMateri = 9
    val progressRatio = (countSelesai.toFloat() / totalMateri).coerceIn(0f, 1f)

    Scaffold(
        containerColor = BgSkyLight,
        topBar = { KidTopBar(title = "Progres Saya", onBack = onBack) },
        bottomBar = {
            ArabicSpeakBottomBar(
                currentRoute = BottomNavTab.PROGRES.route,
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
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
            ) {
                item {
                    KidCard(containerColor = SurfaceWhite, modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "Materi selesai: $countSelesai dari $totalMateri",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            LinearProgressIndicator(
                                progress = { progressRatio },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .clip(RoundedCornerShape(6.dp)),
                                color = MintDark,
                                trackColor = BorderSoft
                            )
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatMiniCard(
                            value = "$countLatihan",
                            label = "Latihan",
                            color = PastelMintLight,
                            modifier = Modifier.weight(1f)
                        )
                        StatMiniCard(
                            value = "$avgSkor",
                            label = "Nilai kuis",
                            color = PastelLavender,
                            modifier = Modifier.weight(1f)
                        )
                        StatMiniCard(
                            value = "$totalBintang",
                            label = "Bintang",
                            color = PastelYellowLight,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    Text(
                        text = "Riwayat",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                if (hasilKuis.isEmpty() && riwayatLatihan.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = SurfaceWhite,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Belum ada riwayat latihan atau kuis. Ayo mulai belajar bersama Dziiban!",
                                style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(24.dp)
                            )
                        }
                    }
                } else {
                    items(hasilKuis.take(5), key = { "kuis_${it.id}" }) { kuis ->
                        HistoryRowCard(
                            title = "Kuis ${kuis.judulMateri} (${kuis.jenisKuis})",
                            trailing = "Skor ${kuis.skor} • ${kuis.bintang}⭐"
                        )
                    }
                    items(riwayatLatihan.take(15), key = { "lat_${it.id}" }) { lat ->
                        val statusTag = if (lat.sesuai) "Sesuai ✓" else "Coba lagi"
                        HistoryRowCard(
                            title = "Latihan ${lat.itemLabel}",
                            trailing = "$statusTag • ${lat.waktu.take(10)}"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = color,
        modifier = modifier.height(92.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(color = TextSecondary)
            )
        }
    }
}

@Composable
private fun HistoryRowCard(title: String, trailing: String) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = trailing,
                style = MaterialTheme.typography.labelMedium.copy(color = TextSecondary)
            )
        }
    }
}

@Composable
fun ProfilScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit,
    onOpenParentPanel: () -> Unit,
    onLoggedOut: () -> Unit
) {
    val user by viewModel.currentUser.collectAsStateWithLifecycle()
    val soundEnabled by viewModel.soundEnabled.collectAsStateWithLifecycle()
    val slowSpeech by viewModel.slowSpeech.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    var showEditProfileDialog by remember { mutableStateOf(false) }
    var showSoundDialog by remember { mutableStateOf(false) }
    var showAppInfoDialog by remember { mutableStateOf(false) }
    var showPinDialog by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf<String?>(null) }

    if (showEditProfileDialog && user != null) {
        var editName by remember { mutableStateOf(user!!.namaAnak) }
        var editKelas by remember { mutableIntStateOf(user!!.kelas) }
        var editAvatar by remember { mutableStateOf(user!!.avatar) }
        var editNameError by remember { mutableStateOf<String?>(null) }

        AlertDialog(
            onDismissRequest = { showEditProfileDialog = false },
            title = { Text("Ubah Profil Anak", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = editName,
                        onValueChange = {
                            editName = it
                            editNameError = null
                        },
                        label = { Text("Nama anak") },
                        singleLine = true,
                        isError = editNameError != null,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (editNameError != null) {
                        Text(
                            text = editNameError!!,
                            color = ErrorTextDark,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    Text("Kelas SD:", fontWeight = FontWeight.SemiBold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        (1..6).forEach { g ->
                            FilterChip(
                                selected = editKelas == g,
                                onClick = { editKelas = g },
                                label = { Text("$g") },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = PastelBlue)
                            )
                        }
                    }
                    Text("Avatar:", fontWeight = FontWeight.SemiBold)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Constants.AVATARS.forEach { av ->
                            Surface(
                                shape = CircleShape,
                                border = if (editAvatar == av) BorderStroke(3.dp, BlueDark) else null,
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .clickable { editAvatar = av }
                            ) {
                                KidAvatarView(avatarId = av, size = 50.dp)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (editName.trim().isEmpty()) {
                        editNameError = "Nama anak tidak boleh kosong"
                    } else {
                        viewModel.updateProfile(editName.trim(), editKelas, editAvatar) {
                            showEditProfileDialog = false
                        }
                    }
                }) {
                    Text("Simpan", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditProfileDialog = false }) { Text("Batal") }
            }
        )
    }

    if (showSoundDialog) {
        AlertDialog(
            onDismissRequest = { showSoundDialog = false },
            title = { Text("Pengaturan Suara", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Suara pengucapan aktif", style = MaterialTheme.typography.bodyLarge)
                        Switch(checked = soundEnabled, onCheckedChange = { viewModel.toggleSoundEnabled(it) })
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Pelafalan pelan (anak pemula)", style = MaterialTheme.typography.bodyLarge)
                        Switch(checked = slowSpeech, onCheckedChange = { viewModel.toggleSlowSpeech(it) })
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showSoundDialog = false }) { Text("Tutup", fontWeight = FontWeight.Bold) }
            }
        )
    }

    if (showAppInfoDialog) {
        AlertDialog(
            onDismissRequest = { showAppInfoDialog = false },
            title = { Text("Pengaturan & Info Aplikasi", fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "ARABIC SPEAK v1.0\n\n" +
                        "Aplikasi belajar huruf hijaiyah & kosakata bahasa Arab untuk siswa SD.\n\n" +
                        "Catatan penting: Latihan pengucapan menggunakan pengenalan kata (SpeechRecognizer ar-SA) untuk mencocokkan kata target, bukan penilaian makhraj atau tajwid. Untuk bacaan yang tepat, anak tetap perlu belajar bersama guru."
                )
            },
            confirmButton = {
                TextButton(onClick = { showAppInfoDialog = false }) { Text("Mengerti", fontWeight = FontWeight.Bold) }
            }
        )
    }

    if (showPinDialog) {
        AlertDialog(
            onDismissRequest = {
                showPinDialog = false
                pinInput = ""
                pinError = null
            },
            title = { Text("Masukkan PIN Orang Tua", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Masukkan 4 angka PIN untuk membuka Panel Orang Tua.")
                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = {
                            if (it.length <= 4 && it.all { ch -> ch.isDigit() }) {
                                pinInput = it
                                pinError = null
                            }
                        },
                        label = { Text("PIN (4 angka)") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        isError = pinError != null,
                        modifier = Modifier.fillMaxWidth().testTag("parent_pin_input")
                    )
                    if (pinError != null) {
                        Text(pinError!!, color = ErrorTextDark, style = MaterialTheme.typography.labelMedium)
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        scope.launch {
                            val ok = viewModel.verifyParentPin(pinInput)
                            if (ok) {
                                showPinDialog = false
                                pinInput = ""
                                pinError = null
                                onOpenParentPanel()
                            } else {
                                pinError = "PIN salah. Coba lagi."
                            }
                        }
                    },
                    modifier = Modifier.testTag("parent_pin_confirm")
                ) {
                    Text("Buka Panel", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showPinDialog = false
                    pinInput = ""
                    pinError = null
                }) { Text("Batal") }
            }
        )
    }

    Scaffold(
        containerColor = BgSkyLight,
        topBar = { KidTopBar(title = "Profil", onBack = onBack) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 580.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                KidAvatarView(avatarId = user?.avatar ?: "avatar_1", size = 104.dp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = user?.namaAnak ?: "Anak",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "Kelas ${user?.kelas ?: 1}",
                    style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary)
                )
                Spacer(modifier = Modifier.height(10.dp))
                TextButton(
                    onClick = { showEditProfileDialog = true },
                    modifier = Modifier.testTag("edit_profile_button")
                ) {
                    Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Ubah Profil & Avatar", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(18.dp))

                ProfileMenuRow(
                    title = "Pengaturan Suara",
                    icon = Icons.Rounded.VolumeUp,
                    containerColor = SurfaceWhite,
                    onClick = { showSoundDialog = true },
                    testTag = "menu_pengaturan_suara"
                )
                Spacer(modifier = Modifier.height(12.dp))

                ProfileMenuRow(
                    title = "Pengaturan Aplikasi",
                    icon = Icons.Rounded.Info,
                    containerColor = SurfaceWhite,
                    onClick = { showAppInfoDialog = true },
                    testTag = "menu_pengaturan_aplikasi"
                )
                Spacer(modifier = Modifier.height(12.dp))

                ProfileMenuRow(
                    title = "Panel Orang Tua",
                    icon = Icons.Rounded.Shield,
                    containerColor = PastelYellowLight,
                    onClick = { showPinDialog = true },
                    testTag = "menu_panel_orang_tua"
                )

                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.height(28.dp))

                KidPrimaryButton(
                    text = "Keluar",
                    icon = Icons.AutoMirrored.Rounded.Logout,
                    containerColor = SurfaceWhite,
                    contentColor = ErrorTextDark,
                    onClick = { viewModel.logout(onLoggedOut) },
                    testTag = "logout_button"
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ProfileMenuRow(
    title: String,
    icon: ImageVector,
    containerColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    KidCard(
        onClick = onClick,
        containerColor = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = title, tint = TextDark)
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
        }
    }
}

@Composable
fun PanelOrangTuaScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit
) {
    val user by viewModel.currentUser.collectAsStateWithLifecycle()
    val countSelesai by viewModel.countMateriSelesai.collectAsStateWithLifecycle()
    val avgSkor by viewModel.avgSkorKuis.collectAsStateWithLifecycle()
    val totalBintang by viewModel.totalBintang.collectAsStateWithLifecycle()
    val hasilKuis by viewModel.hasilKuisList.collectAsStateWithLifecycle()
    val usedSeconds by viewModel.usedSecondsToday.collectAsStateWithLifecycle()

    var dailyLimit by remember(user?.batasMenitHarian) {
        mutableIntStateOf(user?.batasMenitHarian ?: 30)
    }
    var savedBanner by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = BgSkyLight,
        topBar = { KidTopBar(title = "Panel Orang Tua", onBack = onBack) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 580.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = PastelBlueLight,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Perkembangan ${user?.namaAnak ?: "Anak"}",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        SummaryLine("Materi selesai", "$countSelesai / 9")
                        SummaryLine("Rata-rata kuis", "$avgSkor")
                        SummaryLine("Bintang", "$totalBintang")
                        SummaryLine("Pemakaian hari ini", "${usedSeconds / 60} menit")
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Hasil Kuis Terakhir",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(10.dp))

                if (hasilKuis.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SurfaceWhite,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Belum ada hasil kuis yang tercatat.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    hasilKuis.take(5).forEach { item ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = SurfaceWhite,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${item.judulMateri} (${item.jenisKuis})",
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "${item.skor}",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = BlueDark
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Batas Harian",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = PastelYellowLight,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                if (dailyLimit > 5) {
                                    dailyLimit -= 5
                                    savedBanner = false
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(PastelBlue)
                                .testTag("limit_minus_button")
                        ) {
                            Icon(Icons.Rounded.Remove, contentDescription = "Kurangi durasi", tint = TextDark)
                        }

                        Text(
                            text = "$dailyLimit menit",
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                        )

                        IconButton(
                            onClick = {
                                if (dailyLimit < 180) {
                                    dailyLimit += 5
                                    savedBanner = false
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(PastelBlue)
                                .testTag("limit_plus_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = "Tambah durasi", tint = TextDark)
                        }
                    }
                }

                if (savedBanner) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = PastelMintLight,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Pengaturan batas harian berhasil disimpan ($dailyLimit menit).",
                            color = TextDark,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(12.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))
                KidPrimaryButton(
                    text = "Simpan",
                    containerColor = PastelMint,
                    onClick = {
                        viewModel.updateDailyLimit(dailyLimit) {
                            savedBanner = true
                        }
                    },
                    testTag = "parent_save_button"
                )
            }
        }
    }
}

@Composable
private fun SummaryLine(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
        Text(text = value, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
    }
}

/**
 * Layar Istirahat ketika batas durasi harian anak tercapai (Aturan Bisnis BR-06).
 * Hanya dapat dibuka kembali dengan PIN orang tua.
 */
@Composable
fun IstirahatScreen(
    viewModel: ArabicSpeakViewModel
) {
    val scope = rememberCoroutineScope()
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgSkyLight)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = CircleShape,
                color = PastelLavender,
                modifier = Modifier.size(96.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Bedtime,
                        contentDescription = "Waktunya istirahat",
                        tint = TextDark,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            KidAvatarView(avatarId = "avatar_1", size = 96.dp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Waktunya Istirahat Dulu Ya!",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Batas belajar harian hari ini sudah tercapai. Istirahatkan matamu sejenak!",
                style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = pinInput,
                onValueChange = {
                    if (it.length <= 4 && it.all { ch -> ch.isDigit() }) {
                        pinInput = it
                        pinError = null
                    }
                },
                label = { Text("PIN Orang Tua (+15 menit)") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                isError = pinError != null,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            )
            if (pinError != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(pinError!!, color = ErrorTextDark, style = MaterialTheme.typography.labelMedium)
            }
            Spacer(modifier = Modifier.height(16.dp))
            KidPrimaryButton(
                text = "Buka dengan PIN Orang Tua",
                icon = Icons.Rounded.Lock,
                containerColor = PastelBlue,
                onClick = {
                    scope.launch {
                        if (viewModel.verifyParentPin(pinInput)) {
                            viewModel.unlockBreakWithExtraMinutes(15)
                            pinInput = ""
                            pinError = null
                        } else {
                            pinError = "PIN orang tua salah."
                        }
                    }
                }
            )
        }
    }
}
