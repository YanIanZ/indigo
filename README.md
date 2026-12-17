# Indigo

Kerangka tugas besar Algoritma Pemrograman dengan Java. Indigo adalah aplikasi kasir layanan internet berbasis terminal.

## Menjalankan

Dari folder repo, gunakan JDK 17 atau lebih baru:

```sh
javac -d out src/*.java
java -cp out Indigo
```

## Struktur

| File | Bagian |
| --- | --- |
| `src/Indigo.java` | Titik masuk program dan menu awal |
| `src/PaketInternet.java` | Katalog paket internet |
| `src/Pelanggan.java` | Data pelanggan |
| `src/Pembayaran.java` | Tagihan dan pembayaran |
| `src/Laporan.java` | Struk, riwayat, dan laporan |

Menu awal bisa dijalankan. Login dan fitur lainnya masih berupa kerangka.
