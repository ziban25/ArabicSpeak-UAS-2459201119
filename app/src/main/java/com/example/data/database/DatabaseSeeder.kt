package com.example.data.database

import androidx.room.withTransaction
import com.example.data.entity.HurufHijaiyahEntity
import com.example.data.entity.KosakataEntity
import com.example.data.entity.MateriEntity
import com.example.utils.Constants

object DatabaseSeeder {
    suspend fun seedIfEmpty(db: AppDatabase) {
        if (db.materiDao().count() > 0) return

        db.withTransaction {
            if (db.materiDao().count() == 0) {
                val materiList = listOf(
                    MateriEntity(jenis = Constants.JENIS_HURUF, kategori = "Huruf Hijaiyah", judul = "Huruf Hijaiyah", tingkatKelas = 1, urutan = 1),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Hewan", judul = "Hewan", tingkatKelas = 1, urutan = 2),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Buah-buahan", judul = "Buah-buahan", tingkatKelas = 1, urutan = 3),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Warna", judul = "Warna", tingkatKelas = 2, urutan = 4),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Angka", judul = "Angka", tingkatKelas = 2, urutan = 5),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Anggota Tubuh", judul = "Anggota Tubuh", tingkatKelas = 3, urutan = 6),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Benda Sekolah", judul = "Benda Sekolah", tingkatKelas = 3, urutan = 7),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Keluarga", judul = "Keluarga", tingkatKelas = 4, urutan = 8),
                    MateriEntity(jenis = Constants.JENIS_KOSAKATA, kategori = "Salam Sehari-hari", judul = "Salam Sehari-hari", tingkatKelas = 5, urutan = 9)
                )
                val ids = db.materiDao().insertAll(materiList).map { it.toInt() }
                val idHuruf = ids[0]
                val idHewan = ids[1]
                val idBuah = ids[2]
                val idWarna = ids[3]
                val idAngka = ids[4]
                val idTubuh = ids[5]
                val idSekolah = ids[6]
                val idKeluarga = ids[7]
                val idSalam = ids[8]

                val hurufList = listOf(
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ا", transliterasi = "Alif", makhraj = "Keluar dari rongga mulut tanpa hambatan, diucapkan ringan.", audioUrl = "huruf_alif", urutan = 1),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ب", transliterasi = "Ba", makhraj = "Huruf Ba keluar dari dua bibir yang bertemu rapat.", audioUrl = "huruf_ba", urutan = 2),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ت", transliterasi = "Ta", makhraj = "Ujung lidah menyentuh pangkal gigi seri atas dengan lembut.", audioUrl = "huruf_ta", urutan = 3),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ث", transliterasi = "Tsa", makhraj = "Ujung lidah sedikit menempel pada ujung gigi seri atas.", audioUrl = "huruf_tsa", urutan = 4),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ج", transliterasi = "Jim", makhraj = "Tengah lidah menempel pada langit-langit bagian tengah.", audioUrl = "huruf_jim", urutan = 5),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ح", transliterasi = "Ha", makhraj = "Keluar dari tengah tenggorokan dengan hembusan napas bersih.", audioUrl = "huruf_ha", urutan = 6),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "خ", transliterasi = "Kha", makhraj = "Keluar dari tenggorokan bagian atas dekat pangkal lidah.", audioUrl = "huruf_kha", urutan = 7),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "د", transliterasi = "Dal", makhraj = "Ujung lidah menekan pangkal gigi seri atas dengan jelas.", audioUrl = "huruf_dal", urutan = 8),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ذ", transliterasi = "Dzal", makhraj = "Ujung lidah menyentuh ujung gigi seri atas dengan suara lembut.", audioUrl = "huruf_dzal", urutan = 9),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ر", transliterasi = "Ra", makhraj = "Ujung lidah menyentuh gusi atas sedikit bergetar ringan.", audioUrl = "huruf_ra", urutan = 10),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ز", transliterasi = "Zai", makhraj = "Ujung lidah dekat gigi seri bawah dengan bunyi mendesis halus.", audioUrl = "huruf_zai", urutan = 11),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "س", transliterasi = "Sin", makhraj = "Ujung lidah di belakang gigi seri bawah dengan desis ringan.", audioUrl = "huruf_sin", urutan = 12),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ش", transliterasi = "Syin", makhraj = "Tengah lidah mendekati langit-langit dengan suara menyebar.", audioUrl = "huruf_syin", urutan = 13),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ص", transliterasi = "Shad", makhraj = "Seperti Sin tetapi pangkal lidah diangkat sehingga terdengar tebal.", audioUrl = "huruf_shad", urutan = 14),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ض", transliterasi = "Dhad", makhraj = "Tepi lidah menekan gigi geraham atas sebelah kanan atau kiri.", audioUrl = "huruf_dhad", urutan = 15),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ط", transliterasi = "Tha", makhraj = "Ujung lidah menekan pangkal gigi atas dengan pangkal lidah terangkat.", audioUrl = "huruf_tha", urutan = 16),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ظ", transliterasi = "Zha", makhraj = "Ujung lidah di ujung gigi seri atas dengan bunyi tebal.", audioUrl = "huruf_zha", urutan = 17),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ع", transliterasi = "'Ain", makhraj = "Keluar dari tengah tenggorokan dengan suara bulat dan jernih.", audioUrl = "huruf_ain", urutan = 18),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "غ", transliterasi = "Ghain", makhraj = "Keluar dari tenggorokan bagian atas dengan bunyi tebal.", audioUrl = "huruf_ghain", urutan = 19),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ف", transliterasi = "Fa", makhraj = "Perut bibir bawah menyentuh ujung gigi seri atas.", audioUrl = "huruf_fa", urutan = 20),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ق", transliterasi = "Qaf", makhraj = "Pangkal lidah menyentuh langit-langit lunak bagian belakang.", audioUrl = "huruf_qaf", urutan = 21),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ك", transliterasi = "Kaf", makhraj = "Pangkal lidah sedikit lebih ke depan dari Qaf menyentuh langit-langit.", audioUrl = "huruf_kaf", urutan = 22),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ل", transliterasi = "Lam", makhraj = "Tepi dan ujung lidah menyentuh gusi gigi depan atas.", audioUrl = "huruf_lam", urutan = 23),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "م", transliterasi = "Mim", makhraj = "Dua bibir bertemu rapat disertai dengung lembut di hidung.", audioUrl = "huruf_mim", urutan = 24),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ن", transliterasi = "Nun", makhraj = "Ujung lidah menyentuh gusi atas disertai dengung ringan.", audioUrl = "huruf_nun", urutan = 25),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ه", transliterasi = "Ha'", makhraj = "Keluar dari pangkal tenggorokan paling bawah dengan hembusan lembut.", audioUrl = "huruf_ha_besar", urutan = 26),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "و", transliterasi = "Wau", makhraj = "Dua bibir dimonyongkan membentuk lingkaran kecil.", audioUrl = "huruf_wau", urutan = 27),
                    HurufHijaiyahEntity(materiId = idHuruf, hurufArab = "ي", transliterasi = "Ya", makhraj = "Tengah lidah terangkat ke langit-langit tengah tanpa menutup penuh.", audioUrl = "huruf_ya", urutan = 28)
                )
                db.hurufDao().insertAll(hurufList)

                val kosakataList = listOf(
                    // Hewan (5)
                    KosakataEntity(materiId = idHewan, kataArab = "قِطَّةٌ", transliterasi = "qiththah", artiIndonesia = "Kucing", gambarUrl = "kucing", audioUrl = "kata_kucing"),
                    KosakataEntity(materiId = idHewan, kataArab = "كَلْبٌ", transliterasi = "kalb", artiIndonesia = "Anjing", gambarUrl = "anjing", audioUrl = "kata_anjing"),
                    KosakataEntity(materiId = idHewan, kataArab = "طَيْرٌ", transliterasi = "thair", artiIndonesia = "Burung", gambarUrl = "burung", audioUrl = "kata_burung"),
                    KosakataEntity(materiId = idHewan, kataArab = "سَمَكَةٌ", transliterasi = "samakah", artiIndonesia = "Ikan", gambarUrl = "ikan", audioUrl = "kata_ikan"),
                    KosakataEntity(materiId = idHewan, kataArab = "أَسَدٌ", transliterasi = "asad", artiIndonesia = "Singa", gambarUrl = "singa", audioUrl = "kata_singa"),

                    // Buah-buahan (4)
                    KosakataEntity(materiId = idBuah, kataArab = "تُفَّاحَةٌ", transliterasi = "tuffaahah", artiIndonesia = "Apel", gambarUrl = "apel", audioUrl = "kata_apel"),
                    KosakataEntity(materiId = idBuah, kataArab = "مَوْزٌ", transliterasi = "mauz", artiIndonesia = "Pisang", gambarUrl = "pisang", audioUrl = "kata_pisang"),
                    KosakataEntity(materiId = idBuah, kataArab = "بُرْتُقَالٌ", transliterasi = "burtuqaal", artiIndonesia = "Jeruk", gambarUrl = "jeruk", audioUrl = "kata_jeruk"),
                    KosakataEntity(materiId = idBuah, kataArab = "عِنَبٌ", transliterasi = "'inab", artiIndonesia = "Anggur", gambarUrl = "anggur", audioUrl = "kata_anggur"),

                    // Warna (4)
                    KosakataEntity(materiId = idWarna, kataArab = "أَحْمَرُ", transliterasi = "ahmar", artiIndonesia = "Merah", gambarUrl = "merah", audioUrl = "kata_merah"),
                    KosakataEntity(materiId = idWarna, kataArab = "أَزْرَقُ", transliterasi = "azraq", artiIndonesia = "Biru", gambarUrl = "biru", audioUrl = "kata_biru"),
                    KosakataEntity(materiId = idWarna, kataArab = "أَخْضَرُ", transliterasi = "akhdhar", artiIndonesia = "Hijau", gambarUrl = "hijau", audioUrl = "kata_hijau"),
                    KosakataEntity(materiId = idWarna, kataArab = "أَصْفَرُ", transliterasi = "ashfar", artiIndonesia = "Kuning", gambarUrl = "kuning", audioUrl = "kata_kuning"),

                    // Angka (5)
                    KosakataEntity(materiId = idAngka, kataArab = "وَاحِدٌ", transliterasi = "waahid", artiIndonesia = "Satu", gambarUrl = "satu", audioUrl = "kata_satu"),
                    KosakataEntity(materiId = idAngka, kataArab = "اِثْنَانِ", transliterasi = "itsnaan", artiIndonesia = "Dua", gambarUrl = "dua", audioUrl = "kata_dua"),
                    KosakataEntity(materiId = idAngka, kataArab = "ثَلَاثَةٌ", transliterasi = "tsalaatsah", artiIndonesia = "Tiga", gambarUrl = "tiga", audioUrl = "kata_tiga"),
                    KosakataEntity(materiId = idAngka, kataArab = "أَرْبَعَةٌ", transliterasi = "arba'ah", artiIndonesia = "Empat", gambarUrl = "empat", audioUrl = "kata_empat"),
                    KosakataEntity(materiId = idAngka, kataArab = "خَمْسَةٌ", transliterasi = "khamsah", artiIndonesia = "Lima", gambarUrl = "lima", audioUrl = "kata_lima"),

                    // Anggota Tubuh (4)
                    KosakataEntity(materiId = idTubuh, kataArab = "رَأْسٌ", transliterasi = "ra's", artiIndonesia = "Kepala", gambarUrl = "kepala", audioUrl = "kata_kepala"),
                    KosakataEntity(materiId = idTubuh, kataArab = "عَيْنٌ", transliterasi = "'ain", artiIndonesia = "Mata", gambarUrl = "mata", audioUrl = "kata_mata"),
                    KosakataEntity(materiId = idTubuh, kataArab = "يَدٌ", transliterasi = "yad", artiIndonesia = "Tangan", gambarUrl = "tangan", audioUrl = "kata_tangan"),
                    KosakataEntity(materiId = idTubuh, kataArab = "رِجْلٌ", transliterasi = "rijl", artiIndonesia = "Kaki", gambarUrl = "kaki", audioUrl = "kata_kaki"),

                    // Benda Sekolah (5)
                    KosakataEntity(materiId = idSekolah, kataArab = "كِتَابٌ", transliterasi = "kitaab", artiIndonesia = "Buku", gambarUrl = "buku", audioUrl = "kata_buku"),
                    KosakataEntity(materiId = idSekolah, kataArab = "قَلَمٌ", transliterasi = "qalam", artiIndonesia = "Pena", gambarUrl = "pena", audioUrl = "kata_pena"),
                    KosakataEntity(materiId = idSekolah, kataArab = "مَكْتَبٌ", transliterasi = "maktab", artiIndonesia = "Meja", gambarUrl = "meja", audioUrl = "kata_meja"),
                    KosakataEntity(materiId = idSekolah, kataArab = "كُرْسِيٌّ", transliterasi = "kursiyy", artiIndonesia = "Kursi", gambarUrl = "kursi", audioUrl = "kata_kursi"),
                    KosakataEntity(materiId = idSekolah, kataArab = "حَقِيبَةٌ", transliterasi = "haqiibah", artiIndonesia = "Tas", gambarUrl = "tas", audioUrl = "kata_tas"),

                    // Keluarga (4)
                    KosakataEntity(materiId = idKeluarga, kataArab = "أَبٌ", transliterasi = "ab", artiIndonesia = "Ayah", gambarUrl = "ayah", audioUrl = "kata_ayah"),
                    KosakataEntity(materiId = idKeluarga, kataArab = "أُمٌّ", transliterasi = "umm", artiIndonesia = "Ibu", gambarUrl = "ibu", audioUrl = "kata_ibu"),
                    KosakataEntity(materiId = idKeluarga, kataArab = "أَخٌ", transliterasi = "akh", artiIndonesia = "Saudara Laki-laki", gambarUrl = "saudara_lk", audioUrl = "kata_saudara_lk"),
                    KosakataEntity(materiId = idKeluarga, kataArab = "أُخْتٌ", transliterasi = "ukht", artiIndonesia = "Saudara Perempuan", gambarUrl = "saudara_pr", audioUrl = "kata_saudara_pr"),

                    // Salam Sehari-hari (4)
                    KosakataEntity(materiId = idSalam, kataArab = "السَّلَامُ عَلَيْكُمْ", transliterasi = "Assalaamu'alaikum", artiIndonesia = "Semoga keselamatan bagimu", gambarUrl = "salam", audioUrl = "kata_salam"),
                    KosakataEntity(materiId = idSalam, kataArab = "صَبَاحُ الْخَيْرِ", transliterasi = "Shabaahul khair", artiIndonesia = "Selamat pagi", gambarUrl = "pagi", audioUrl = "kata_pagi"),
                    KosakataEntity(materiId = idSalam, kataArab = "شُكْرًا", transliterasi = "Syukran", artiIndonesia = "Terima kasih", gambarUrl = "syukran", audioUrl = "kata_syukran"),
                    KosakataEntity(materiId = idSalam, kataArab = "مَعَ السَّلَامَةِ", transliterasi = "Ma'as salaamah", artiIndonesia = "Sampai jumpa", gambarUrl = "sampai_jumpa", audioUrl = "kata_sampai_jumpa")
                )
                db.kosakataDao().insertAll(kosakataList)
            }
        }
    }
}
