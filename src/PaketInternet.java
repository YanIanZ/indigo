import java.util.Scanner;

class PaketInternet {
    // Hint:
    // 1. Siapkan array kode, nama, kecepatan, harga, dan status aktif.
    //    Indeks yang sama pada semua array mewakili satu paket.
    // 2. Mulai dari int cariPaket(String kode). Gunakan for sampai jumlah data
    //    terisi, bandingkan kode dengan .equals(), lalu kembalikan indeks atau -1.
    // 3. Sebelum menambah, cek slot tersedia, kode unik, dan harga valid.
    //    Isi semua data pada indeks baru sebelum menambah penghitung.
    // 4. Untuk menonaktifkan paket, tanyakan ke Pelanggan apakah paket
    //    masih dipakai pelanggan aktif sekarang atau pada rencana bulan depan.
    private final String[] kode = new String[50];
    private final String[] nama = new String[50];
    private final int[] kecepatan = new int[50];   // Mbps
    private final int[] harga = new int[50];       // Rp per bulan
    private final boolean[] aktif = new boolean[50];
    private int jumlah = 0;

    int cariPaket(String kodeCari) {
        for (int i = 0; i < jumlah; i++) {
            if (kode[i].equals(kodeCari)) {
                return i;
            }
        }
        return -1;
    }

    void tambahPaket(Scanner scanner) {
        String kodeBaru = bacaTeks(scanner, "Kode: ");
        String namaBaru = bacaTeks(scanner, "Nama: ");
        int mbps = bacaAngka(scanner, "Kecepatan (Mbps): ");
        int hargaBaru = bacaAngka(scanner, "Harga: ");
        if (tambahPaket(kodeBaru, namaBaru, mbps, hargaBaru)) {
            System.out.println("Paket berhasil ditambahkan.");
        }
    }

    boolean tambahPaket(String kodeBaru, String namaBaru, int mbps, int hargaBaru) {
        if (jumlah == kode.length) {
            System.out.println("Slot paket penuh.");
            return false;
        }
        if (kodeBaru.isBlank() || cariPaket(kodeBaru) != -1) {
            System.out.println("Kode paket tidak boleh kosong atau sudah ada.");
            return false;
        }
        if (namaBaru.isBlank() || mbps <= 0 || hargaBaru <= 0) {
            System.out.println("Data paket tidak valid (nama, kecepatan, atau harga).");
            return false;
        }

        kode[jumlah] = kodeBaru;
        nama[jumlah] = namaBaru;
        kecepatan[jumlah] = mbps;
        harga[jumlah] = hargaBaru;
        aktif[jumlah] = true;
        jumlah++;
        return true;
    }

    void tampilkanKatalog() {
        System.out.println("\n-- Paket Tersedia --");
        tampilkanStatus(true);
        System.out.println("\n-- Paket Tidak Tersedia --");
        tampilkanStatus(false);
    }

    private void tampilkanStatus(boolean status) {
        boolean ada = false;
        for (int i = 0; i < jumlah; i++) {
            if (aktif[i] == status) {
                System.out.println(kode[i] + " | " + nama[i] + " | "
                        + kecepatan[i] + " Mbps | Rp" + harga[i]);
                ada = true;
            }
        }
        if (!ada) System.out.println("(kosong)");
    }

    void ubahPaket(Scanner scanner) {
        String kodeCari = bacaTeks(scanner, "Kode paket: ");
        String namaBaru = bacaTeks(scanner, "Nama baru: ");
        int mbps = bacaAngka(scanner, "Kecepatan baru (Mbps): ");
        int hargaBaru = bacaAngka(scanner, "Harga baru: ");
        if (ubahPaket(kodeCari, namaBaru, mbps, hargaBaru)) {
            System.out.println("Paket berhasil diubah.");
        }
    }

    boolean ubahPaket(String kodeCari, String namaBaru, int mbps, int hargaBaru) {
        int i = cariPaket(kodeCari);
        if (i == -1) {
            System.out.println("Paket tidak ditemukan.");
            return false;
        }
        if (namaBaru.isBlank() || mbps <= 0 || hargaBaru <= 0) {
            System.out.println("Data paket tidak valid (nama, kecepatan, atau harga).");
            return false;
        }

        nama[i] = namaBaru;
        kecepatan[i] = mbps;
        harga[i] = hargaBaru;
        return true;
    }

    void nonaktifkanPaket(Scanner scanner) {
        String kodeCari = bacaTeks(scanner, "Kode paket: ");
        // SEMENTARA: nanti diganti pengecekan dari class Pelanggan
        String jawab = bacaTeks(scanner, "Masih dipakai pelanggan, sekarang/bulan depan? (y/n): ");
        if (nonaktifkanPaket(kodeCari, !jawab.equalsIgnoreCase("n"))) {
            System.out.println("Paket dinonaktifkan.");
        }
    }

    boolean nonaktifkanPaket(String kodeCari, boolean masihDipakai) {
        int i = cariPaket(kodeCari);
        if (i == -1) {
            System.out.println("Paket tidak ditemukan.");
            return false;
        }
        if (!aktif[i]) {
            System.out.println("Paket sudah nonaktif.");
            return false;
        }
        if (masihDipakai) {
            System.out.println("Paket masih dipakai (saat ini atau untuk bulan depan), tidak bisa dinonaktifkan.");
            return false;
        }

        aktif[i] = false;
        return true;
    }

    boolean isAktif(int indeks) {
        return indeks >= 0 && indeks < jumlah && aktif[indeks];
    }

    int getHarga(int indeks) {
        return harga[indeks];
    }

    int getKecepatan(int indeks) {
        return kecepatan[indeks];
    }

    private String bacaTeks(Scanner scanner, String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    private int bacaAngka(Scanner scanner, String label) {
        while (true) {
            try {
                return Integer.parseInt(bacaTeks(scanner, label));
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }
}