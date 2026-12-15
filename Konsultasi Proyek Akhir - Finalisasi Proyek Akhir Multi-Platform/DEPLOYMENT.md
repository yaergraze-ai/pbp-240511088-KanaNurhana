# Panduan Deploy — LKP Pertemuan 15

Tahap deployment membutuhkan akses akun **MongoDB Atlas, penyedia hosting API (Render/Railway), Vercel, Android Studio, dan GitHub**. Tidak ada URL deployment atau APK yang diklaim sudah aktif.

## 1. Backend (Render atau Railway)

1. Push folder `lpk-4b - Integrasi API dengan MongoDB Atlas` ke repository (boleh subdirectory monorepo; gunakan Root Directory `lpk-4b - Integrasi API dengan MongoDB Atlas` jika tersedia).
2. Gunakan runtime Node.js; Build Command `npm install`, Start Command `npm start`.
3. Isi environment `MONGODB_URI` (rahasia), `PORT` jika diwajibkan platform (umumnya provider inject sendiri), dan `CORS_ORIGINS` dengan URL Vercel yang telah terdeploy.
4. Tambahkan izin IP Atlas untuk egress provider hosting. Perhatikan keamanan IP allowlist.
5. Uji `https://<api-host>/health` dan `https://<api-host>/api/items` sebelum menyambungkan aplikasi lain.

## 2. Frontend (Vercel)

1. Import repository GitHub dan atur Root Directory ke `UTS - Proyek Web Full-Stack`.
2. Framework: Vite; Build Command `npm run build`; Output Directory `dist`.
3. Set `VITE_API_URL` menjadi URL backend HTTPS (tanpa akhiran `/`).
4. Deploy, cek Fetch di browser dan seluruh CRUD di perangkat desktop dan mobile.
5. Jika CORS diblokir, masukkan URL domain web dengan tepat ke `CORS_ORIGINS` pada backend, kemudian redeploy API.

## 3. Android APK

1. Ubah `app/build.gradle.kts` pada `lpk-7 - Aplikasi Android Konsumsi REST API` bagian `API_BASE_URL` ke URL backend HTTPS dan akhiri dengan `/`.
2. Untuk production, hapus `android:usesCleartextTraffic="true"` di AndroidManifest.xml.
3. Android Studio → Build → Generate Signed Bundle/APK → APK; buat keystore pribadi yang disimpan aman.
4. Hasil release ditandatangani, rename misalnya `pbp-240511088-final.apk`. **Jangan commit private key / keystore**.
5. Instal APK pada HP, pastikan GET, POST, DELETE tersambung ke backend publik.

## 4. JavaFX

Impor proyek JavaFX `lpk-5b - Aplikasi Kalkulator JavaFX`, gunakan JDK 21, jalankan `mvn clean javafx:run`. Untuk paket desktop portabel gunakan `jpackage` (perlu konfigurasi runtime/dependency). `mvn package` saja tidak otomatis menghasilkan fat JAR yang bisa berjalan dengan `java -jar` pada semua mesin.

## 5. Video demo

Rekam durasi maksimal 5 menit untuk LKP 15; UAS presentasi 10 menit dan Q&A 5 menit. Ikuti `../UAS - Presentasi & Demo Proyek Akhir/SKENARIO-DEMO.md`.
