package com.example.utils

import kotlin.math.max
import kotlin.math.min

/**
 * Membandingkan teks hasil pengenalan suara dengan kata target.
 * PENTING: ini hanya pencocokan KATA (teks), bukan penilaian makhraj atau tajwid.
 */
object AnswerMatcher {
    data class Hasil(
        val text: String,
        val score: Double // 0.0 sampai 1.0
    )

    private val HARAKAT_REGEX = Regex("[\u064B-\u065F\u0670\u0640\u06D6-\u06ED]")
    private val ALIF_REGEX = Regex("[\u0622\u0623\u0625\u0671]")
    private val NON_LETTER_DIGIT_REGEX = Regex("[^\\p{L}\\p{N}]")

    /**
     * Mengubah angka 1-5 (Latin maupun Arab-Indic) yang sering dikembalikan oleh mesin
     * SpeechRecognizer menjadi kata bilangan Arab agar dapat dicocokkan dengan target.
     */
    fun angkaKeKata(s: String): String {
        val trimmed = s.trim()
        return when (trimmed) {
            "1", "١" -> "واحد"
            "2", "٢" -> "اثنان"
            "3", "٣" -> "ثلاثة"
            "4", "٤" -> "أربعة"
            "5", "٥" -> "خمسة"
            else -> s
        }
    }

    /** Menghapus harakat dan tatwil, menyamakan bentuk huruf, menghapus spasi dan tanda baca. */
    fun normalize(s: String?): String {
        if (s == null) return ""
        var t = s.replace(HARAKAT_REGEX, "")
        t = t.replace(ALIF_REGEX, "\u0627") // alif
        t = t.replace('\u0629', '\u0647')   // ta marbutah -> ha
        t = t.replace('\u0649', '\u064A')   // alif maqshurah -> ya
        t = t.replace('\u0624', '\u0648')   // hamzah di atas wau
        t = t.replace('\u0626', '\u064A')   // hamzah di atas ya
        t = t.replace("\u0621", "")         // hamzah sendiri
        t = t.replace(NON_LETTER_DIGIT_REGEX, "")
        return t
    }

    /** Kemiripan 0.0 sampai 1.0 (1.0 = sama setelah dinormalisasi). */
    fun similarity(heard: String?, target: String?): Double {
        val a = normalize(angkaKeKata(heard ?: ""))
        val b = normalize(target)
        val maxLen = max(a.length, b.length)
        if (maxLen == 0) return 0.0
        return 1.0 - levenshtein(a, b).toDouble() / maxLen
    }

    fun isMatch(heard: String?, target: String?): Boolean {
        return similarity(heard, target) >= Constants.MATCH_THRESHOLD
    }

    /** Memilih kandidat yang paling mirip dengan target. */
    fun bestMatch(kandidat: List<String>?, target: String?): Hasil {
        var terbaik = ""
        var skor = 0.0
        if (!kandidat.isNullOrEmpty()) {
            for (c in kandidat) {
                val s = similarity(c, target)
                if (terbaik.isEmpty() || s > skor) {
                    terbaik = c
                    skor = s
                }
            }
        }
        return Hasil(terbaik, skor)
    }

    private fun levenshtein(a: String, b: String): Int {
        var prev = IntArray(b.length + 1) { it }
        var cur = IntArray(b.length + 1)
        for (i in 1..a.length) {
            cur[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                cur[j] = min(min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost)
            }
            val tmp = prev
            prev = cur
            cur = tmp
        }
        return prev[b.length]
    }
}
