package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.ImageSearch
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.KidAvatarView
import com.example.ui.components.KidCard
import com.example.ui.components.KidPrimaryButton
import com.example.ui.components.KidTopBar
import com.example.ui.components.KosakataIllustration
import com.example.ui.components.StarBadgePill
import com.example.ui.components.StarDisplayRow
import com.example.ui.components.DziibanSpeechBanner
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.BgSkyLight
import com.example.ui.theme.BlueDark
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.ErrorBgSoft
import com.example.ui.theme.LavenderDark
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
import com.example.viewmodel.QuizType

@Composable
fun KuisMenuScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit,
    onStartQuiz: () -> Unit
) {
    val allMateri by viewModel.allMateri.collectAsStateWithLifecycle()
    val kosakataTopics = allMateri.filter { it.jenis == Constants.JENIS_KOSAKATA }
    var selectedMateriId by remember { mutableIntStateOf(0) } // 0 = Semua Kosakata

    Scaffold(
        containerColor = BgSkyLight,
        topBar = { KidTopBar(title = "Permainan & Kuis", onBack = onBack) }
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
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                DziibanSpeechBanner(
                    message = "Pilih tema dan jenis permainan untuk mengumpulkan bintang!",
                    backgroundColor = PastelYellowLight
                )

                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "Pilih Tema Kosakata",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedMateriId == 0,
                            onClick = { selectedMateriId = 0 },
                            label = { Text("Semua Tema", fontWeight = FontWeight.Bold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PastelBlue,
                                selectedLabelColor = TextDark
                            )
                        )
                    }
                    items(kosakataTopics, key = { it.id }) { materi ->
                        FilterChip(
                            selected = selectedMateriId == materi.id,
                            onClick = { selectedMateriId = materi.id },
                            label = { Text(materi.judul, fontWeight = FontWeight.SemiBold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PastelBlue,
                                selectedLabelColor = TextDark
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "Pilih Jenis Kuis",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(10.dp))

                val modes = listOf(
                    Triple(QuizType.PILIHAN_GANDA, Icons.Rounded.Quiz, PastelBlueLight),
                    Triple(QuizType.TEBAK_GAMBAR, Icons.Rounded.ImageSearch, PastelMintLight),
                    Triple(QuizType.COCOKKAN_SUARA, Icons.Rounded.GraphicEq, PastelYellowLight),
                    Triple(QuizType.TEBAK_ARTI, Icons.Rounded.Translate, PastelLavender)
                )

                modes.forEach { (type, icon, color) ->
                    QuizModeCard(
                        title = type.label,
                        subtitle = type.description,
                        icon = icon,
                        containerColor = color,
                        onClick = {
                            viewModel.startQuiz(
                                quizType = type,
                                materiIdFilter = if (selectedMateriId == 0) null else selectedMateriId
                            )
                            onStartQuiz()
                        }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun QuizModeCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    onClick: () -> Unit
) {
    KidCard(
        onClick = onClick,
        containerColor = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quiz_mode_$title")
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SurfaceWhite,
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, tint = TextDark, modifier = Modifier.size(30.dp))
                }
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun KuisScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit,
    onQuizFinished: () -> Unit
) {
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val totalBintang by viewModel.totalBintang.collectAsStateWithLifecycle()
    val audioMsg by viewModel.audioStatusMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val question = quizState.questions.getOrNull(quizState.currentIndex)

    LaunchedEffect(question?.id) {
        if (question != null && quizState.quizType == QuizType.COCOKKAN_SUARA) {
            viewModel.playAudio(question.audioUrl, question.arabText)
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
                title = "Kuis",
                onBack = onBack,
                trailingContent = {
                    Text(
                        text = "${quizState.currentIndex + 1}/${quizState.questions.size.coerceAtLeast(1)}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    StarBadgePill(stars = totalBintang)
                }
            )
        }
    ) { innerPadding ->
        if (question == null) return@Scaffold

        val progress = (quizState.currentIndex + 1).toFloat() / quizState.questions.size.coerceAtLeast(1)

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
                    .padding(horizontal = 24.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = MintDark,
                    trackColor = BorderSoft
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = question.promptText,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                when (quizState.quizType) {
                    QuizType.PILIHAN_GANDA -> {
                        Text(
                            text = question.arabText,
                            fontFamily = ArabicFontFamily,
                            fontSize = 72.sp,
                            color = TextDark,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        KidPrimaryButton(
                            text = "Dengarkan",
                            icon = Icons.AutoMirrored.Rounded.VolumeUp,
                            containerColor = PastelBlue,
                            onClick = { viewModel.playAudio(question.audioUrl, question.arabText) },
                            testTag = "quiz_dengarkan"
                        )
                    }
                    QuizType.TEBAK_GAMBAR -> {
                        KosakataIllustration(
                            gambarKey = question.gambarUrl,
                            labelDescription = question.artiIndonesia,
                            size = 134.dp
                        )
                    }
                    QuizType.COCOKKAN_SUARA -> {
                        KidPrimaryButton(
                            text = "Putar Suara Kata",
                            icon = Icons.AutoMirrored.Rounded.VolumeUp,
                            containerColor = PastelBlue,
                            onClick = { viewModel.playAudio(question.audioUrl, question.arabText) },
                            testTag = "quiz_putar_suara"
                        )
                    }
                    QuizType.TEBAK_ARTI -> {
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = PastelYellowLight,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = question.artiIndonesia,
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontSize = 30.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark
                                ),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 22.dp, horizontal = 16.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                val letters = listOf("A", "B", "C", "D")
                question.options.forEachIndexed { idx, opt ->
                    val isSelected = quizState.selectedOptionId == opt.id
                    val isCorrectOption = opt.id == question.correctOptionId
                    val bgColor = when {
                        !quizState.isAnswerChecked -> SurfaceWhite
                        isCorrectOption -> PastelMintLight
                        isSelected && !isCorrectOption -> ErrorBgSoft
                        else -> SurfaceWhite
                    }
                    val border = when {
                        quizState.isAnswerChecked && isCorrectOption -> BorderStroke(2.dp, MintDark)
                        quizState.isAnswerChecked && isSelected && !isCorrectOption -> BorderStroke(2.dp, Color(0xFFEF4444))
                        else -> BorderStroke(1.dp, BorderSoft)
                    }

                    Surface(
                        onClick = { viewModel.selectQuizOption(opt.id) },
                        enabled = !quizState.isAnswerChecked,
                        shape = RoundedCornerShape(20.dp),
                        color = bgColor,
                        border = border,
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .testTag("quiz_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${letters.getOrElse(idx) { "" }}.",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = BlueDark
                                ),
                                modifier = Modifier.width(34.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = opt.label,
                                    fontFamily = if (opt.isArabic) ArabicFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                                    fontSize = if (opt.isArabic) 28.sp else 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark
                                )
                                if (opt.subLabel.isNotBlank()) {
                                    Text(
                                        text = opt.subLabel,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                            if (quizState.isAnswerChecked && isCorrectOption) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Benar",
                                    tint = MintDark
                                )
                            }
                        }
                    }
                }

                if (quizState.isAnswerChecked) {
                    Spacer(modifier = Modifier.height(14.dp))
                    val answeredRight = quizState.selectedOptionId == question.correctOptionId
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (answeredRight) PastelMintLight else PastelYellowLight,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (answeredRight) {
                                "Benar! ${question.arabText} (${question.transliterasi}) artinya ${question.artiIndonesia}."
                            } else {
                                "Jawaban yang tepat: ${question.arabText} (${question.transliterasi}) = ${question.artiIndonesia}."
                            },
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    KidPrimaryButton(
                        text = if (quizState.currentIndex + 1 < quizState.questions.size) "Soal Berikutnya" else "Lihat Hasil Kuis",
                        containerColor = PastelBlue,
                        onClick = { viewModel.nextQuizQuestion(onQuizFinished) },
                        testTag = "quiz_next_button"
                    )
                }
            }
        }
    }
}

@Composable
fun HasilKuisScreen(
    viewModel: ArabicSpeakViewModel,
    onRetryQuiz: () -> Unit,
    onBackHome: () -> Unit
) {
    val user by viewModel.currentUser.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val result = quizState.lastSavedResult

    val skor = result?.skor ?: 0
    val bintang = result?.bintang ?: 0
    val benar = result?.jumlahBenar ?: quizState.correctCount
    val total = result?.jumlahSoal ?: quizState.questions.size

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgSkyLight)
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            KidAvatarView(avatarId = user?.avatar ?: "avatar_1", size = 112.dp)
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "Selamat, ${user?.namaAnak ?: "Sahabat"}!",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            StarDisplayRow(earnedStars = bintang, maxStars = 3, starSize = 48.dp)
            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                shape = RoundedCornerShape(24.dp),
                color = PastelYellowLight,
                border = BorderStroke(2.dp, PastelYellow),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 24.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Skor",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "$skor",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 56.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    )
                    Text(
                        text = "$benar dari $total benar",
                        style = MaterialTheme.typography.titleMedium.copy(color = TextSecondary)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            KidPrimaryButton(
                text = "Ulangi Kuis",
                icon = Icons.Rounded.Replay,
                containerColor = PastelMint,
                onClick = {
                    viewModel.startQuiz(
                        quizType = quizState.quizType,
                        materiIdFilter = if (quizState.materiTitle == "Semua Kosakata") null else quizState.materiId
                    )
                    onRetryQuiz()
                },
                testTag = "hasil_kuis_ulangi"
            )
            Spacer(modifier = Modifier.height(12.dp))
            KidPrimaryButton(
                text = "Ke Beranda",
                icon = Icons.Rounded.Home,
                containerColor = PastelBlue,
                onClick = onBackHome,
                testTag = "hasil_kuis_beranda"
            )
        }
    }
}
