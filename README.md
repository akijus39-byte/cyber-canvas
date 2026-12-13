# Cyber Canvas — jadi APK via GitHub

Aplikasi corat-coret dibungkus jadi aplikasi Android murni (WebView, 100% offline).

## Cara bikin APK (gratis, tanpa install apa-apa)

1. Buka https://github.com/new — buat repository baru (nama bebas, Public/Private sama-sama bisa).
2. Di halaman repo kosong itu klik **"uploading an existing file"** (atau Add file → Upload files).
3. Seret SEMUA isi zip ini (folder .github, app, file README, dll — struktur folder harus tetap sama).
4. Klik **Commit changes**, tunggu sampai upload selesai.
5. Buka tab **Actions** → kalau diminta, klik **"I understand my workflows, go ahead and enable them"**.
6. Klik workflow **"Build APK"** di kiri → **Run workflow** (atau otomatis jalan sendiri setelah push).
7. Tunggu 5–10 menit sampai selesai (centang hijau).
8. Buka hasil run → bagian bawah **Artifacts** → download **cyber-canvas-apk** (file zip, ekstrak isinya: app-debug.apk).
9. Pindahkan APK ke HP → buka → izinkan **"Install dari sumber tak dikenal"** → jadi aplikasi beneran. 📱

## Catatan

- Ini APK debug (ditandatangani kunci debug) — normal untuk pemakaian pribadi, tinggal install.
- Kalau nanti mau update aplikasinya: ganti file app/src/main/assets/www/index.html dan folder app/src/main/assets/www/src dengan versi baru, commit, APK baru kebangun otomatis.
- Mau ganti nama/paket aplikasi: edit android:label di AndroidManifest.xml dan applicationId di app/build.gradle.
