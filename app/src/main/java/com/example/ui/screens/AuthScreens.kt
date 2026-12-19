package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.KidAvatarView
import com.example.ui.components.KidPrimaryButton
import com.example.ui.components.KidTopBar
import com.example.ui.theme.BgSkyLight
import com.example.ui.theme.BlueDark
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.ErrorBgSoft
import com.example.ui.theme.ErrorTextDark
import com.example.ui.theme.PastelBlue
import com.example.ui.theme.PastelBlueLight
import com.example.ui.theme.PastelMintLight
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextDark
import com.example.ui.theme.TextSecondary
import com.example.utils.Constants
import com.example.viewmodel.ArabicSpeakViewModel

@Composable
fun LoginScreen(
    viewModel: ArabicSpeakViewModel,
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val authState by viewModel.authState.collectAsStateWithLifecycle()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgSkyLight)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            KidAvatarView(avatarId = "avatar_1", size = 104.dp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Selamat Datang!",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Ayo belajar bahasa Arab bersama Dziiban",
                style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))

            KidTextField(
                value = email,
                onValueChange = {
                    email = it
                    viewModel.clearAuthErrors()
                },
                label = "Email",
                error = authState.loginEmailError,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
                testTag = "login_email_input"
            )

            Spacer(modifier = Modifier.height(14.dp))

            KidTextField(
                value = password,
                onValueChange = {
                    password = it
                    viewModel.clearAuthErrors()
                },
                label = "Password",
                error = authState.loginPasswordError,
                isPassword = true,
                passwordVisible = passwordVisible,
                onTogglePassword = { passwordVisible = !passwordVisible },
                imeAction = ImeAction.Done,
                onImeAction = {
                    if (!authState.isLoading) {
                        viewModel.login(email, password, onLoginSuccess)
                    }
                },
                testTag = "login_password_input"
            )

            if (authState.loginGeneralError != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = ErrorBgSoft,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = authState.loginGeneralError ?: "",
                        color = ErrorTextDark,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            KidPrimaryButton(
                text = if (authState.isLoading) "Memeriksa..." else "Masuk",
                enabled = !authState.isLoading,
                onClick = { viewModel.login(email, password, onLoginSuccess) },
                testTag = "login_button"
            )

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = {
                    viewModel.clearAuthErrors()
                    onNavigateToRegister()
                },
                modifier = Modifier.testTag("go_to_register_button")
            ) {
                Text(
                    text = "Belum punya akun? Daftar",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = BlueDark,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun RegisterScreen(
    viewModel: ArabicSpeakViewModel,
    onBack: () -> Unit,
    onRegisterSuccess: () -> Unit
) {
    val authState by viewModel.authState.collectAsStateWithLifecycle()

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var namaAnak by remember { mutableStateOf("") }
    var kelas by remember { mutableIntStateOf(3) }
    var selectedAvatar by remember { mutableStateOf("avatar_1") }
    var pinOrangTua by remember { mutableStateOf("") }
    var showPass by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgSkyLight)
            .navigationBarsPadding()
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        KidTopBar(title = "Buat Akun", onBack = {
            viewModel.clearAuthErrors()
            onBack()
        })

        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            KidTextField(
                value = username,
                onValueChange = { username = it; viewModel.clearAuthErrors() },
                label = "Nama pengguna",
                error = authState.registerUsernameError,
                testTag = "register_username_input"
            )
            Spacer(modifier = Modifier.height(12.dp))

            KidTextField(
                value = email,
                onValueChange = { email = it; viewModel.clearAuthErrors() },
                label = "Email orang tua",
                error = authState.registerEmailError,
                keyboardType = KeyboardType.Email,
                testTag = "register_email_input"
            )
            Spacer(modifier = Modifier.height(12.dp))

            KidTextField(
                value = password,
                onValueChange = { password = it; viewModel.clearAuthErrors() },
                label = "Password",
                error = authState.registerPasswordError,
                isPassword = true,
                passwordVisible = showPass,
                onTogglePassword = { showPass = !showPass },
                testTag = "register_password_input"
            )
            Spacer(modifier = Modifier.height(12.dp))

            KidTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it; viewModel.clearAuthErrors() },
                label = "Konfirmasi Password",
                error = authState.registerConfirmError,
                isPassword = true,
                passwordVisible = showPass,
                onTogglePassword = { showPass = !showPass },
                testTag = "register_confirm_input"
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Profil Anak",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(10.dp))

            KidTextField(
                value = namaAnak,
                onValueChange = { namaAnak = it; viewModel.clearAuthErrors() },
                label = "Nama anak",
                error = authState.registerNamaAnakError,
                testTag = "register_nama_anak_input"
            )

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Pilih Kelas (SD)",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..6).forEach { grade ->
                    FilterChip(
                        selected = kelas == grade,
                        onClick = { kelas = grade },
                        label = {
                            Text(
                                text = "$grade",
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PastelBlue,
                            selectedLabelColor = TextDark
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Pilih Avatar Anak",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Constants.AVATARS.forEach { avatar ->
                    val selected = selectedAvatar == avatar
                    Surface(
                        shape = CircleShape,
                        border = if (selected) BorderStroke(3.dp, BlueDark) else BorderStroke(1.dp, BorderSoft),
                        color = if (selected) PastelMintLight else SurfaceWhite,
                        modifier = Modifier
                            .size(68.dp)
                            .clip(CircleShape)
                            .clickable { selectedAvatar = avatar }
                            .testTag("select_$avatar")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            KidAvatarView(avatarId = avatar, size = 58.dp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            KidTextField(
                value = pinOrangTua,
                onValueChange = {
                    if (it.length <= 4 && it.all { ch -> ch.isDigit() }) {
                        pinOrangTua = it
                        viewModel.clearAuthErrors()
                    }
                },
                label = "PIN Orang Tua (4 angka)",
                error = authState.registerPinError,
                keyboardType = KeyboardType.NumberPassword,
                isPassword = true,
                passwordVisible = false,
                testTag = "register_pin_input"
            )

            if (authState.registerGeneralError != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = ErrorBgSoft,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = authState.registerGeneralError ?: "",
                        color = ErrorTextDark,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            KidPrimaryButton(
                text = if (authState.isLoading) "Menyimpan..." else "Daftar",
                enabled = !authState.isLoading,
                onClick = {
                    viewModel.register(
                        username = username,
                        email = email,
                        password = password,
                        confirmPassword = confirmPassword,
                        namaAnak = namaAnak,
                        kelas = kelas,
                        avatar = selectedAvatar,
                        pinOrangTua = pinOrangTua,
                        onSuccess = onRegisterSuccess
                    )
                },
                testTag = "register_submit_button"
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun KidTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String? = null,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: (() -> Unit)? = null,
    testTag: String? = null
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label, style = MaterialTheme.typography.bodyLarge) },
            singleLine = true,
            isError = error != null,
            shape = RoundedCornerShape(18.dp),
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(
                onDone = { onImeAction?.invoke() },
                onGo = { onImeAction?.invoke() }
            ),
            trailingIcon = if (isPassword && onTogglePassword != null) {
                {
                    IconButton(onClick = onTogglePassword) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                            contentDescription = if (passwordVisible) "Sembunyikan sandi" else "Tampilkan sandi"
                        )
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SurfaceWhite,
                unfocusedContainerColor = SurfaceWhite,
                errorContainerColor = SurfaceWhite,
                focusedBorderColor = BlueDark,
                unfocusedBorderColor = BorderSoft,
                focusedTextColor = TextDark,
                unfocusedTextColor = TextDark
            ),
            modifier = Modifier
                .fillMaxWidth()
                .let { if (testTag != null) it.testTag(testTag) else it }
        )
        if (error != null) {
            Text(
                text = error,
                color = ErrorTextDark,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(start = 10.dp, top = 4.dp)
            )
        }
    }
}
