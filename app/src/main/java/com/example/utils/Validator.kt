package com.example.utils

object Validator {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val PIN_REGEX = Regex("^\\d{4}$")

    fun isNotBlank(value: String): Boolean = value.trim().isNotEmpty()

    fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email.trim())

    fun isValidKelas(kelas: Int): Boolean = kelas in 1..6

    fun isValidPin(pin: String): Boolean = PIN_REGEX.matches(pin.trim())
}
