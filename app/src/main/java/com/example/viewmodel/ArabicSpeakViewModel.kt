package com.example.viewmodel

import android.app.Application
import android.speech.SpeechRecognizer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.entity.HasilKuisEntity
import com.example.data.entity.HurufHijaiyahEntity
import com.example.data.entity.KosakataEntity
import com.example.data.entity.MateriEntity
import com.example.data.entity.ProgresBelajarEntity
import com.example.data.entity.RiwayatLatihanEntity
import com.example.data.entity.UserEntity
import com.example.data.repository.AppRepository
import com.example.data.repository.AuthResult
import com.example.utils.AnswerMatcher
import com.example.utils.AudioPlayerManager
import com.example.utils.Constants
import com.example.utils.SessionManager
import com.example.utils.SpeechRecognizerManager
import com.example.utils.Validator
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

enum class LatihanStage {
    SIAP,
    MENDENGAR,
    HASIL
}

enum class QuizType(val label: String, val description: String) {
    PILIHAN_GANDA("Pilihan Ganda", "Pilih arti kata Arab yang tepat"),
    TEBAK_GAMBAR("Tebak Gambar", "Cocokkan gambar dengan kata Arab"),
    COCOKKAN_SUARA("Cocokkan Suara", "Dengar suara lalu pilih kata yang benar"),
    TEBAK_ARTI("Tebak Arti", "Pilih tulisan Arab sesuai artinya")
}

data class QuizQuestion(
    val id: Int,
    val materiId: Int,
    val arabText: String,
    val transliterasi: String,
    val artiIndonesia: String,
    val gambarUrl: String,
    val audioUrl: String,
    val promptText: String,
    val options: List<QuizOption>,
    val correctOptionId: Int
)

data class QuizOption(
    val id: Int,
    val label: String,
    val subLabel: String = "",
    val isArabic: Boolean = false
)

data class LatihanUiState(
    val stage: LatihanStage = LatihanStage.SIAP,
    val itemType: String = Constants.JENIS_KOSAKATA,
    val materiId: Int = 0,
    val itemId: Int = 0,
    val arabText: String = "",
    val transliterasi: String = "",
    val artiIndonesia: String = "",
    val audioUrl: String = "",
    val heardText: String = "",
    val similarityScore: Double = 0.0,
    val isMatch: Boolean = false,
    val feedbackTitle: String = "",
    val feedbackMessage: String = "",
    val suggestionMessage: String = "",
    val starsEarned: Int = 0,
    val attempts: Int = 0,
    val consecutiveFailures: Int = 0,
    val statusError: String? = null,
    val isPermissionPermanentlyDenied: Boolean = false
)

data class QuizUiState(
    val isActive: Boolean = false,
    val quizType: QuizType = QuizType.PILIHAN_GANDA,
    val materiId: Int = 0,
    val materiTitle: String = "",
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionId: Int? = null,
    val isAnswerChecked: Boolean = false,
    val correctCount: Int = 0,
    val lastSavedResult: HasilKuisEntity? = null
)

data class AuthUiState(
    val isLoading: Boolean = false,
    val loginEmailError: String? = null,
    val loginPasswordError: String? = null,
    val loginGeneralError: String? = null,
    val registerUsernameError: String? = null,
    val registerEmailError: String? = null,
    val registerPasswordError: String? = null,
    val registerConfirmError: String? = null,
    val registerNamaAnakError: String? = null,
    val registerKelasError: String? = null,
    val registerPinError: String? = null,
    val registerGeneralError: String? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
class ArabicSpeakViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val repository = AppRepository(db)
    private val sessionManager = SessionManager(application)
    private val audioPlayer = AudioPlayerManager(application)

    private val _isSeeded = MutableStateFlow(false)
    val isSeeded: StateFlow<Boolean> = _isSeeded.asStateFlow()

    private val _currentUserId = MutableStateFlow(
        if (sessionManager.isLoggedIn()) sessionManager.getUserId() else -1
    )
    val currentUserId: StateFlow<Int> = _currentUserId.asStateFlow()

    val currentUser: StateFlow<UserEntity?> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeUser(id) else flowOf(null)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val allMateri: StateFlow<List<MateriEntity>> = repository.observeAllMateri()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allHuruf: StateFlow<List<HurufHijaiyahEntity>> = repository.observeAllHuruf()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _allKosakata = MutableStateFlow<List<KosakataEntity>>(emptyList())
    val allKosakata: StateFlow<List<KosakataEntity>> = _allKosakata.asStateFlow()

    val progresList: StateFlow<List<ProgresBelajarEntity>> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeProgresByUser(id) else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val countMateriSelesai: StateFlow<Int> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeCountMateriSelesai(id) else flowOf(0)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val riwayatLatihan: StateFlow<List<RiwayatLatihanEntity>> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeRiwayatByUser(id) else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val countLatihan: StateFlow<Int> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeRiwayatCount(id) else flowOf(0)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val hasilKuisList: StateFlow<List<HasilKuisEntity>> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeHasilKuisByUser(id) else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val avgSkorKuis: StateFlow<Int> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeAvgSkorKuis(id) else flowOf(0)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val totalBintang: StateFlow<Int> = _currentUserId
        .flatMapLatest { id ->
            if (id > 0) repository.observeTotalBintangKuis(id) else flowOf(0)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    private val _learnedHurufIds = MutableStateFlow<Set<Int>>(emptySet())
    val learnedHurufIds: StateFlow<Set<Int>> = _learnedHurufIds.asStateFlow()

    private val _learnedKosakataIds = MutableStateFlow<Set<Int>>(emptySet())
    val learnedKosakataIds: StateFlow<Set<Int>> = _learnedKosakataIds.asStateFlow()

    private val _authState = MutableStateFlow(AuthUiState())
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    private val _soundEnabled = MutableStateFlow(sessionManager.isSoundEnabled())
    val soundEnabled: StateFlow<Boolean> = _soundEnabled.asStateFlow()

    private val _slowSpeech = MutableStateFlow(sessionManager.isSlowSpeech())
    val slowSpeech: StateFlow<Boolean> = _slowSpeech.asStateFlow()

    private val _audioStatusMessage = MutableStateFlow<String?>(null)
    val audioStatusMessage: StateFlow<String?> = _audioStatusMessage.asStateFlow()

    private val _latihanState = MutableStateFlow(LatihanUiState())
    val latihanState: StateFlow<LatihanUiState> = _latihanState.asStateFlow()

    private val _quizState = MutableStateFlow(QuizUiState())
    val quizState: StateFlow<QuizUiState> = _quizState.asStateFlow()

    private val _usedSecondsToday = MutableStateFlow(0)
    val usedSecondsToday: StateFlow<Int> = _usedSecondsToday.asStateFlow()

    private val _extraUnlockedSeconds = MutableStateFlow(0)
    val extraUnlockedSeconds: StateFlow<Int> = _extraUnlockedSeconds.asStateFlow()

    val isBreakLocked: StateFlow<Boolean> = combine(
        currentUser,
        _usedSecondsToday,
        _extraUnlockedSeconds
    ) { user, usedSeconds, extraSeconds ->
        if (user == null) false
        else {
            val allowedSeconds = user.batasMenitHarian * 60 + extraSeconds
            usedSeconds >= allowedSeconds
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    private val speechManager = SpeechRecognizerManager(
        application,
        object : SpeechRecognizerManager.Listener {
            override fun onResults(candidates: List<String>) {
                evaluateSpeech(candidates)
            }

            override fun onError(message: String, code: Int) {
                _latihanState.update {
                    it.copy(
                        stage = LatihanStage.SIAP,
                        statusError = message
                    )
                }
            }
        }
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            _allKosakata.value = repository.getAllKosakata()
            refreshLearnedSets(_currentUserId.value)
            if (_currentUserId.value > 0) {
                val existingUser = repository.getUserById(_currentUserId.value)
                if (existingUser == null) {
                    sessionManager.clearSession()
                    _currentUserId.value = -1
                } else {
                    _usedSecondsToday.value = sessionManager.getUsedSecondsToday(existingUser.id)
                    _extraUnlockedSeconds.value = sessionManager.getExtraUnlockedSecondsToday(existingUser.id)
                }
            }
            _isSeeded.value = true
        }

        // Daily screen-time tracker (ticks every 5 seconds while logged in and not locked)
        viewModelScope.launch {
            while (isActive) {
                delay(5000)
                val uid = _currentUserId.value
                if (uid > 0 && !isBreakLocked.value) {
                    val updated = sessionManager.addUsageSeconds(uid, 5)
                    _usedSecondsToday.value = updated
                }
            }
        }
    }

    private fun refreshLearnedSets(userId: Int) {
        if (userId > 0) {
            _learnedHurufIds.value = sessionManager.getLearnedHurufIds(userId)
            _learnedKosakataIds.value = sessionManager.getLearnedKosakataIds(userId)
        } else {
            _learnedHurufIds.value = emptySet()
            _learnedKosakataIds.value = emptySet()
        }
    }

    fun clearAuthErrors() {
        _authState.value = AuthUiState()
    }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        var emailErr: String? = null
        var passErr: String? = null

        if (!Validator.isNotBlank(email)) {
            emailErr = "Kolom ini wajib diisi"
        } else if (!Validator.isValidEmail(email)) {
            emailErr = "Format email tidak valid"
        }

        if (!Validator.isNotBlank(password)) {
            passErr = "Kolom ini wajib diisi"
        }

        if (emailErr != null || passErr != null) {
            _authState.value = AuthUiState(
                loginEmailError = emailErr,
                loginPasswordError = passErr
            )
            return
        }

        viewModelScope.launch {
            _authState.value = AuthUiState(isLoading = true)
            when (val res = repository.login(email, password)) {
                is AuthResult.Success -> {
                    sessionManager.saveSession(res.user.id)
                    _currentUserId.value = res.user.id
                    refreshLearnedSets(res.user.id)
                    _usedSecondsToday.value = sessionManager.getUsedSecondsToday(res.user.id)
                    _extraUnlockedSeconds.value = sessionManager.getExtraUnlockedSecondsToday(res.user.id)
                    _authState.value = AuthUiState()
                    onSuccess()
                }
                is AuthResult.Error -> {
                    _authState.value = AuthUiState(loginGeneralError = res.message)
                }
            }
        }
    }

    fun register(
        username: String,
        email: String,
        password: String,
        confirmPassword: String,
        namaAnak: String,
        kelas: Int,
        avatar: String,
        pinOrangTua: String,
        onSuccess: () -> Unit
    ) {
        var uErr: String? = null
        var eErr: String? = null
        var pErr: String? = null
        var cErr: String? = null
        var nErr: String? = null
        var kErr: String? = null
        var pinErr: String? = null

        if (!Validator.isNotBlank(username)) uErr = "Kolom ini wajib diisi"
        if (!Validator.isNotBlank(email)) eErr = "Kolom ini wajib diisi"
        else if (!Validator.isValidEmail(email)) eErr = "Format email tidak valid"

        if (!Validator.isNotBlank(password)) pErr = "Kolom ini wajib diisi"
        else if (password.length < 6) pErr = "Password minimal 6 karakter"

        if (!Validator.isNotBlank(confirmPassword)) cErr = "Kolom ini wajib diisi"
        else if (password != confirmPassword) cErr = "Password tidak sama"

        if (!Validator.isNotBlank(namaAnak)) nErr = "Kolom ini wajib diisi"
        if (!Validator.isValidKelas(kelas)) kErr = "Pilih kelas antara 1 sampai 6"
        if (!Validator.isValidPin(pinOrangTua)) pinErr = "PIN harus 4 angka"

        if (listOf(uErr, eErr, pErr, cErr, nErr, kErr, pinErr).any { it != null }) {
            _authState.value = AuthUiState(
                registerUsernameError = uErr,
                registerEmailError = eErr,
                registerPasswordError = pErr,
                registerConfirmError = cErr,
                registerNamaAnakError = nErr,
                registerKelasError = kErr,
                registerPinError = pinErr
            )
            return
        }

        viewModelScope.launch {
            _authState.value = AuthUiState(isLoading = true)
            when (
                val res = repository.register(
                    username = username,
                    email = email,
                    password = password,
                    namaAnak = namaAnak,
                    kelas = kelas,
                    avatar = avatar,
                    pinOrangTua = pinOrangTua
                )
            ) {
                is AuthResult.Success -> {
                    sessionManager.saveSession(res.user.id)
                    _currentUserId.value = res.user.id
                    refreshLearnedSets(res.user.id)
                    _usedSecondsToday.value = sessionManager.getUsedSecondsToday(res.user.id)
                    _extraUnlockedSeconds.value = sessionManager.getExtraUnlockedSecondsToday(res.user.id)
                    _authState.value = AuthUiState()
                    onSuccess()
                }
                is AuthResult.Error -> {
                    _authState.value = AuthUiState(registerGeneralError = res.message)
                }
            }
        }
    }

    fun logout(onComplete: () -> Unit) {
        audioPlayer.stopCurrent()
        speechManager.cancel()
        sessionManager.clearSession()
        _currentUserId.value = -1
        refreshLearnedSets(-1)
        onComplete()
    }

    fun playAudio(rawName: String, arabicText: String) {
        val msg = audioPlayer.play(
            rawName = rawName,
            spokenArabicText = arabicText,
            soundEnabled = _soundEnabled.value,
            slowSpeech = _slowSpeech.value
        )
        _audioStatusMessage.value = msg
    }

    fun clearAudioStatus() {
        _audioStatusMessage.value = null
    }

    fun toggleSoundEnabled(enabled: Boolean) {
        sessionManager.setSoundEnabled(enabled)
        _soundEnabled.value = enabled
        if (!enabled) audioPlayer.stopCurrent()
    }

    fun toggleSlowSpeech(slow: Boolean) {
        sessionManager.setSlowSpeech(slow)
        _slowSpeech.value = slow
    }

    fun markHurufLearned(huruf: HurufHijaiyahEntity) {
        val uid = _currentUserId.value
        if (uid <= 0) return
        val updatedSet = sessionManager.markHurufLearned(uid, huruf.id)
        _learnedHurufIds.value = updatedSet.mapNotNull { it.toIntOrNull() }.toSet()
        viewModelScope.launch {
            val totalHuruf = allHuruf.value.size.coerceAtLeast(28)
            repository.updateMateriProgress(
                userId = uid,
                materiId = huruf.materiId,
                completedCount = _learnedHurufIds.value.size,
                totalItemsInMateri = totalHuruf
            )
        }
    }

    fun markKosakataLearned(kosakata: KosakataEntity) {
        val uid = _currentUserId.value
        if (uid <= 0) return
        val updatedSet = sessionManager.markKosakataLearned(uid, kosakata.id)
        val allLearned = updatedSet.mapNotNull { it.toIntOrNull() }.toSet()
        _learnedKosakataIds.value = allLearned
        viewModelScope.launch {
            val wordsInMateri = repository.getKosakataByMateri(kosakata.materiId)
            val learnedInMateri = wordsInMateri.count { allLearned.contains(it.id) }
            repository.updateMateriProgress(
                userId = uid,
                materiId = kosakata.materiId,
                completedCount = learnedInMateri,
                totalItemsInMateri = wordsInMateri.size
            )
        }
    }

    // --- Latihan Pengucapan ---
    fun setupLatihanKosakata(kosakata: KosakataEntity) {
        speechManager.cancel()
        _latihanState.value = LatihanUiState(
            stage = LatihanStage.SIAP,
            itemType = Constants.JENIS_KOSAKATA,
            materiId = kosakata.materiId,
            itemId = kosakata.id,
            arabText = kosakata.kataArab,
            transliterasi = kosakata.transliterasi,
            artiIndonesia = kosakata.artiIndonesia,
            audioUrl = kosakata.audioUrl
        )
    }

    fun setupLatihanHuruf(huruf: HurufHijaiyahEntity) {
        speechManager.cancel()
        _latihanState.value = LatihanUiState(
            stage = LatihanStage.SIAP,
            itemType = Constants.JENIS_HURUF,
            materiId = huruf.materiId,
            itemId = huruf.id,
            arabText = huruf.hurufArab,
            transliterasi = huruf.transliterasi,
            artiIndonesia = "Huruf ${huruf.transliterasi}",
            audioUrl = huruf.audioUrl
        )
    }

    fun startListening() {
        audioPlayer.stopCurrent()
        if (!speechManager.isAvailable()) {
            _latihanState.update {
                it.copy(
                    stage = LatihanStage.SIAP,
                    statusError = "Bahasa Arab untuk pengenalan suara belum tersedia di HP ini."
                )
            }
            return
        }
        _latihanState.update {
            it.copy(
                stage = LatihanStage.MENDENGAR,
                statusError = null,
                isPermissionPermanentlyDenied = false
            )
        }
        speechManager.start()
    }

    fun stopListening() {
        speechManager.stop()
    }

    fun cancelListeningToReady() {
        speechManager.cancel()
        _latihanState.update {
            if (it.stage == LatihanStage.MENDENGAR) {
                it.copy(stage = LatihanStage.SIAP)
            } else it
        }
    }

    fun onMicPermissionDenied(permanentlyDenied: Boolean) {
        _latihanState.update {
            it.copy(
                stage = LatihanStage.SIAP,
                statusError = "Izin mikrofon diperlukan untuk latihan pengucapan.",
                isPermissionPermanentlyDenied = permanentlyDenied
            )
        }
    }

    fun retryLatihanWord() {
        _latihanState.update {
            it.copy(
                stage = LatihanStage.SIAP,
                statusError = null
            )
        }
    }

    private fun evaluateSpeech(candidates: List<String>) {
        val current = _latihanState.value
        val best = AnswerMatcher.bestMatch(candidates, current.arabText)
        val cocok = best.score >= Constants.MATCH_THRESHOLD
        val newAttempts = current.attempts + 1

        val newFailures: Int
        val feedbackTitle: String
        val feedbackMessage: String
        val suggestionMessage: String
        val stars: Int

        if (cocok) {
            newFailures = 0
            feedbackTitle = if (best.score >= Constants.HIGH_MATCH_THRESHOLD) "Hebat!" else "Bagus!"
            feedbackMessage = if (best.score >= Constants.HIGH_MATCH_THRESHOLD) {
                "Hebat! Kata yang kamu ucapkan terdengar sesuai."
            } else {
                "Bagus! Kata terdengar hampir sama. Coba sekali lagi supaya lebih jelas."
            }
            suggestionMessage = "Pertahankan ya! Kamu semakin lancar."
            stars = when (newAttempts) {
                1 -> 3
                2 -> 2
                else -> 1
            }
        } else {
            newFailures = current.consecutiveFailures + 1
            feedbackTitle = "Hampir!"
            feedbackMessage = "Hampir! Dengarkan lagi, lalu coba sekali lagi."
            suggestionMessage = if (newFailures >= 3) {
                "Sudah beberapa kali mencoba. Yuk belajar bersama guru atau orang tua."
            } else {
                "Saran: dengarkan contoh pelan-pelan."
            }
            stars = 0
        }

        _latihanState.update {
            it.copy(
                stage = LatihanStage.HASIL,
                heardText = best.text.ifBlank { "-" },
                similarityScore = best.score,
                isMatch = cocok,
                feedbackTitle = feedbackTitle,
                feedbackMessage = feedbackMessage,
                suggestionMessage = suggestionMessage,
                starsEarned = stars,
                attempts = newAttempts,
                consecutiveFailures = newFailures,
                statusError = null
            )
        }

        val uid = _currentUserId.value
        if (uid > 0 && current.itemId > 0) {
            viewModelScope.launch {
                repository.recordPracticeAttempt(
                    userId = uid,
                    materiId = current.materiId,
                    itemType = current.itemType,
                    itemId = current.itemId,
                    itemLabel = "${current.arabText} (${current.transliterasi})",
                    teksTerdengar = best.text,
                    sesuai = cocok,
                    percobaanKe = newAttempts
                )
            }
        }
    }

    // --- Kuis Interaktif ---
    fun startQuiz(quizType: QuizType, materiIdFilter: Int? = null) {
        viewModelScope.launch {
            val allWords = repository.getAllKosakata()
            val materiMap = repository.getAllMateri().associateBy { it.id }

            val pool = if (materiIdFilter != null && materiIdFilter > 0) {
                allWords.filter { it.materiId == materiIdFilter }
            } else {
                allWords
            }
            if (pool.isEmpty()) return@launch

            val selectedItems = pool.shuffled().take(10)
            val effectiveMateriId = materiIdFilter?.takeIf { it > 0 } ?: selectedItems.first().materiId
            val materiTitle = if (materiIdFilter != null && materiIdFilter > 0) {
                materiMap[materiIdFilter]?.judul ?: "Kuis Kosakata"
            } else {
                "Semua Kosakata"
            }

            val questions = selectedItems.mapIndexed { idx, target ->
                val distractors = allWords.filter { it.id != target.id }.shuffled().take(3)
                val allOptionsRaw = (listOf(target) + distractors).shuffled()

                val promptText = when (quizType) {
                    QuizType.PILIHAN_GANDA -> "Apa arti kata ini?"
                    QuizType.TEBAK_GAMBAR -> "Manakah kata Arab untuk gambar ini?"
                    QuizType.COCOKKAN_SUARA -> "Dengarkan suara lalu pilih kata yang sesuai!"
                    QuizType.TEBAK_ARTI -> "Manakah tulisan Arab untuk \"${target.artiIndonesia}\"?"
                }

                val options = allOptionsRaw.map { item ->
                    when (quizType) {
                        QuizType.PILIHAN_GANDA -> QuizOption(
                            id = item.id,
                            label = item.artiIndonesia,
                            isArabic = false
                        )
                        QuizType.TEBAK_GAMBAR,
                        QuizType.COCOKKAN_SUARA,
                        QuizType.TEBAK_ARTI -> QuizOption(
                            id = item.id,
                            label = item.kataArab,
                            subLabel = item.transliterasi,
                            isArabic = true
                        )
                    }
                }

                QuizQuestion(
                    id = idx + 1,
                    materiId = target.materiId,
                    arabText = target.kataArab,
                    transliterasi = target.transliterasi,
                    artiIndonesia = target.artiIndonesia,
                    gambarUrl = target.gambarUrl,
                    audioUrl = target.audioUrl,
                    promptText = promptText,
                    options = options,
                    correctOptionId = target.id
                )
            }

            _quizState.value = QuizUiState(
                isActive = true,
                quizType = quizType,
                materiId = effectiveMateriId,
                materiTitle = materiTitle,
                questions = questions,
                currentIndex = 0,
                selectedOptionId = null,
                isAnswerChecked = false,
                correctCount = 0,
                lastSavedResult = null
            )
        }
    }

    fun selectQuizOption(optionId: Int) {
        val state = _quizState.value
        if (!state.isActive || state.isAnswerChecked) return
        val currentQ = state.questions.getOrNull(state.currentIndex) ?: return
        val isCorrect = optionId == currentQ.correctOptionId
        _quizState.update {
            it.copy(
                selectedOptionId = optionId,
                isAnswerChecked = true,
                correctCount = if (isCorrect) it.correctCount + 1 else it.correctCount
            )
        }
    }

    fun nextQuizQuestion(onFinished: () -> Unit) {
        val state = _quizState.value
        if (!state.isActive) return
        if (state.currentIndex + 1 < state.questions.size) {
            _quizState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedOptionId = null,
                    isAnswerChecked = false
                )
            }
        } else {
            val uid = _currentUserId.value
            viewModelScope.launch {
                val saved = if (uid > 0) {
                    repository.saveQuizResult(
                        userId = uid,
                        materiId = state.materiId,
                        judulMateri = state.materiTitle,
                        jenisKuis = state.quizType.label,
                        jumlahBenar = state.correctCount,
                        jumlahSoal = state.questions.size
                    )
                } else null
                _quizState.update {
                    it.copy(
                        isActive = false,
                        lastSavedResult = saved
                    )
                }
                onFinished()
            }
        }
    }

    // --- Profil & Panel Orang Tua ---
    fun updateProfile(namaAnak: String, kelas: Int, avatar: String, onDone: () -> Unit) {
        val uid = _currentUserId.value
        if (uid <= 0 || namaAnak.isBlank() || !Validator.isValidKelas(kelas)) return
        viewModelScope.launch {
            repository.updateChildProfile(uid, namaAnak, kelas, avatar)
            onDone()
        }
    }

    suspend fun verifyParentPin(pin: String): Boolean {
        val uid = _currentUserId.value
        if (uid <= 0) return false
        return repository.verifyParentPin(uid, pin)
    }

    fun updateDailyLimit(minutes: Int, onDone: () -> Unit) {
        val uid = _currentUserId.value
        if (uid <= 0) return
        viewModelScope.launch {
            repository.updateDailyLimit(uid, minutes)
            onDone()
        }
    }

    fun unlockBreakWithExtraMinutes(extraMinutes: Int = 15) {
        val uid = _currentUserId.value
        if (uid <= 0) return
        sessionManager.grantExtraMinutesToday(uid, extraMinutes)
        _extraUnlockedSeconds.value = sessionManager.getExtraUnlockedSecondsToday(uid)
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayer.release()
        speechManager.release()
    }
}
