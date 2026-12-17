# Alur lengkap Indigo

## 1. Masuk dan memilih menu

![Flowchart menu dan login](flowchart/01-menu.png)

1. Program menyiapkan array kosong atau data latihan, lalu menampilkan menu awal. Versi awal disarankan memuat dua paket aktif dan satu pelanggan contoh.
2. Pengguna memilih login Admin, login Kasir, atau keluar. Untuk login, program meminta username dan password akun latihan. Jika salah, pengguna kembali ke menu awal untuk mencoba lagi. Jika benar, hanya menu sesuai perannya yang dibuka.
3. Program membaca pilihan angka dan menjalankannya melalui `switch-case`. Masukan yang salah menampilkan pesan dan pengguna dapat mencoba lagi.
4. Sesudah suatu fitur dijalankan, tampilkan kembali menu peran. Logout mengembalikan pengguna ke menu awal dengan data sesi yang sama. Keluar mengakhiri sesi dan isi array kembali ke kondisi awal pada pembukaan berikutnya.

| No. | Admin | Kasir |
| --- | --- | --- |
| 1 | Lihat katalog | Lihat katalog |
| 2 | Tambah paket | Daftarkan pelanggan |
| 3 | Ubah paket | Jadwalkan upgrade |
| 4 | Nonaktifkan paket | Bayar tagihan |
| 5 | Lihat daftar pelanggan | Perkirakan tagihan bulan depan |
| 6 | Ubah nama atau alamat pelanggan | Lihat riwayat menurut ID |
| 7 | Nonaktifkan pelanggan | Logout |
| 8 | Lihat laporan | |
| 9 | Logout | |
| 0 | Keluar | Keluar |

## 2. Paket internet dan pelanggan

![Flowchart pengelolaan data](flowchart/02-data.png)

| Fitur | Langkah dan hasil |
| --- | --- |
| Lihat katalog | Telusuri array sampai jumlah entri yang terisi dan tampilkan paket aktif beserta kode, nama, kecepatan, dan harga bulanan. |
| Tambah paket | Baca kode, nama, kecepatan, dan harga. Periksa input, kode unik, dan slot tersedia. Tulis data pada indeks berikutnya, tandai aktif, lalu tambah penghitung. |
| Ubah paket | Cari kode paket aktif. Validasi nama, kecepatan, dan harga baru, lalu simpan pada indeks yang sama. Tagihan berjalan yang telah dicatat saat pendaftaran tetap memakai nilai tersimpan. |
| Nonaktifkan paket | Cari kode aktif. Periksa pelanggan aktif yang memakai kode tersebut sekarang atau merencanakannya untuk bulan depan. Jika ada, tolak. Jika bebas, ubah status paket menjadi nonaktif dan pertahankan kodenya. |
| Lihat pelanggan | Tampilkan data pelanggan yang pernah didaftarkan, termasuk status aktif dan lunas, untuk Admin. |
| Daftar pelanggan | Periksa ID belum pernah dipakai, nama dan alamat terisi, paket pilihan aktif, dan slot tersedia. Simpan ID, nama, alamat, paket saat ini, rencana paket bulan depan, dan harga tagihan berjalan. Kedua kode paket sama saat pendaftaran. Pelanggan mulai aktif dan belum lunas. |
| Ubah biodata | Cari ID pelanggan aktif, validasi nama dan alamat, lalu simpan biodata pada indeks yang sama. |
| Upgrade | Cari pelanggan aktif dan paket tujuan aktif. Kecepatan tujuan harus lebih tinggi dari paket saat ini. Jika lolos, simpan kode tujuan sebagai rencana bulan depan. Paket bulan ini dan tagihan berjalan tetap. |
| Nonaktifkan pelanggan | Cari pelanggan aktif. Jika tagihan lunas, ubah status menjadi nonaktif. Pertahankan ID dan riwayat. Jika tagihan belum lunas, tampilkan alasan penolakan. |

Kode dan ID tetap unik selama sesi. Entri nonaktif tetap menggunakan slotnya. Kapasitas awal 10 paket, 30 pelanggan, dan 100 transaksi. Harga paket Rp1.000–Rp1.000.000 dalam kelipatan Rp100. Kecepatan dalam Mbps harus lebih dari nol. Gunakan satu `Scanner`, `int` untuk angka, `String` untuk teks dan status, serta penghitung untuk jumlah elemen terisi.

## 3. Pembayaran, perkiraan, dan laporan

![Flowchart pembayaran](flowchart/03-bayar.png)

1. Kasir memasukkan ID pelanggan. Tolak jika ID tidak ditemukan, pelanggan nonaktif, atau tagihan periode ini sudah lunas.
2. Tampilkan tagihan berjalan dan minta uang bayar berupa angka bulat positif, maksimal Rp5.000.000. Jika uang kurang, tolak. Jika cukup, hitung kembalian sebagai uang bayar dikurangi tagihan.
3. Simpan salinan ID, nama, paket saat ini, periode, tagihan, uang, dan kembalian di array transaksi. Jika pencatatan gagal, tampilkan pesan dan pertahankan status belum lunas.
4. Setelah pencatatan berhasil, tandai pelanggan lunas dan tampilkan struk dari salinan transaksi. Pembayaran kedua untuk tagihan yang sama ditolak.
5. Untuk **perkiraan**, Kasir memilih ID aktif. Baca harga paket yang direncanakan untuk bulan depan. Pelanggan lunas mendapat estimasi sebesar tarif tersebut. Pelanggan belum lunas mendapat estimasi tarif bulan depan + tagihan berjalan + denda simulasi 5% dari tagihan berjalan. Desember menghasilkan Januari tahun berikutnya. Perkiraan hanya menampilkan hasil dan tidak memperbarui periode, status, atau transaksi.
6. Untuk **riwayat**, cari transaksi sukses berdasarkan ID, termasuk ID pelanggan yang sudah nonaktif. Tampilkan data yang tersimpan saat transaksi agar perubahan katalog atau biodata tidak mengubah struk lama.
7. Untuk **laporan**, Admin menghitung pelanggan aktif lunas dan belum lunas, menjumlah nilai tagihan dari transaksi sukses, serta menghitung pelanggan aktif per paket saat ini. Tampilkan semua paket yang seri pada posisi teratas. Jika tak ada pemakaian, tampilkan pesan belum ada data.

## 4. Titik penyambungan

| Paket | Kesepakatan input dan keluaran |
| --- | --- |
| A → B–E | Sediakan satu `Scanner` dan panggil method fitur dari menu. Setujui nama method sebelum mengubah `Indigo.java`. |
| B → C/D/E | Cari paket dari kode. Kembalikan indeks atau `-1`. Sediakan pembacaan harga, kecepatan, dan status. |
| C → B/D/E | Cari pelanggan dari ID. Kembalikan indeks atau `-1`. Sediakan pembacaan status, tagihan, kode paket kini/berikutnya, dan pemeriksaan pemakaian paket. |
| D → E | Kirim data transaksi. Pencatat mengembalikan indeks baru atau `-1`. D baru menandai lunas setelah mendapat indeks valid. |
| E → A | Sediakan method untuk riwayat dan laporan. Struk mengambil transaksi sesuai indeks yang dicatat. |

## 5. Skenario demo bersama

1. Admin menyiapkan PK01 seharga Rp150.000 dan PK02 dengan kecepatan lebih tinggi seharga Rp250.000. Logout.
2. Kasir mendaftarkan P001 ke PK01 dan menjadwalkan upgrade ke PK02. Tagihan berjalan Rp150.000, perkiraan bulan depan sebelum lunas Rp407.500.
3. Kasir mencoba membayar Rp100.000. Pembayaran ditolak dan riwayat tetap kosong.
4. Kasir membayar Rp200.000. Struk menunjukkan kembalian Rp50.000. Percobaan bayar ulang ditolak. Perkiraan bulan depan kini Rp250.000.
5. Kasir memeriksa satu transaksi P001, lalu logout. Admin melihat pemasukan Rp150.000 dan satu pelanggan aktif lunas.
6. Admin mencoba menonaktifkan PK02 saat masih direncanakan oleh P001. Penonaktifan ditolak. Setelah P001 dinonaktifkan karena lunas, riwayat P001 tetap tersedia.
7. Pemilik D dan E menguji pencatat dengan kapasitas yang sengaja dibuat penuh pada data uji. Percobaan bayar menghasilkan pesan gagal tanpa mengubah status pelanggan.
