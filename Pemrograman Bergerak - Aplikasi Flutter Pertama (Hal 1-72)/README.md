# Pemrograman Bergerak - Aplikasi Flutter Pertama (Modul Halaman 1-72)

**Nama:** Kana Nurhana  
**NIM:** 240511088  
**Kelas:** TI24D  
**Dosen Pengampu:** Sugiyanto (NIDN 0404067905)  
**Target Eksekusi:** Google Chrome (Flutter Web, tanpa Android Studio)  
**Cakupan Modul:** Halaman 1 sampai halaman 72 (*Menampilkan Detail Produk saat ListView diklik*)

## Struktur Folder

- `aplikasi_flutter_pertamaku/` - proyek Flutter bersih (siap dijalankan dengan `flutter pub get` dan `flutter run -d chrome`):
  - `lib/main.dart` - titik awal aplikasi (`MyApp`) menampilkan `ProdukPage()`
  - `lib/hello_world.dart` - widget `HelloWorld` (`StatelessWidget`)
  - `lib/column_widget.dart` - widget `ColumnWidget` (*Kolom 1* sampai *Kolom 4*)
  - `lib/row_widget.dart` - widget `RowWidget` (*Row 1* sampai *Row 4*)
  - `lib/ui/produk_form.dart` - halaman `ProdukForm` dengan pemisahan fungsi dan `TextEditingController`
  - `lib/ui/produk_detail.dart` - halaman `ProdukDetail` penerima parameter produk
  - `lib/ui/produk_page.dart` - halaman `ProdukPage` (`ListView`, route ikon `+` ke `ProdukForm`, dan class `ItemProduk`)
- `screenshots/` - 27 tangkapan layar asli tampilan laptop lengkap dengan anotasi kotak penanda, panah, dan nomor langkah (`01_download_git.png` sampai `v2_25_chrome_detail_from_list.png`).
- `Laporan_Praktikum_Pemrograman_Bergerak_Hal1-72_KanaNurhana_240511088.pdf` - disimpan lokal sesuai aturan `.gitignore` repositori.

## Cara Menjalankan Proyek (Tanpa Android Studio)

```powershell
cd aplikasi_flutter_pertamaku
flutter config --enable-web
flutter pub get
flutter run -d chrome
```

Untuk menjalankan pengujian widget dan build web:

```powershell
flutter test
flutter build web
```
