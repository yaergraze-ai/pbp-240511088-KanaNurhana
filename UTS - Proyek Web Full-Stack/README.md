# UTS — Inventaris Kampus (Full-Stack)

Kriteria modul: React ≥3 komponen, Express + MongoDB, CRUD ≥3 operasi, UI responsif. Implementasi ini memiliki create/read/update/delete memakai backend `../LKP 4B - Integrasi API dengan MongoDB Atlas`. API tidak diduplikasi agar proyek UTS menguji integrasi sesungguhnya.

## Jalankan

1. Konfigurasikan `.env` di `../LKP 4B - Integrasi API dengan MongoDB Atlas` dengan MongoDB Atlas milik Anda, `npm install` dan `npm start`.
2. Di folder ini, `npm install`, `npm run dev`.
3. Default web `localhost:5173` → API `localhost:3000`. Jika URL berbeda, `Copy-Item .env.example .env.local` dan ubah `VITE_API_URL`.
4. Uji tambah, tampil, edit, hapus, tampilan 375px dan 1200px. Rekam video demo maksimal 3 menit dan screenshot nyata.

## Komponen

`ProductForm`, `ProductList`, `Summary`, dan root `App`; fetch API pada `src/api.js`. Tidak ada data dummy yang ditampilkan sebagai data server.

**Catatan:** UI tanpa backend akan menampilkan pesan koneksi gagal, bukan hasil palsu.
