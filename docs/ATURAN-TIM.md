# Aturan tim dan GitHub Indigo

Tim terdiri dari **lima anggota**. Masing-masing memegang satu paket utama, memiliki bagian kode sendiri, dan ikut review satu paket lain.

## Pilihan paket

| Paket | Cocok untuk anggota yang nyaman dengan | Tanggung jawab utama | Perkiraan |
| --- | --- | --- | --- |
| A | `switch-case`, perulangan, dan alur program | Menu awal, login, hak akses, validasi input bersama, sambungan menu | 8 poin |
| B | Array dan pencarian indeks | Katalog dan array paket, tambah/ubah/nonaktifkan, pemeriksaan pemakaian bersama C | 8 poin |
| C | Fungsi, prosedur, array, dan pencarian data | Daftar, pencarian, perubahan biodata, upgrade, dan penonaktifan pelanggan | 9 poin |
| D | `if–else`, validasi, dan hitungan | Pembayaran, kembalian, perkiraan denda dan periode. Integrasi pencatatan bersama E | 8 poin |
| E | Perulangan, penyaringan, dan penjumlahan | Array transaksi, struk, riwayat per ID, dan laporan Admin | 8 poin |

Poin adalah perkiraan beban kerja. Jika C lebih berat setelah sesi pertama, sepakati pengalihan bagian kecil seperti tampilan daftar pelanggan.

## Permintaan dan persetujuan

1. Setiap anggota mengomentari issue paket pilihannya dengan format di bawah. Anggota boleh memilih berdasarkan materi yang sudah dikuasai atau yang ingin dipelajari.
2. Jika dua orang memilih paket yang sama, bahas minat, waktu, dan pilihan cadangan. Tentukan satu pemilik utama untuk tiap paket dan catat bantuan yang disepakati.
3. Setelah tabel terisi, kelima anggota menyatakan persetujuan di issue **Kesepakatan tim**. Catat nama atau akun GitHub, lalu beri tanda setuju beserta tanggal atau tautan komentar.
4. Pengelola repo mengundang anggota melalui menu Collaborators setelah akun diberikan. Setelah undangan diterima dan pembagian disepakati, pasang assignee pada lima issue paket. Jika pembagian berubah, perbarui issue dan tabel serta minta persetujuan anggota yang terdampak.

```text
Nama dan akun GitHub:
Materi yang paling dikuasai:
Paket pilihan utama dan alasan:
Paket cadangan:
Bagian yang perlu dibantu:
Waktu yang tersedia:
```

| Paket | Nama dan @GitHub | Kemampuan atau minat | Bantuan yang disepakati | Persetujuan |
| --- | --- | --- | --- | --- |
| A | | | | Menunggu |
| B | | | | Menunggu |
| C | | | | Menunggu |
| D | | | | Menunggu |
| E | | | | Menunggu |

## Alur kerja di GitHub

1. Mulai dari `main` terbaru dan buat branch sesuai paket, misalnya `fitur/b-katalog`.
2. Kerjakan di file paket dan buat commit kecil dengan pesan yang menjelaskan perubahan, misalnya `Tambah validasi kode paket`. Gunakan data dan akun latihan.
3. Push branch lalu buka pull request (PR) ke `main`. Tautkan issue, jelaskan perubahan, dan sertakan hasil percobaan yang dapat diulang. Hindari push langsung ke `main` selama kerja tim.
4. Satu anggota lain mereview setiap PR. Cocokkan sambungan A–B (menu), B–C (pemakaian paket), C–D (tagihan), D–E (catat sebelum lunas), dan E–A (riwayat/laporan).
5. Merge sesudah review serta uji berhasil. Urutan integrasi yang disarankan adalah menu dan kontrak data → paket → pelanggan → pembayaran bersama pencatat transaksi → struk, riwayat dan laporan. Sebelum demo bersama, jalankan skenario lengkap dari [ALUR.md](ALUR.md).

Paket selesai ketika kode dapat dikompilasi, masukan valid dan salah sudah dicoba, sambungan bekerja, dan pemiliknya bisa mendemokan bagian tersebut.
