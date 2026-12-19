package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.entity.HasilKuisEntity
import com.example.data.entity.HurufHijaiyahEntity
import com.example.data.entity.KosakataEntity
import com.example.data.entity.MateriEntity
import com.example.data.entity.ProgresBelajarEntity
import com.example.data.entity.RiwayatLatihanEntity
import com.example.data.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert
    suspend fun insert(user: UserEntity): Long

    @Update
    suspend fun update(user: UserEntity)

    @Delete
    suspend fun delete(user: UserEntity)

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): UserEntity?

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getByUsername(username: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    fun observeById(id: Int): Flow<UserEntity?>

    @Query("SELECT COUNT(*) FROM users")
    suspend fun count(): Int
}

@Dao
interface MateriDao {
    @Insert
    suspend fun insert(materi: MateriEntity): Long

    @Insert
    suspend fun insertAll(daftar: List<MateriEntity>): List<Long>

    @Query("SELECT * FROM materi ORDER BY urutan ASC")
    fun observeAll(): Flow<List<MateriEntity>>

    @Query("SELECT * FROM materi ORDER BY urutan ASC")
    suspend fun getAll(): List<MateriEntity>

    @Query("SELECT * FROM materi WHERE jenis = :jenis ORDER BY urutan ASC")
    fun observeByJenis(jenis: String): Flow<List<MateriEntity>>

    @Query("SELECT * FROM materi WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): MateriEntity?

    @Query("SELECT COUNT(*) FROM materi")
    suspend fun count(): Int
}

@Dao
interface HurufDao {
    @Insert
    suspend fun insertAll(daftar: List<HurufHijaiyahEntity>): List<Long>

    @Query("SELECT * FROM huruf_hijaiyah ORDER BY urutan ASC")
    fun observeAll(): Flow<List<HurufHijaiyahEntity>>

    @Query("SELECT * FROM huruf_hijaiyah ORDER BY urutan ASC")
    suspend fun getAll(): List<HurufHijaiyahEntity>

    @Query("SELECT * FROM huruf_hijaiyah WHERE id = :id LIMIT 1")
    fun observeById(id: Int): Flow<HurufHijaiyahEntity?>

    @Query("SELECT COUNT(*) FROM huruf_hijaiyah")
    fun observeCount(): Flow<Int>
}

@Dao
interface KosakataDao {
    @Insert
    suspend fun insertAll(daftar: List<KosakataEntity>): List<Long>

    @Query("SELECT * FROM kosakata ORDER BY id ASC")
    suspend fun getAll(): List<KosakataEntity>

    @Query("SELECT * FROM kosakata WHERE materi_id = :materiId ORDER BY id ASC")
    fun observeByMateri(materiId: Int): Flow<List<KosakataEntity>>

    @Query("SELECT * FROM kosakata WHERE materi_id = :materiId ORDER BY id ASC")
    suspend fun getByMateri(materiId: Int): List<KosakataEntity>

    @Query("SELECT * FROM kosakata WHERE id = :id LIMIT 1")
    fun observeById(id: Int): Flow<KosakataEntity?>

    @Query("SELECT * FROM kosakata WHERE id != :excludeId ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomExcept(excludeId: Int, limit: Int): List<KosakataEntity>
}

@Dao
interface RiwayatDao {
    @Insert
    suspend fun insert(riwayat: RiwayatLatihanEntity): Long

    @Query("SELECT * FROM riwayat_latihan WHERE user_id = :userId ORDER BY id DESC LIMIT 50")
    fun observeByUser(userId: Int): Flow<List<RiwayatLatihanEntity>>

    @Query("SELECT COUNT(*) FROM riwayat_latihan WHERE user_id = :userId")
    fun observeCountByUser(userId: Int): Flow<Int>

    @Query("DELETE FROM riwayat_latihan WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM riwayat_latihan WHERE user_id = :userId")
    suspend fun deleteByUser(userId: Int)
}

@Dao
interface HasilKuisDao {
    @Insert
    suspend fun insert(hasil: HasilKuisEntity): Long

    @Query("SELECT * FROM hasil_kuis WHERE user_id = :userId ORDER BY id DESC")
    fun observeByUser(userId: Int): Flow<List<HasilKuisEntity>>

    @Query("SELECT COALESCE(AVG(skor), 0) FROM hasil_kuis WHERE user_id = :userId")
    fun observeAvgSkor(userId: Int): Flow<Int>

    @Query("SELECT COALESCE(SUM(bintang), 0) FROM hasil_kuis WHERE user_id = :userId")
    fun observeTotalBintang(userId: Int): Flow<Int>
}

@Dao
interface ProgresDao {
    @Query("SELECT * FROM progres_belajar WHERE user_id = :userId AND materi_id = :materiId LIMIT 1")
    suspend fun getByUserMateri(userId: Int, materiId: Int): ProgresBelajarEntity?

    @Query("SELECT * FROM progres_belajar WHERE user_id = :userId")
    fun observeByUser(userId: Int): Flow<List<ProgresBelajarEntity>>

    @Query("SELECT COUNT(*) FROM progres_belajar WHERE user_id = :userId AND status = 'SELESAI'")
    fun observeCountSelesai(userId: Int): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progres: ProgresBelajarEntity): Long
}
