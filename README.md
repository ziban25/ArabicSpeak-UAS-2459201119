# ARABIC SPEAK

**Belajar Bahasa Arab, Berani Bicara!**

ARABIC SPEAK adalah aplikasi Android berbasis Kotlin & Jetpack Compose untuk membantu siswa SD belajar huruf hijaiyah, kosakata bahasa Arab sehari-hari, latihan pengucapan, dan kuis interaktif bersama maskot **Dziiban**.

## Fitur Utama

- **Autentikasi & Profil Anak**: Pendaftaran dan masuk akun lokal dengan password dan PIN orang tua yang di-hash menggunakan salted SHA-256, dilengkapi pilihan kelas SD (1–6) dan 4 avatar anak.
- **Huruf Hijaiyah**: 28 huruf hijaiyah lengkap dengan transliterasi, penjelasan makhraj, penanda progres belajar, serta pemutaran suara (`TextToSpeech` `ar-SA` atau berkas audio lokal).
- **Kosakata Tematik**: 35 kosakata sehari-hari dalam 8 tema (Hewan, Buah-buahan, Warna, Angka, Anggota Tubuh, Benda Sekolah, Keluarga, dan Salam Sehari-hari) dengan ilustrasi ramah anak.
- **Latihan Pengucapan**: Pengenalan suara bahasa Arab (`SpeechRecognizer` `ar-SA`) dengan normalisasi teks Arab (`AnswerMatcher`) dan umpan balik positif yang memotivasi anak.
- **Permainan & Kuis Interaktif**: 4 mode kuis — *Pilihan Ganda*, *Tebak Gambar*, *Cocokkan Suara*, dan *Tebak Arti* — per tema maupun gabungan semua tema dengan sistem bintang dan skor.
- **Progres Belajar**: Ringkasan jumlah materi selesai, total latihan, rata-rata nilai kuis, koleksi bintang, dan riwayat aktivitas.
- **Panel Orang Tua & Batas Harian**: Dilindungi PIN 4 angka untuk memantau perkembangan anak, mengatur batas waktu belajar harian, serta membuka layar istirahat saat batas harian tercapai.
- **Pengaturan Suara**: Kontrol aktif/nonaktif suara dan mode pelafalan pelan bagi pemula.

## Teknologi

- **Bahasa**: Kotlin
- **UI**: Jetpack Compose & Material Design 3
- **Navigasi**: Navigation Compose
- **Arsitektur**: MVVM (`ViewModel`, `StateFlow`, `collectAsStateWithLifecycle`)
- **Penyimpanan Lokal**: Room Database (SQLite) & SharedPreferences
- **Audio & Suara**: Android `TextToSpeech` (`ar-SA`), `MediaPlayer`, & `SpeechRecognizer` (`ar-SA`)
- **Tipografi**: Google Fonts lokal (*Nunito* & *Noto Naskh Arabic*)
- **Pengujian**: JUnit & Robolectric

## Izin Aplikasi

- `INTERNET`: Digunakan oleh layanan pengenalan suara (`SpeechRecognizer`) saat perangkat membutuhkannya.
- `RECORD_AUDIO`: Diminta saat pengguna memulai latihan pengucapan melalui mikrofon.

## Catatan

Fitur latihan pengucapan mencocokkan kata hasil pengenalan suara (`ar-SA`) dengan kata target sebagai alat bantu belajar, bukan pengganti bimbingan guru untuk penilaian makhraj dan tajwid yang tepat.

## Menjalankan Proyek

1. Buka folder proyek ini di **Android Studio**.
2. Tunggu hingga sinkronisasi Gradle selesai.
3. Jalankan pada perangkat Android atau emulator (minimal Android 7.0 / API 24).
4. Untuk menjalankan unit test:

```bash
./gradlew :app:testDebugUnitTest
```
