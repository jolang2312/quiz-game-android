# Quiz Game Android (SMKN 1 Kepanjen)

Aplikasi game kuis Android interaktif berbasis Kotlin & XML lengkap dengan layar beranda, sesi permainan kuis, dan papan skor akhir.

## Fitur Utama
- **Layar Menu & Pemilihan Kuis:** Memulai permainan langsung dari MainActivity.
- **Layar Permainan Interaktif:** Menjawab pertanyaan kuis dengan umpan balik langsung.
- **Papan Skor Akhir:** Menampilkan perolehan nilai pada ActivityScoreScreen.

## Tech Stack
- **Bahasa & Framework:** Kotlin, Android SDK (XML Layouts)
- **Database / Backend:** Local In-Memory Quiz Data
- **Autentikasi & Tools:** AndroidX AppCompat, Material Components

## Struktur Projek
```text
Jolang_SMKN1_Kepanjen/
├── app/src/main/java/com/example/jolang_smkn1_kepanjen/
│   ├── MainActivity.kt
│   ├── ActivityGameScreen.kt
│   └── ActivityScoreScreen.kt
├── app/src/main/res/
└── build.gradle.kts
```

## Cara Menjalankan / Build
1. Buka folder projek menggunakan **Android Studio**.
2. Tunggu hingga proses **Gradle Sync** selesai mengunduh seluruh dependensi.
3. Pilih emulator Android atau perangkat fisik (USB Debugging aktif), lalu klik **Run (`Shift + F10`)** atau jalankan:
   ```bash
   ./gradlew assembleDebug
   ```
