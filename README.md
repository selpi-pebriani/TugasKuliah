<div align="center">

# 📚 Tugas Kuliah

**Aplikasi Android untuk mencatat tugas pribadi dan tugas kelompok, lengkap dengan prioritas, tenggat, dan progres.**

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%20Design%203-6C58C8?style=for-the-badge&logo=materialdesign&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24%20(Android%207.0)-informational?style=for-the-badge)

</div>

---

## ✨ Tentang Aplikasi

**Tugas Kuliah** membantu mahasiswa merapikan semua tugas di satu tempat. Tidak perlu lagi mencatat di banyak aplikasi atau bertanya satu per satu di grup chat untuk tahu siapa yang sudah mengerjakan bagiannya. Progres tugas pribadi maupun kelompok terlihat langsung di layar.

## 🎯 Fitur Utama

| Ikon | Fitur | Keterangan |
|:---:|---|---|
| 🔐 | **Registrasi dan Login** | Buat akun baru, kolom diperiksa otomatis (email, sandi minimal 6 karakter) |
| ✅ | **Tugas Pribadi** | Tambah, ubah, hapus, dan tandai selesai |
| 🚦 | **Prioritas** | Rendah 🟢, Sedang 🟡, Tinggi 🔴 |
| 📅 | **Tenggat** | Setiap tugas punya tanggal dan jam batas |
| 📊 | **Progres Harian** | Persentase tugas pribadi yang sudah selesai |
| 👥 | **Kelompok** | Buat kelompok, tambah anggota, ketua ditandai otomatis |
| 🧑‍💻 | **Penanggung Jawab** | Setiap tugas kelompok diberikan ke satu anggota |
| 🔄 | **Status Tugas Kelompok** | Belum → Dikerjakan → Selesai (cukup ketuk kartu) |
| 📈 | **Progres Kelompok** | Dihitung otomatis dari tugas yang berstatus Selesai |

## 📱 Daftar Layar (9 Layar)

| No | Layar | Fungsi |
|:--:|---|---|
| 1 | 🔑 **Login** | Masuk dengan email dan kata sandi |
| 2 | 📝 **Registrasi** | Membuat akun baru |
| 3 | 🏠 **Daftar Tugas** | Layar utama: progres hari ini dan daftar tugas pribadi |
| 4 | ➕ **Tambah Tugas** | Form tugas baru (judul, catatan, tenggat, prioritas) |
| 5 | 🔍 **Detail Tugas** | Tandai selesai, ubah, atau hapus tugas |
| 6 | 👨‍👩‍👧 **Daftar Kelompok** | Semua kelompok beserta bar progres |
| 7 | 🆕 **Buat Kelompok** | Nama, mata kuliah, tenggat, dan anggota |
| 8 | 📋 **To-Do Kelompok** | Tugas kelompok, penanggung jawab, dan status |
| 9 | 📌 **Tambah Tugas Kelompok** | Tugas baru dengan penanggung jawab |

## 🖼️ Tangkapan Layar

<p align="center">
  <img src="01-login.jpeg" width="200">
  <img src="02-registrasi.jpeg" width="200">
  <img src="03-daftar-tugas.jpeg" width="200">
</p>
<p align="center">
  <img src="04-tambah-tugas.jpeg" width="200">
  <img src="05-detail-tugas.jpeg" width="200">
  <img src="06-daftar-kelompok.jpeg" width="200">
</p>
<p align="center">
  <img src="07-buat-kelompok.jpeg" width="200">
  <img src="08-todo-kelompok.jpeg" width="200">
  <img src="09-tambah-tugas-kelompok.jpeg" width="200">
</p>

## 🧮 Cara Progres Dihitung

```
Progres harian   = tugas pribadi selesai  ÷  total tugas pribadi
Progres kelompok = tugas berstatus Selesai ÷  total tugas kelompok
```

Kelompok dinyatakan **tuntas** bila semua tugasnya berstatus Selesai. 🎉

## 🛠️ Teknologi yang Digunakan

| Komponen | Teknologi |
|---|---|
| 💻 Bahasa | Kotlin |
| 🎨 Tampilan | Jetpack Compose + Material 3 |
| 🧭 Navigasi | Navigation Compose |
| 🧠 Arsitektur | MVVM (ViewModel + State) |
| ⚙️ Build | Gradle (Kotlin DSL) |
| 📱 Minimum Android | Android 7.0 (API 24) |

## 🗂️ Struktur Proyek

```
TugasKuliah/
├── app/
│   ├── build.gradle.kts            # Pengaturan modul dan library
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── res/values/themes.xml
│       └── java/com/example/tugaskuliah/
│           ├── MainActivity.kt     # Pintu masuk, tema, dan navigasi
│           ├── AppViewModel.kt     # Data dan logika (login, tugas, kelompok)
│           ├── Screens.kt          # Semua tampilan layar
│           └── Previews.kt         # Preview layar di Android Studio
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 🚀 Cara Menjalankan

1. 📥 **Unduh atau clone** repositori ini.
   ```bash
   git clone https://github.com/selpi-pebriani/TugasKuliah.git
   ```
2. 📂 Buka folder proyek di **Android Studio** (menu **File → Open**).
3. ⏳ Tunggu **Gradle Sync** selesai (butuh internet saat pertama kali).
4. 📲 Colokkan HP dengan **USB debugging** aktif, atau pakai emulator.
5. ▶️ Klik tombol **Run**. Aplikasi akan terpasang dan terbuka di perangkat.

> 💡 **Tips:** untuk melihat semua layar tanpa menjalankan aplikasi, buka `Previews.kt`, pilih tampilan **Split**, lalu klik **Build & Refresh**.

## 📦 Membuat File APK

1. Buka menu **Build → Generate App Bundles or APKs → Generate APKs**.
2. Klik **locate** pada notifikasi yang muncul.
3. File ada di `app/build/outputs/apk/debug/app-debug.apk`.

## 🗺️ Rencana Pengembangan

- [ ] 💾 Penyimpanan permanen (Room atau database lokal)
- [ ] ☁️ Sinkronisasi lewat REST API dan database MySQL
- [ ] 🔔 Pengingat tenggat tugas
- [ ] 📆 Pemilih tanggal (date picker) dan filter tugas per hari
- [ ] 🌙 Mode gelap

## ⚠️ Catatan

Data saat ini disimpan di memori aplikasi, sehingga akan kembali ke data contoh setiap aplikasi ditutup total. Penyimpanan permanen masuk dalam rencana pengembangan di atas.

## 👩‍💻 Penyusun

| | |
|---|---|
| 👤 **Nama** | Selpi Pebriani |
| 🆔 **NPM** | 2459201053 |
| 🏫 **Kelas** | 5A |
| 🎓 **Universitas** | Universitas Muhammadiyah Kotabumi |
| 📖 **Mata kuliah** | Pemrograman Mobile |
| 🔗 **GitHub** | [github.com/selpi-pebriani](https://github.com/selpi-pebriani) |

---

<div align="center">

⭐ Kalau proyek ini bermanfaat, jangan lupa beri bintang! ⭐

</div>
