# Proyek Akhir — Inventaris Kampus Multi-Platform

**Identitas kontributor:** Kana Nurhana — 240511088 — TI24D. Untuk UAS, modul meminta **kelompok 3–4 orang**; anggota serta kontribusi nyata harus diisi oleh tim, tidak diada-adakan.

## Deskripsi

Aplikasi inventaris barang sederhana dengan web React dan Android Kotlin, menggunakan satu REST API Express yang terhubung ke MongoDB Atlas. Keduanya membaca database yang sama agar data konsisten.

## Arsitektur

![Arsitektur web Android API MongoDB](./assets/arsitektur.svg)

## Teknologi

- Backend: Express.js, Mongoose, MongoDB Atlas.
- Frontend: React 18, Vite 6, responsive CSS.
- Mobile: Kotlin, Jetpack Compose, Retrofit.
- Desktop (praktikum terpisah): JavaFX + Maven.

## Lokasi komponen

- API: `../lpk-4b - Integrasi API dengan MongoDB Atlas`
- Web: `../UTS - Proyek Web Full-Stack`
- Android: `../lpk-7 - Aplikasi Android Konsumsi REST API`
- JavaFX: `../lpk-5b - Aplikasi Kalkulator JavaFX`

## URL deployment

- Web: **belum deploy** (isi URL hasil verifikasi di sini).
- API: **belum deploy** (isi URL hasil verifikasi di sini).
- APK release: **belum dibuild/ditandatangani**.

## Cara menjalankan

Ikuti `../PANDUAN-INSTALASI-WINDOWS.md` dan `DEPLOYMENT.md`. API lengkap: `API.md`.

## Rencana pengujian

1. Jalankan web dan Android dengan endpoint API sama.
2. Tambah barang pada Android → cek di MongoDB Atlas → refresh web → muncul.
3. Edit barang pada web → refresh Android → data harga baru tampil.
4. Hapus barang pada web → refresh Android → barang hilang.
5. Uji API offline atau input invalid, pastikan pesan error ditampilkan.

## Kebutuhan dokumentasi

Screenshot web, screenshot Android, screenshot dashboard MongoDB, APK release, URL API/web, video demo, dan keterangan pembagian tugas tim perlu ditambahkan **setelah kegiatan benar-benar dilakukan**.
