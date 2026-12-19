package com.example.utils

import java.security.MessageDigest
import java.security.SecureRandom

object PasswordUtil {
    private const val SALT_BYTES = 16

    fun hash(raw: String): String {
        val salt = ByteArray(SALT_BYTES)
        SecureRandom().nextBytes(salt)
        val saltHex = salt.toHexString()
        val digestHex = sha256Hex("$saltHex:$raw")
        return "$saltHex:$digestHex"
    }

    fun verify(raw: String, stored: String): Boolean {
        val parts = stored.split(":")
        if (parts.size != 2) return false
        val saltHex = parts[0]
        val expectedHex = parts[1]
        val actualHex = sha256Hex("$saltHex:$raw")
        return constantTimeEquals(expectedHex, actualHex)
    }

    private fun sha256Hex(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return bytes.toHexString()
    }

    private fun ByteArray.toHexString(): String = joinToString("") { "%02x".format(it) }

    private fun constantTimeEquals(a: String, b: String): Boolean {
        if (a.length != b.length) return false
        var diff = 0
        for (i in a.indices) {
            diff = diff or (a[i].code xor b[i].code)
        }
        return diff == 0
    }
}
