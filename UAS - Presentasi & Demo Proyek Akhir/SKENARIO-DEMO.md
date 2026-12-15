# UAS — Skenario Presentasi & Demo Live (10 menit + 5 menit Q&A)

**Menurut modul:** UAS dilaksanakan berkelompok 3–4 mahasiswa dan ada skenario verifikasi integrasi data wajib.

## Pembagian waktu

| Menit | Penjelasan |
|---|---|
| 00:00–01:00 | Perkenalan anggota (isi nama anggota asli), latar belakang masalah pencatatan inventaris |
| 01:00–03:00 | Desain tiga lapisan: React/Android → Express REST → MongoDB Atlas; fungsi CRUD |
| 03:00–07:00 | Demo: buka web & Android; tambah barang di Android; refresh web, lihat barang muncul; hapus di web; refresh Android, barang hilang |
| 07:00–09:00 | Error handling, UI responsif, kendala CORS/Atlas dan pembelajaran |
| 09:00–10:00 | Penutup dan hasil yang sudah benar-benar teruji |
| 10:00–15:00 | Sesi tanya jawab dosen |

## Skenario wajib UAS (jangan hanya menampilkan screenshot)

1. Buka web & mobile bersamaan.
2. Tambah data di mobile.
3. Refresh di web → data baru muncul.
4. Hapus data di web.
5. Refresh di mobile → data terhapus.

## Pertanyaan dosen yang mungkin muncul

**Mengapa MongoDB?** Fleksibel menyimpan dokumen entitas item, mudah dipakai melalui Mongoose; digunakan karena ketentuan modul.

**Mengapa web dan Android bisa sinkron?** Keduanya berbicara ke API yang sama; database MongoDB adalah satu sumber kebenaran. Karena tidak memakai WebSocket, pembaruan baru terlihat sesudah refresh.

**Mengapa tidak memakai database Room untuk UAS?** Room menyimpan catatan lokal pada Android LKP 6C; UAS perlu sinkronisasi antarplatform melalui server MongoDB.

**Apa fungsi Retrofit?** Mengubah deklarasi endpoint Kotlin menjadi request HTTP dan mengubah JSON respons ke data class.

**Bagaimana keamanan?** `.env` tidak diunggah; HTTPS untuk produksi; pembatasan origin CORS, input validation, akun Atlas dengan hak minimal. Belum ada login: sistem ini demo/edukasi, tidak boleh dipakai sebagai inventaris sensitif publik tanpa autentikasi/otorisasi.

**Apa keterbatasan proyek?** Untuk produksi perlu auth, otorisasi, audit log, retry, testing yang lebih luas, dan proteksi akses tulis API.
