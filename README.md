# Indigo

Kerangka tugas besar Algoritma Pemrograman dengan Java. Indigo adalah aplikasi kasir layanan internet berbasis terminal. Halo Ganteng Welcome!

## Menjalankan

Dari folder repo, gunakan JDK 17 atau lebih baru:

```sh
javac -d out src/*.java
java -cp out Indigo
```

## Struktur

| File | Bagian |
| --- | --- |
| [Indigo.java](src/Indigo.java) | Titik masuk program dan menu awal |
| [PaketInternet.java](src/PaketInternet.java) | Katalog paket internet |
| [Pelanggan.java](src/Pelanggan.java) | Data pelanggan |
| [Pembayaran.java](src/Pembayaran.java) | Tagihan dan pembayaran |
| [Laporan.java](src/Laporan.java) | Struk, riwayat, dan laporan |

Menu awal bisa dijalankan. Login dan fitur lainnya masih berupa kerangka.

## Cara mengembangkan kerangka

1. Buka file bagianmu dan ikuti komentar `Hint`. Jalankan menu awal dengan perintah di atas. Gunakan `0` untuk keluar.
2. Mulai dari fungsi kecil. Contohnya, buat `cariPaket(String kode)` di `PaketInternet`. Jika `PK01` berada di slot pertama, hasilnya `0`. Jika kode tidak ada, hasilnya `-1`. Periksa hasil sebelum membacanya sebagai indeks array.
3. Di `Indigo`, siapkan satu objek tiap class fitur sebelum perulangan menu. Gunakan objek yang sama saat mendaftarkan pelanggan, memproses pembayaran, dan membaca laporan agar semuanya memakai data satu sesi.
4. Sambungkan fitur lewat `switch-case`. Admin mengelola paket dan membaca laporan. Kasir mendaftarkan pelanggan, menjadwalkan upgrade, serta memproses tagihan dan riwayat. Masukkan dependensi sebagai parameter method bila fitur perlu membaca atau memperbarui bagian lain.
5. Setelah menyambungkan fitur, coba daftar pelanggan dengan tagihan Rp150.000. Bayar Rp100.000 dan pastikan status tetap belum lunas. Bayar Rp200.000 dan pastikan struk menunjukkan kembalian Rp50.000. Coba bayar ulang dan pastikan riwayat hanya berisi satu transaksi.
