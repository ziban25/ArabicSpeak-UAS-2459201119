package com.example.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [
        Index(value = ["email"], unique = true),
        Index(value = ["username"], unique = true)
    ]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val email: String,
    @ColumnInfo(name = "password_hash") val passwordHash: String,
    @ColumnInfo(name = "nama_anak") val namaAnak: String,
    val kelas: Int,
    val avatar: String,
    @ColumnInfo(name = "pin_orang_tua") val pinOrangTua: String,
    @ColumnInfo(name = "batas_menit_harian") val batasMenitHarian: Int = 30
)

@Entity(tableName = "materi")
data class MateriEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jenis: String,
    val kategori: String,
    val judul: String,
    @ColumnInfo(name = "tingkat_kelas") val tingkatKelas: Int,
    val urutan: Int
)

@Entity(
    tableName = "huruf_hijaiyah",
    foreignKeys = [
        ForeignKey(
            entity = MateriEntity::class,
            parentColumns = ["id"],
            childColumns = ["materi_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["materi_id"])]
)
data class HurufHijaiyahEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "materi_id") val materiId: Int,
    @ColumnInfo(name = "huruf_arab") val hurufArab: String,
    val transliterasi: String,
    val makhraj: String,
    @ColumnInfo(name = "audio_url") val audioUrl: String,
    val urutan: Int
)

@Entity(
    tableName = "kosakata",
    foreignKeys = [
        ForeignKey(
            entity = MateriEntity::class,
            parentColumns = ["id"],
            childColumns = ["materi_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["materi_id"])]
)
data class KosakataEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "materi_id") val materiId: Int,
    @ColumnInfo(name = "kata_arab") val kataArab: String,
    val transliterasi: String,
    @ColumnInfo(name = "arti_indonesia") val artiIndonesia: String,
    @ColumnInfo(name = "gambar_url") val gambarUrl: String,
    @ColumnInfo(name = "audio_url") val audioUrl: String
)

@Entity(
    tableName = "riwayat_latihan",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["user_id"])]
)
data class RiwayatLatihanEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "item_type") val itemType: String,
    @ColumnInfo(name = "item_id") val itemId: Int,
    @ColumnInfo(name = "item_label") val itemLabel: String,
    @ColumnInfo(name = "teks_terdengar") val teksTerdengar: String,
    val sesuai: Boolean,
    @ColumnInfo(name = "percobaan_ke") val percobaanKe: Int,
    val waktu: String
)

@Entity(
    tableName = "hasil_kuis",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MateriEntity::class,
            parentColumns = ["id"],
            childColumns = ["materi_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["user_id"]), Index(value = ["materi_id"])]
)
data class HasilKuisEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "materi_id") val materiId: Int,
    @ColumnInfo(name = "judul_materi") val judulMateri: String,
    @ColumnInfo(name = "jenis_kuis") val jenisKuis: String,
    val skor: Int,
    val bintang: Int,
    @ColumnInfo(name = "jumlah_benar") val jumlahBenar: Int,
    @ColumnInfo(name = "jumlah_soal") val jumlahSoal: Int,
    val waktu: String
)

@Entity(
    tableName = "progres_belajar",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MateriEntity::class,
            parentColumns = ["id"],
            childColumns = ["materi_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["user_id"]),
        Index(value = ["materi_id"]),
        Index(value = ["user_id", "materi_id"], unique = true)
    ]
)
data class ProgresBelajarEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "materi_id") val materiId: Int,
    val status: String,
    @ColumnInfo(name = "jumlah_latihan") val jumlahLatihan: Int,
    @ColumnInfo(name = "total_bintang") val totalBintang: Int,
    @ColumnInfo(name = "terakhir_dibuka") val terakhirDibuka: String
)
