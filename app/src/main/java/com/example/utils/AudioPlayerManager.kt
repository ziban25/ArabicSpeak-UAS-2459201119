package com.example.utils

import android.content.Context
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import java.util.Locale

class AudioPlayerManager(context: Context) {
    private val appContext = context.applicationContext
    private var mediaPlayer: MediaPlayer? = null
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var arabicAvailable = false

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale("ar", "SA"))
                arabicAvailable = res != TextToSpeech.LANG_MISSING_DATA &&
                    res != TextToSpeech.LANG_NOT_SUPPORTED
                ttsReady = true
            } else {
                ttsReady = false
                arabicAvailable = false
            }
        }
    }

    /**
     * Memutar audio dari res/raw apabila berkas tersedia, atau menggunakan TextToSpeech bahasa Arab
     * sebagai cadangan. Mengembalikan null jika berhasil diputar, atau pesan error jika tidak tersedia.
     */
    fun play(
        rawName: String,
        spokenArabicText: String,
        soundEnabled: Boolean = true,
        slowSpeech: Boolean = false
    ): String? {
        if (!soundEnabled) {
            return "Suara sedang dimatikan di Pengaturan Suara."
        }
        stopCurrent()

        if (rawName.isNotBlank()) {
            val resId = appContext.resources.getIdentifier(rawName, "raw", appContext.packageName)
            if (resId != 0) {
                return try {
                    mediaPlayer = MediaPlayer.create(appContext, resId)?.apply {
                        setOnCompletionListener {
                            it.release()
                            if (mediaPlayer === it) mediaPlayer = null
                        }
                        start()
                    }
                    null
                } catch (_: Exception) {
                    speakWithTts(spokenArabicText, slowSpeech)
                }
            }
        }
        return speakWithTts(spokenArabicText, slowSpeech)
    }

    private fun speakWithTts(text: String, slowSpeech: Boolean): String? {
        val engine = tts
        if (!ttsReady || engine == null) {
            return "Suara sedang disiapkan, coba tekan sekali lagi."
        }
        if (!arabicAvailable) {
            return "Audio bahasa Arab belum tersedia di perangkat ini."
        }
        engine.setSpeechRate(if (slowSpeech) 0.65f else 0.88f)
        val result = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "arabic_speak_${System.currentTimeMillis()}")
        return if (result == TextToSpeech.ERROR) {
            "Audio bahasa Arab belum tersedia di perangkat ini."
        } else {
            null
        }
    }

    fun stopCurrent() {
        try {
            mediaPlayer?.let {
                if (it.isPlaying) it.stop()
                it.release()
            }
        } catch (_: Exception) {
        } finally {
            mediaPlayer = null
        }
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
    }

    fun release() {
        stopCurrent()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        } finally {
            tts = null
            ttsReady = false
        }
    }
}
