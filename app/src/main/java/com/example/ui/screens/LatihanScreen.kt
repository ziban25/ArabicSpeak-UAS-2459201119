package com.example.ui.screens

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.KidAvatarView
import com.example.ui.components.KidCard
import com.example.ui.components.KidPrimaryButton
import com.example.ui.components.KidTopBar
import com.example.ui.components.PulsingMicButton
import com.example.ui.components.StarDisplayRow
import com.example.ui.components.DziibanSpeechBanner
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.BgSkyLight
import com.example.ui.theme.BlueDark
import com.example.ui.theme.ErrorBgSoft
import com.example.ui.theme.ErrorTextDark
import com.example.ui.theme.MintDark
import com.example.ui.theme.PastelBlue
import com.example.ui.theme.PastelMint
import com.example.ui.theme.PastelMintLight
import com.example.ui.theme.PastelYellowLight
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextSecondary
import com.example.utils.Constants
import com.example.viewmodel.ArabicSpeakViewModel
import com.example.viewmodel.LatihanStage

@Composable
fun LatihanScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.latihanState.collectAsStateWithLifecycle()
    val allKosakata by viewModel.allKosakata.collectAsStateWithLifecycle()
    val allHuruf by viewModel.allHuruf.collectAsStateWithLifecycle()
    val audioMsg by viewModel.audioStatusMessage.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val snackbarHostState = remember { SnackbarHostState() }
    var showSettingsDialog by remember { mutableStateOf(false) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.startListening()
        } else {
            val activity = context as? Activity
            val shouldShowRationale = activity?.let {
                ActivityCompat.shouldShowRequestPermissionRationale(it, Manifest.permission.RECORD_AUDIO)
            } ?: true
            if (!shouldShowRationale) {
                showSettingsDialog = true
                viewModel.onMicPermissionDenied(permanentlyDenied = true)
            } else {
                viewModel.onMicPermissionDenied(permanentlyDenied = false)
            }
        }
    }

    // Batalkan rekaman jika berpindah aplikasi atau layar dijeda
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                viewModel.cancelListeningToReady()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            viewModel.cancelListeningToReady()
        }
    }

    LaunchedEffect(audioMsg) {
        if (audioMsg != null) {
            snackbarHostState.showSnackbar(audioMsg!!)
            viewModel.clearAudioStatus()
        }
    }

    if (showSettingsDialog) {
        AlertDialog(
            onDismissRequest = { showSettingsDialog = false },
            title = { Text("Izin Mikrofon Diperlukan", fontWeight = FontWeight.Bold) },
            text = {
                Text("Untuk berlatih mengucapkan kata Arab, aktifkan izin mikrofon di Pengaturan aplikasi.")
            },
            confirmButton = {
                TextButton(onClick = {
                    showSettingsDialog = false
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null)
                    )
                    context.startActivity(intent)
                }) {
                    Text("Buka Pengaturan", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSettingsDialog = false }) {
                    Text("Nanti")
                }
            }
        )
    }

    Scaffold(
        containerColor = BgSkyLight,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            KidTopBar(
                title = if (state.stage == LatihanStage.HASIL) "Hasil Latihan" else "Latihan Bicara",
                onBack = {
                    viewModel.cancelListeningToReady()
                    onBack()
                }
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
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (state.stage != LatihanStage.HASIL) {
                    // Keadaan SIAP / MENDENGAR
                    KidCard(
                        containerColor = SurfaceWhite,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp, horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = state.arabText,
                                fontFamily = ArabicFontFamily,
                                fontSize = 72.sp,
                                color = TextDark,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (state.itemType == Constants.JENIS_HURUF) {
                                    state.transliterasi
                                } else {
                                    "${state.transliterasi} = ${state.artiIndonesia}"
                                },
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = BlueDark,
                                    fontWeight = FontWeight.Bold
                                ),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    KidPrimaryButton(
                        text = "Dengarkan contoh",
                        icon = Icons.AutoMirrored.Rounded.VolumeUp,
                        containerColor = PastelBlue,
                        enabled = state.stage == LatihanStage.SIAP,
                        onClick = { viewModel.playAudio(state.audioUrl, state.arabText) },
                        testTag = "latihan_dengarkan_contoh"
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    PulsingMicButton(
                        isListening = state.stage == LatihanStage.MENDENGAR,
                        onClick = {
                            if (state.stage == LatihanStage.MENDENGAR) {
                                viewModel.stopListening()
                            } else {
                                val hasPerm = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasPerm) {
                                    viewModel.startListening()
                                } else {
                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (state.stage == LatihanStage.MENDENGAR) {
                            "Aku mendengarkan…"
                        } else {
                            "Tekan dan bicara"
                        },
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = if (state.stage == LatihanStage.MENDENGAR) MintDark else TextDark,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    if (state.statusError != null) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = ErrorBgSoft,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = state.statusError ?: "",
                                    color = ErrorTextDark,
                                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                if (state.isPermissionPermanentlyDenied) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    TextButton(
                                        onClick = { showSettingsDialog = true },
                                        modifier = Modifier.align(Alignment.CenterHorizontally)
                                    ) {
                                        Text("Buka Pengaturan Izin", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    DziibanSpeechBanner(
                        message = "Ayo coba, jangan takut salah!",
                        backgroundColor = PastelMintLight
                    )
                } else {
                    // Keadaan HASIL
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = if (state.isMatch) PastelMintLight else PastelYellowLight,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 22.dp, horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Yang terdengar:",
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = state.heardText,
                                fontFamily = ArabicFontFamily,
                                fontSize = 54.sp,
                                color = TextDark,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = state.feedbackTitle,
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = state.feedbackMessage,
                        style = MaterialTheme.typography.bodyLarge.copy(color = TextDark),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = state.suggestionMessage,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = BlueDark,
                            fontWeight = FontWeight.SemiBold
                        ),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    StarDisplayRow(earnedStars = state.starsEarned, maxStars = 3, starSize = 44.dp)
                    Spacer(modifier = Modifier.height(16.dp))
                    KidAvatarView(avatarId = "avatar_1", size = 86.dp)
                    Spacer(modifier = Modifier.height(20.dp))

                    KidPrimaryButton(
                        text = "Coba Lagi",
                        icon = Icons.Rounded.Repeat,
                        containerColor = PastelMint,
                        onClick = { viewModel.retryLatihanWord() },
                        testTag = "latihan_coba_lagi"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    KidPrimaryButton(
                        text = "Lanjut",
                        icon = Icons.AutoMirrored.Rounded.ArrowForward,
                        containerColor = PastelBlue,
                        onClick = {
                            if (state.itemType == Constants.JENIS_KOSAKATA) {
                                val words = allKosakata.filter { it.materiId == state.materiId }
                                val idx = words.indexOfFirst { it.id == state.itemId }
                                if (idx in 0 until words.lastIndex) {
                                    viewModel.setupLatihanKosakata(words[idx + 1])
                                } else {
                                    onBack()
                                }
                            } else {
                                val idx = allHuruf.indexOfFirst { it.id == state.itemId }
                                if (idx in 0 until allHuruf.lastIndex) {
                                    viewModel.setupLatihanHuruf(allHuruf[idx + 1])
                                } else {
                                    onBack()
                                }
                            }
                        },
                        testTag = "latihan_lanjut"
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = PastelYellowLight,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Aplikasi membantu berlatih. Untuk bacaan yang benar, tetap belajar bersama guru.",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 14.sp,
                                color = TextDark
                            ),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }
    }
}
