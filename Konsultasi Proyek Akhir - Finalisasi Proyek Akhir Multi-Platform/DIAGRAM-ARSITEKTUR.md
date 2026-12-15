# Arsitektur proyek akhir

```mermaid
flowchart LR
  A[Browser Web / React Vite] -->|HTTPS GET POST PUT DELETE| C[Express REST API]
  B[Android / Kotlin + Retrofit] -->|HTTPS GET POST PUT DELETE| C
  C -->|Mongoose| D[(MongoDB Atlas)]
  E[JavaFX Kalkulator] -.->|Praktikum desktop mandiri| E
  F[Android Room Catatan] -.->|SQLite lokal, terpisah| F
```

Alur sinkronisasi: tambah item dari Android → MongoDB tersimpan melalui API → refresh React untuk membaca perubahan → hapus melalui React → refresh Android untuk memuat daftar terbaru. Tidak ada sinkronisasi langsung antar klien; keduanya mengakses REST API yang sama.
