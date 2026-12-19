package com.example.utils

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SessionManager(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)

    fun saveSession(userId: Int) {
        prefs.edit()
            .putInt(KEY_USER_ID, userId)
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .apply()
    }

    fun getUserId(): Int = prefs.getInt(KEY_USER_ID, -1)

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false) && getUserId() > 0

    fun clearSession() {
        prefs.edit()
            .remove(KEY_USER_ID)
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .apply()
    }

    // Learned item tracking keys
    fun markHurufLearned(userId: Int, hurufId: Int): Set<String> {
        val key = "learned_huruf_$userId"
        val current = prefs.getStringSet(key, emptySet())?.toMutableSet() ?: mutableSetOf()
        current.add(hurufId.toString())
        prefs.edit().putStringSet(key, current).apply()
        return current
    }

    fun getLearnedHurufIds(userId: Int): Set<Int> {
        val key = "learned_huruf_$userId"
        return prefs.getStringSet(key, emptySet())
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?: emptySet()
    }

    fun markKosakataLearned(userId: Int, kosakataId: Int): Set<String> {
        val key = "learned_kosakata_$userId"
        val current = prefs.getStringSet(key, emptySet())?.toMutableSet() ?: mutableSetOf()
        current.add(kosakataId.toString())
        prefs.edit().putStringSet(key, current).apply()
        return current
    }

    fun getLearnedKosakataIds(userId: Int): Set<Int> {
        val key = "learned_kosakata_$userId"
        return prefs.getStringSet(key, emptySet())
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?: emptySet()
    }

    // Sound preferences
    fun isSoundEnabled(): Boolean = prefs.getBoolean(KEY_SOUND_ENABLED, true)

    fun setSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply()
    }

    fun isSlowSpeech(): Boolean = prefs.getBoolean(KEY_SLOW_SPEECH, false)

    fun setSlowSpeech(slow: Boolean) {
        prefs.edit().putBoolean(KEY_SLOW_SPEECH, slow).apply()
    }

    // Daily usage tracking for Parent Duration Limit (BR-06)
    private fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun getUsedSecondsToday(userId: Int): Int {
        val savedDate = prefs.getString("usage_date_$userId", "")
        val today = todayKey()
        if (savedDate != today) {
            prefs.edit()
                .putString("usage_date_$userId", today)
                .putInt("usage_seconds_$userId", 0)
                .putInt("unlocked_extra_seconds_$userId", 0)
                .apply()
            return 0
        }
        return prefs.getInt("usage_seconds_$userId", 0)
    }

    fun addUsageSeconds(userId: Int, deltaSeconds: Int): Int {
        val current = getUsedSecondsToday(userId)
        val updated = current + deltaSeconds
        prefs.edit().putInt("usage_seconds_$userId", updated).apply()
        return updated
    }

    fun getExtraUnlockedSecondsToday(userId: Int): Int {
        getUsedSecondsToday(userId) // resets if new day
        return prefs.getInt("unlocked_extra_seconds_$userId", 0)
    }

    fun grantExtraMinutesToday(userId: Int, extraMinutes: Int) {
        val currentExtra = getExtraUnlockedSecondsToday(userId)
        prefs.edit()
            .putInt("unlocked_extra_seconds_$userId", currentExtra + extraMinutes * 60)
            .apply()
    }

    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_SOUND_ENABLED = "sound_enabled"
        private const val KEY_SLOW_SPEECH = "slow_speech"
    }
}
