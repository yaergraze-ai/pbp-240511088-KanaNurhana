# Dokumentasi REST API — Inventaris PBP

**Backend:** `../lpk-4b - Integrasi API dengan MongoDB Atlas` · default `http://localhost:3000` · format JSON UTF-8.

| Method | Endpoint | Deskripsi | Body contoh |
|---|---|---|---|
| GET | `/api/items` | Baca seluruh barang | — |
| GET | `/api/items/:id` | Baca satu barang Mongo ObjectId | — |
| POST | `/api/items` | Tambah barang | `{"nama":"Mouse","harga":150000,"kategori":"elektronik"}` |
| PUT | `/api/items/:id` | Ubah satu/sejumlah field | `{"harga":130000}` |
| DELETE | `/api/items/:id` | Hapus satu barang | — |

Contoh respons GET:

```json
{"sukses":true,"jumlah":1,"data":[{"_id":"<ObjectId>","nama":"Mouse","harga":150000,"kategori":"elektronik","createdAt":"<ISO8601>","updatedAt":"<ISO8601>"}]}
```

Contoh respons `201 Created`:

```json
{"sukses":true,"data":{"_id":"<ObjectId>","nama":"Mouse","harga":150000,"kategori":"elektronik"}}
```

Contoh `400`: `{"sukses":false,"pesan":"ID tidak valid"}`. Contoh `404`: `{"sukses":false,"pesan":"Item tidak ditemukan"}`. Contoh `500`: kegagalan database/server. Kredensial dan error stack **tidak** dipaparkan oleh endpoint.

**Pengujian:** gunakan Postman untuk 5 method, screenshot tiap response setelah server benar-benar dijalankan. JSON di atas merupakan **contoh format**, bukan hasil percobaan nyata.
