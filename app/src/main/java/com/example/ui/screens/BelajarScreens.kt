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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.entity.HurufHijaiyahEntity
import com.example.data.entity.KosakataEntity
import com.example.data.entity.MateriEntity
import com.example.ui.components.ArabicSpeakBottomBar
import com.example.ui.components.BottomNavTab
import com.example.ui.components.KidCard
import com.example.ui.components.KidPrimaryButton
import com.example.ui.components.KidTopBar
import com.example.ui.components.KosakataIllustration
import com.example.ui.components.DziibanSpeechBanner
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.BgSkyLight
import com.example.ui.theme.BlueDark
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.MintDark
import com.example.ui.theme.PastelBlue
import com.example.ui.theme.PastelBlueLight
import com.example.ui.theme.PastelLavender
import com.example.ui.theme.PastelMint
import com.example.ui.theme.PastelMintLight
import com.example.ui.theme.PastelPeach
import com.example.ui.theme.PastelPinkSoft
import com.example.ui.theme.PastelYellow
import com.example.ui.theme.PastelYellowLight
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextSecondary
import com.example.utils.Constants
import com.example.viewmodel.ArabicSpeakViewModel

@Composable
fun MenuBelajarScreen(
    onBack: () -> Unit,
    onOpenHuruf: () -> Unit,
    onOpenKosakata: () -> Unit,
    onBottomTabSelected: (BottomNavTab) -> Unit
) {
    Scaffold(
        containerColor = BgSkyLight,
        topBar = { KidTopBar(title = "Belajar", onBack = onBack) },
        bottomBar = {
            ArabicSpeakBottomBar(
                currentRoute = BottomNavTab.BELAJAR.route,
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
                    .widthIn(max = 580.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                KidCard(
                    onClick = onOpenHuruf,
                    containerColor = PastelBlueLight,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                        .testTag("menu_huruf_card")
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "أ ب ت",
                            fontFamily = ArabicFontFamily,
                            fontSize = 44.sp,
                            color = TextDark,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Huruf Hijaiyah",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "28 huruf, lengkap dengan suara & makhraj",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                KidCard(
                    onClick = onOpenKosakata,
                    containerColor = PastelMintLight,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                        .testTag("menu_kosakata_card")
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "كَلِمَة",
                            fontFamily = ArabicFontFamily,
                            fontSize = 44.sp,
                            color = TextDark,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Kosakata",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "8 tema kata sehari-hari (35 kosakata)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                DziibanSpeechBanner(
                    message = "Mau belajar apa hari ini? Pilih kartu di atas ya!",
                    backgroundColor = PastelYellowLight
                )
            }
        }
    }
}

@Composable
fun DaftarHurufScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit,
    onSelectHuruf: (Int) -> Unit
) {
    val hurufList by viewModel.allHuruf.collectAsStateWithLifecycle()
    val learnedIds by viewModel.learnedHurufIds.collectAsStateWithLifecycle()
    val nextIndex = hurufList.indexOfFirst { !learnedIds.contains(it.id) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgSkyLight)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        KidTopBar(title = "Huruf Hijaiyah", onBack = onBack)

        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(hurufList, key = { it.id }) { huruf ->
                    val isLearned = learnedIds.contains(huruf.id)
                    val isNext = nextIndex >= 0 && hurufList[nextIndex].id == huruf.id
                    val cardColor = when {
                        isLearned -> PastelMintLight
                        isNext -> PastelYellowLight
                        else -> SurfaceWhite
                    }
                    Surface(
                        onClick = { onSelectHuruf(huruf.id) },
                        shape = RoundedCornerShape(20.dp),
                        color = cardColor,
                        shadowElevation = 2.dp,
                        border = if (isNext) BorderStroke(2.dp, PastelYellow) else null,
                        modifier = Modifier
                            .aspectRatio(1f)
                            .testTag("huruf_item_${huruf.urutan}")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = huruf.hurufArab,
                                fontFamily = ArabicFontFamily,
                                fontSize = 36.sp,
                                color = TextDark,
                                fontWeight = FontWeight.Bold
                            )
                            if (isLearned) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "Sudah dipelajari",
                                    tint = MintDark,
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(6.dp)
                                        .size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            Text(
                text = "${learnedIds.size} dari ${hurufList.size.coerceAtLeast(28)} huruf selesai",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp)
            )
        }
    }
}

@Composable
fun DetailHurufScreen(
    viewModel: ArabicSpeakViewModel,
    hurufId: Int,
    onBack: () -> Unit,
    onNavigateHuruf: (Int) -> Unit,
    onPracticeHuruf: (HurufHijaiyahEntity) -> Unit
) {
    val hurufList by viewModel.allHuruf.collectAsStateWithLifecycle()
    val audioMsg by viewModel.audioStatusMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val index = hurufList.indexOfFirst { it.id == hurufId }
    val huruf = hurufList.getOrNull(index)

    LaunchedEffect(huruf?.id) {
        if (huruf != null) {
            viewModel.markHurufLearned(huruf)
        }
    }

    LaunchedEffect(audioMsg) {
        if (audioMsg != null) {
            snackbarHostState.showSnackbar(audioMsg!!)
            viewModel.clearAudioStatus()
        }
    }

    Scaffold(
        containerColor = BgSkyLight,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            KidTopBar(
                title = "Huruf ${huruf?.transliterasi ?: ""}",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        if (huruf == null) return@Scaffold
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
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
                KidCard(
                    containerColor = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 28.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = huruf.hurufArab,
                            fontFamily = ArabicFontFamily,
                            fontSize = 112.sp,
                            color = TextDark,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = huruf.transliterasi,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextDark
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                KidPrimaryButton(
                    text = "Dengarkan",
                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                    containerColor = PastelBlue,
                    onClick = { viewModel.playAudio(huruf.audioUrl, huruf.hurufArab) },
                    testTag = "detail_huruf_dengarkan"
                )

                Spacer(modifier = Modifier.height(12.dp))

                KidPrimaryButton(
                    text = "Ulangi",
                    icon = Icons.Rounded.Repeat,
                    containerColor = PastelMint,
                    onClick = { viewModel.playAudio(huruf.audioUrl, huruf.hurufArab) },
                    testTag = "detail_huruf_ulangi"
                )

                Spacer(modifier = Modifier.height(12.dp))

                KidPrimaryButton(
                    text = "Coba Ucapkan",
                    icon = Icons.Rounded.Mic,
                    containerColor = PastelBlueLight,
                    onClick = { onPracticeHuruf(huruf) },
                    testTag = "detail_huruf_latihan"
                )

                Spacer(modifier = Modifier.height(18.dp))

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = PastelYellowLight,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Makhraj",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextDark
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = huruf.makhraj,
                            style = MaterialTheme.typography.bodyLarge.copy(color = TextDark)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val prevHuruf = if (index > 0) hurufList[index - 1] else null
                    val nextHuruf = if (index in 0 until hurufList.lastIndex) hurufList[index + 1] else null

                    Button(
                        onClick = { prevHuruf?.let { onNavigateHuruf(it.id) } },
                        enabled = prevHuruf != null,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceWhite,
                            contentColor = TextDark
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Sebelum", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { nextHuruf?.let { onNavigateHuruf(it.id) } },
                        enabled = nextHuruf != null,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceWhite,
                            contentColor = TextDark
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("Lanjut", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}

@Composable
fun DaftarKategoriScreen(
    viewModel: ArabicSpeakViewModel,
    mode: String,
    onBack: () -> Unit,
    onSelectKategori: (Int) -> Unit,
    onBottomTabSelected: (BottomNavTab) -> Unit
) {
    val allMateri by viewModel.allMateri.collectAsStateWithLifecycle()
    val kosakataMateri = allMateri.filter { it.jenis == Constants.JENIS_KOSAKATA }
    val allKosakata by viewModel.allKosakata.collectAsStateWithLifecycle()
    val learnedKosakata by viewModel.learnedKosakataIds.collectAsStateWithLifecycle()

    val isLatihan = mode == Constants.MODE_LATIHAN

    Scaffold(
        containerColor = BgSkyLight,
        topBar = {
            KidTopBar(
                title = if (isLatihan) "Pilih Tema Latihan" else "Kosakata",
                onBack = onBack
            )
        },
        bottomBar = {
            if (isLatihan) {
                ArabicSpeakBottomBar(
                    currentRoute = BottomNavTab.LATIHAN.route,
                    onSelectTab = onBottomTabSelected
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
            ) {
                items(kosakataMateri, key = { it.id }) { materi ->
                    val (arabSample, cardTint) = categoryMeta(materi.kategori)
                    val words = allKosakata.filter { it.materiId == materi.id }
                    val learnedCount = words.count { learnedKosakata.contains(it.id) }

                    KidCard(
                        onClick = { onSelectKategori(materi.id) },
                        containerColor = cardTint,
                        modifier = Modifier
                            .height(148.dp)
                            .testTag("kategori_card_${materi.id}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = arabSample,
                                fontFamily = ArabicFontFamily,
                                fontSize = 32.sp,
                                color = TextDark,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = materi.judul,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark
                                ),
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "$learnedCount/${words.size} kata",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun categoryMeta(kategori: String): Pair<String, Color> = when (kategori) {
    "Hewan" -> "حَيَوَان" to PastelBlueLight
    "Buah-buahan" -> "فَاكِهَة" to PastelMintLight
    "Warna" -> "أَلْوَان" to PastelYellowLight
    "Angka" -> "أَرْقَام" to PastelLavender
    "Anggota Tubuh" -> "جِسْم" to PastelPeach
    "Benda Sekolah" -> "أَدَوَات" to PastelBlueLight
    "Keluarga" -> "أُسْرَة" to PastelPinkSoft
    "Salam Sehari-hari" -> "تَحِيَّة" to PastelYellowLight
    else -> "كَلِمَة" to SurfaceWhite
}

@Composable
fun DaftarKosakataScreen(
    viewModel: ArabicSpeakViewModel,
    materiId: Int,
    mode: String,
    onBack: () -> Unit,
    onSelectKosakata: (KosakataEntity) -> Unit
) {
    val allMateri by viewModel.allMateri.collectAsStateWithLifecycle()
    val allKosakata by viewModel.allKosakata.collectAsStateWithLifecycle()
    val learnedIds by viewModel.learnedKosakataIds.collectAsStateWithLifecycle()
    val audioMsg by viewModel.audioStatusMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val materi = allMateri.firstOrNull { it.id == materiId }
    val words = allKosakata.filter { it.materiId == materiId }
    val learnedCount = words.count { learnedIds.contains(it.id) }
    val progress = if (words.isNotEmpty()) learnedCount.toFloat() / words.size else 0f

    LaunchedEffect(audioMsg) {
        if (audioMsg != null) {
            snackbarHostState.showSnackbar(audioMsg!!)
            viewModel.clearAudioStatus()
        }
    }

    Scaffold(
        containerColor = BgSkyLight,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            KidTopBar(
                title = materi?.judul ?: "Daftar Kata",
                onBack = onBack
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
                    .padding(horizontal = 20.dp)
            ) {
                Text(
                    text = "$learnedCount dari ${words.size} kata dipelajari",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = MintDark,
                    trackColor = BorderSoft
                )
                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(words, key = { it.id }) { word ->
                        val isLearned = learnedIds.contains(word.id)
                        KidCard(
                            onClick = { onSelectKosakata(word) },
                            containerColor = if (isLearned) PastelMintLight else SurfaceWhite,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("kosakata_row_${word.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = word.kataArab,
                                    fontFamily = ArabicFontFamily,
                                    fontSize = 30.sp,
                                    color = TextDark,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.width(120.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = word.transliterasi,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = TextDark
                                        )
                                    )
                                    Text(
                                        text = word.artiIndonesia,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                                if (isLearned) {
                                    Icon(
                                        imageVector = Icons.Rounded.Check,
                                        contentDescription = "Sudah dipelajari",
                                        tint = MintDark,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                }
                                IconButton(
                                    onClick = { viewModel.playAudio(word.audioUrl, word.kataArab) },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(PastelBlueLight)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = "Dengarkan ${word.artiIndonesia}",
                                        tint = BlueDark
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

@Composable
fun DetailKosakataScreen(
    viewModel: ArabicSpeakViewModel,
    kosakataId: Int,
    onBack: () -> Unit,
    onNavigateWord: (Int) -> Unit,
    onPracticeWord: (KosakataEntity) -> Unit
) {
    val allMateri by viewModel.allMateri.collectAsStateWithLifecycle()
    val allKosakata by viewModel.allKosakata.collectAsStateWithLifecycle()
    val audioMsg by viewModel.audioStatusMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val currentWord = allKosakata.firstOrNull { it.id == kosakataId }
    val themeWords = if (currentWord != null) {
        allKosakata.filter { it.materiId == currentWord.materiId }
    } else emptyList()
    val index = themeWords.indexOfFirst { it.id == kosakataId }
    val materi = allMateri.firstOrNull { it.id == currentWord?.materiId }

    LaunchedEffect(currentWord?.id) {
        if (currentWord != null) {
            viewModel.markKosakataLearned(currentWord)
        }
    }

    LaunchedEffect(audioMsg) {
        if (audioMsg != null) {
            snackbarHostState.showSnackbar(audioMsg!!)
            viewModel.clearAudioStatus()
        }
    }

    Scaffold(
        containerColor = BgSkyLight,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            KidTopBar(
                title = materi?.judul ?: "Kosakata",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        if (currentWord == null) return@Scaffold

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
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
                KosakataIllustration(
                    gambarKey = currentWord.gambarUrl,
                    labelDescription = currentWord.artiIndonesia,
                    size = 136.dp
                )

                Spacer(modifier = Modifier.height(16.dp))

                KidCard(
                    containerColor = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 22.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = currentWord.kataArab,
                            fontFamily = ArabicFontFamily,
                            fontSize = 68.sp,
                            color = TextDark,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${currentWord.transliterasi} = ${currentWord.artiIndonesia}",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = BlueDark
                            ),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                KidPrimaryButton(
                    text = "Dengarkan",
                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                    containerColor = PastelBlue,
                    onClick = { viewModel.playAudio(currentWord.audioUrl, currentWord.kataArab) },
                    testTag = "detail_kata_dengarkan"
                )

                Spacer(modifier = Modifier.height(12.dp))

                KidPrimaryButton(
                    text = "Coba ucapkan",
                    icon = Icons.Rounded.Mic,
                    containerColor = PastelMint,
                    onClick = { onPracticeWord(currentWord) },
                    testTag = "detail_kata_coba_ucapkan"
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val prev = if (index > 0) themeWords[index - 1] else null
                    val next = if (index in 0 until themeWords.lastIndex) themeWords[index + 1] else null

                    Button(
                        onClick = { prev?.let { onNavigateWord(it.id) } },
                        enabled = prev != null,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceWhite,
                            contentColor = TextDark
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Sebelum", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = { next?.let { onNavigateWord(it.id) } },
                        enabled = next != null,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SurfaceWhite,
                            contentColor = TextDark
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("Lanjut", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}
