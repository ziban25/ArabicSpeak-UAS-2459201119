package com.example.data.repository

import com.example.data.database.AppDatabase
import com.example.data.database.DatabaseSeeder
import com.example.data.entity.HasilKuisEntity
import com.example.data.entity.HurufHijaiyahEntity
import com.example.data.entity.KosakataEntity
import com.example.data.entity.MateriEntity
import com.example.data.entity.ProgresBelajarEntity
import com.example.data.entity.RiwayatLatihanEntity
import com.example.data.entity.UserEntity
import com.example.utils.Constants
import com.example.utils.PasswordUtil
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

sealed class AuthResult {
    data class Success(val user: UserEntity) : AuthResult()
    data class Error(val message: String) : AuthResult()
}

class AppRepository(private val db: AppDatabase) {

    suspend fun ensureSeeded() {
        DatabaseSeeder.seedIfEmpty(db)
    }

    suspend fun login(email: String, password: String): AuthResult {
        val cleanEmail = email.trim().lowercase(Locale.ROOT)
        val user = db.userDao().getByEmail(cleanEmail)
            ?: return AuthResult.Error("Email atau password salah")
        return if (PasswordUtil.verify(password, user.passwordHash)) {
            AuthResult.Success(user)
        } else {
            AuthResult.Error("Email atau password salah")
        }
    }

    suspend fun register(
        username: String,
        email: String,
        password: String,
        namaAnak: String,
        kelas: Int,
        avatar: String,
        pinOrangTua: String
    ): AuthResult {
        val cleanEmail = email.trim().lowercase(Locale.ROOT)
        val cleanUsername = username.trim()
        if (db.userDao().getByEmail(cleanEmail) != null) {
            return AuthResult.Error("Email sudah terdaftar")
        }
        if (db.userDao().getByUsername(cleanUsername) != null) {
            return AuthResult.Error("Nama pengguna sudah dipakai")
        }
        val user = UserEntity(
            username = cleanUsername,
            email = cleanEmail,
            passwordHash = PasswordUtil.hash(password),
            namaAnak = namaAnak.trim(),
            kelas = kelas,
            avatar = avatar,
            pinOrangTua = PasswordUtil.hash(pinOrangTua),
            batasMenitHarian = Constants.DEFAULT_DAILY_MINUTES
        )
        val newId = db.userDao().insert(user).toInt()
        return AuthResult.Success(user.copy(id = newId))
    }

    fun observeUser(userId: Int): Flow<UserEntity?> = db.userDao().observeById(userId)

    suspend fun getUserById(userId: Int): UserEntity? = db.userDao().getById(userId)

    suspend fun updateChildProfile(userId: Int, namaAnak: String, kelas: Int, avatar: String) {
        val current = db.userDao().getById(userId) ?: return
        db.userDao().update(
            current.copy(
                namaAnak = namaAnak.trim(),
                kelas = kelas,
                avatar = avatar
            )
        )
    }

    suspend fun updateDailyLimit(userId: Int, minutes: Int) {
        val current = db.userDao().getById(userId) ?: return
        db.userDao().update(current.copy(batasMenitHarian = minutes.coerceIn(5, 180)))
    }

    suspend fun verifyParentPin(userId: Int, pin: String): Boolean {
        val current = db.userDao().getById(userId) ?: return false
        return PasswordUtil.verify(pin, current.pinOrangTua)
    }

    fun observeAllMateri(): Flow<List<MateriEntity>> = db.materiDao().observeAll()

    fun observeMateriByJenis(jenis: String): Flow<List<MateriEntity>> = db.materiDao().observeByJenis(jenis)

    suspend fun getAllMateri(): List<MateriEntity> = db.materiDao().getAll()

    suspend fun getMateriById(id: Int): MateriEntity? = db.materiDao().getById(id)

    fun observeAllHuruf(): Flow<List<HurufHijaiyahEntity>> = db.hurufDao().observeAll()

    suspend fun getAllHuruf(): List<HurufHijaiyahEntity> = db.hurufDao().getAll()

    fun observeHurufById(id: Int): Flow<HurufHijaiyahEntity?> = db.hurufDao().observeById(id)

    fun observeKosakataByMateri(materiId: Int): Flow<List<KosakataEntity>> = db.kosakataDao().observeByMateri(materiId)

    suspend fun getKosakataByMateri(materiId: Int): List<KosakataEntity> = db.kosakataDao().getByMateri(materiId)

    suspend fun getAllKosakata(): List<KosakataEntity> = db.kosakataDao().getAll()

    fun observeKosakataById(id: Int): Flow<KosakataEntity?> = db.kosakataDao().observeById(id)

    suspend fun getRandomKosakataDistractors(excludeId: Int, limit: Int): List<KosakataEntity> =
        db.kosakataDao().getRandomExcept(excludeId, limit)

    fun observeRiwayatByUser(userId: Int): Flow<List<RiwayatLatihanEntity>> = db.riwayatDao().observeByUser(userId)

    fun observeRiwayatCount(userId: Int): Flow<Int> = db.riwayatDao().observeCountByUser(userId)

    fun observeHasilKuisByUser(userId: Int): Flow<List<HasilKuisEntity>> = db.hasilKuisDao().observeByUser(userId)

    fun observeAvgSkorKuis(userId: Int): Flow<Int> = db.hasilKuisDao().observeAvgSkor(userId)

    fun observeTotalBintangKuis(userId: Int): Flow<Int> = db.hasilKuisDao().observeTotalBintang(userId)

    fun observeProgresByUser(userId: Int): Flow<List<ProgresBelajarEntity>> = db.progresDao().observeByUser(userId)

    fun observeCountMateriSelesai(userId: Int): Flow<Int> = db.progresDao().observeCountSelesai(userId)

    suspend fun updateMateriProgress(
        userId: Int,
        materiId: Int,
        completedCount: Int,
        totalItemsInMateri: Int
    ) {
        val now = nowIso()
        val existing = db.progresDao().getByUserMateri(userId, materiId)
        val newStatus = when {
            totalItemsInMateri > 0 && completedCount >= totalItemsInMateri -> Constants.STATUS_SELESAI
            completedCount > 0 -> Constants.STATUS_PROSES
            else -> Constants.STATUS_BELUM
        }
        val finalStatus = if (existing?.status == Constants.STATUS_SELESAI) Constants.STATUS_SELESAI else newStatus
        val updated = existing?.copy(
            status = finalStatus,
            terakhirDibuka = now
        ) ?: ProgresBelajarEntity(
            userId = userId,
            materiId = materiId,
            status = finalStatus,
            jumlahLatihan = 0,
            totalBintang = 0,
            terakhirDibuka = now
        )
        db.progresDao().upsert(updated)
    }

    suspend fun recordPracticeAttempt(
        userId: Int,
        materiId: Int,
        itemType: String,
        itemId: Int,
        itemLabel: String,
        teksTerdengar: String,
        sesuai: Boolean,
        percobaanKe: Int
    ) {
        val now = nowIso()
        db.riwayatDao().insert(
            RiwayatLatihanEntity(
                userId = userId,
                itemType = itemType,
                itemId = itemId,
                itemLabel = itemLabel,
                teksTerdengar = teksTerdengar,
                sesuai = sesuai,
                percobaanKe = percobaanKe,
                waktu = now
            )
        )
        val existing = db.progresDao().getByUserMateri(userId, materiId)
        val updated = existing?.copy(
            jumlahLatihan = existing.jumlahLatihan + 1,
            status = if (existing.status == Constants.STATUS_BELUM) Constants.STATUS_PROSES else existing.status,
            terakhirDibuka = now
        ) ?: ProgresBelajarEntity(
            userId = userId,
            materiId = materiId,
            status = Constants.STATUS_PROSES,
            jumlahLatihan = 1,
            totalBintang = 0,
            terakhirDibuka = now
        )
        db.progresDao().upsert(updated)
    }

    suspend fun saveQuizResult(
        userId: Int,
        materiId: Int,
        judulMateri: String,
        jenisKuis: String,
        jumlahBenar: Int,
        jumlahSoal: Int
    ): HasilKuisEntity {
        val skor = if (jumlahSoal > 0) ((jumlahBenar * 100.0) / jumlahSoal).toInt() else 0
        val bintang = when {
            skor >= 90 -> 3
            skor >= 70 -> 2
            skor >= 40 -> 1
            else -> 0
        }
        val now = nowIso()
        val hasil = HasilKuisEntity(
            userId = userId,
            materiId = materiId,
            judulMateri = judulMateri,
            jenisKuis = jenisKuis,
            skor = skor,
            bintang = bintang,
            jumlahBenar = jumlahBenar,
            jumlahSoal = jumlahSoal,
            waktu = now
        )
        val id = db.hasilKuisDao().insert(hasil).toInt()

        val existing = db.progresDao().getByUserMateri(userId, materiId)
        val updatedProgres = existing?.copy(
            totalBintang = existing.totalBintang + bintang,
            status = if (existing.status == Constants.STATUS_BELUM) Constants.STATUS_PROSES else existing.status,
            terakhirDibuka = now
        ) ?: ProgresBelajarEntity(
            userId = userId,
            materiId = materiId,
            status = Constants.STATUS_PROSES,
            jumlahLatihan = 0,
            totalBintang = bintang,
            terakhirDibuka = now
        )
        db.progresDao().upsert(updatedProgres)
        return hasil.copy(id = id)
    }

    private fun nowIso(): String {
        return SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).format(Date())
    }
}
