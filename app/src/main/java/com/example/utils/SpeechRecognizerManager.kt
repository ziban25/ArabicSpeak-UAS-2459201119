package com.example.utils

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer

class SpeechRecognizerManager(
    context: Context,
    private val listener: Listener
) {
    interface Listener {
        fun onResults(candidates: List<String>)
        fun onError(message: String, code: Int)
    }

    private val appContext = context.applicationContext
    private var recognizer: SpeechRecognizer? = null
    private val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE, BAHASA)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, BAHASA)
        putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
    }

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(appContext)

    fun start() {
        if (!isAvailable()) {
            listener.onError(
                "Bahasa Arab untuk pengenalan suara belum tersedia di HP ini.",
                SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED
            )
            return
        }
        if (recognizer == null) {
            recognizer = SpeechRecognizer.createSpeechRecognizer(appContext).apply {
                setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {}
                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}
                    override fun onEndOfSpeech() {}

                    override fun onError(error: Int) {
                        val message = when (error) {
                            SpeechRecognizer.ERROR_NO_MATCH,
                            SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                                "Suaranya belum terdengar, coba lagi ya!"
                            SpeechRecognizer.ERROR_NETWORK,
                            SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                                "Pengenalan suara butuh internet. Periksa koneksi, lalu coba lagi."
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                                "Izin mikrofon diperlukan untuk latihan pengucapan."
                            SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED,
                            SpeechRecognizer.ERROR_LANGUAGE_UNAVAILABLE ->
                                "Bahasa Arab untuk pengenalan suara belum tersedia di HP ini."
                            SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
                                "Pengenal suara sedang sibuk, tunggu sebentar lalu coba lagi."
                            else ->
                                "Suaranya belum terdengar jelas, coba lagi ya!"
                        }
                        listener.onError(message, error)
                    }

                    override fun onResults(results: Bundle?) {
                        val matches = results
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.filter { it.isNotBlank() }
                            ?: emptyList()
                        if (matches.isEmpty()) {
                            listener.onError(
                                "Suaranya belum terdengar, coba lagi ya!",
                                SpeechRecognizer.ERROR_NO_MATCH
                            )
                        } else {
                            listener.onResults(matches)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {}
                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })
            }
        }
        try {
            recognizer?.startListening(intent)
        } catch (_: Exception) {
            listener.onError(
                "Bahasa Arab untuk pengenalan suara belum tersedia di HP ini.",
                SpeechRecognizer.ERROR_CLIENT
            )
        }
    }

    fun stop() {
        try {
            recognizer?.stopListening()
        } catch (_: Exception) {
        }
    }

    fun cancel() {
        try {
            recognizer?.cancel()
        } catch (_: Exception) {
        }
    }

    fun release() {
        try {
            recognizer?.cancel()
            recognizer?.destroy()
        } catch (_: Exception) {
        } finally {
            recognizer = null
        }
    }

    companion object {
        const val BAHASA = "ar-SA"
    }
}
