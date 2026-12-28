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
    private static final int MAKS = 50;

    // Daftar paket bawaan
    private static final String[] OPSI_NAMA = {"Hemat", "Keluarga", "Streaming", "Gamer", "Bisnis"};
    private static final int[] OPSI_MBPS = {10, 20, 30, 50, 100};
    private static final int[] OPSI_HARGA = {150000, 220000, 280000, 380000, 650000};

    // Indeks yang sama pada semua array mewakili satu paket
    private final String[] kode = new String[MAKS];
    private final String[] nama = new String[MAKS];
    private final int[] kecepatan = new int[MAKS];        // Mbps
    private final int[] harga = new int[MAKS];            // Rp per bulan
    private final boolean[] aktif = new boolean[MAKS];
    private final int[] pemakaiSekarang = new int[MAKS];
    private final int[] pemakaiBulanDepan = new int[MAKS];
    private int jumlah = 0;

    // Katalog langsung terisi saat program dijalankan (P01 - P05)
    PaketInternet() {
        for (int i = 0; i < OPSI_NAMA.length; i++) {
            tambahPaket("P0" + (i + 1), OPSI_NAMA[i], OPSI_MBPS[i], OPSI_HARGA[i]);
        }
    }

    // Pencarian
    int cariPaket(String kodeCari) {
        for (int i = 0; i < jumlah; i++) {
            if (kode[i].equalsIgnoreCase(kodeCari)) {
                return i;
            }
        }
        return -1;
    }

    // Tambah paket
    void tambahPaket(Scanner scanner) {
        System.out.println("\n-- Pilihan Paket Internet WiFi --");
        for (int i = 0; i < OPSI_NAMA.length; i++) {
            System.out.println((i + 1) + ". " + OPSI_NAMA[i] + " | "
                    + OPSI_MBPS[i] + " Mbps | Rp" + OPSI_HARGA[i] + "/bulan");
        }
        int pilihan = bacaAngka(scanner, "Pilih paket (1-5, 0 = batal): ");
        if (pilihan == 0) return;
        if (pilihan < 1 || pilihan > OPSI_NAMA.length) {
            System.out.println("Pilihan tidak ada.");
            return;
        }
        int p = pilihan - 1;
        String kodeBaru = bacaTeks(scanner, "Kode paket baru (contoh P06): ");
        if (tambahPaket(kodeBaru, OPSI_NAMA[p], OPSI_MBPS[p], OPSI_HARGA[p])) {
            System.out.println("Paket berhasil ditambahkan.");
        }
    }

    // Di PaketInternet.java
    boolean nonaktifkanPaket(String kodeCari, Pelanggan pelanggan) {
    int i = cariPaket(kodeCari);
    if (i == -1) {
        System.out.println("Paket tidak ditemukan.");
        return false;
    }
    if (!aktif[i]) {
        System.out.println("Paket sudah nonaktif.");
        return false;
    }
    if (masihDipakai(i) || (pelanggan != null && pelanggan.paketMasihDipakai(kode[i]))) {
        System.out.println("Paket masih dipakai pelanggan, tidak bisa dinonaktifkan.");
        return false;
    }
    aktif[i] = false;
    return true;
}

    boolean tambahPaket(String kodeBaru, String namaBaru, int mbps, int hargaBaru) {
        if (jumlah == MAKS) {
            System.out.println("Slot paket penuh.");
            return false;
        }
        if (kodeBaru.isBlank() || cariPaket(kodeBaru) != -1) {
            System.out.println("Kode paket tidak boleh kosong atau sudah ada.");
            return false;
        }
        if (!dataValid(namaBaru, mbps, hargaBaru)) return false;

        kode[jumlah] = kodeBaru;
        nama[jumlah] = namaBaru;
        kecepatan[jumlah] = mbps;
        harga[jumlah] = hargaBaru;
        aktif[jumlah] = true;
        jumlah++;
        return true;
    }

    // Katalog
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
                System.out.println(kode[i] + " | " + nama[i] + " | " + kecepatan[i]
                        + " Mbps | Rp" + harga[i] + " | pemakai: " + pemakaiSekarang[i]
                        + " (bulan depan: " + pemakaiBulanDepan[i] + ")");
                ada = true;
            }
        }
        if (!ada) System.out.println("(kosong)");
    }

    // Ubah paket
    void ubahPaket(Scanner scanner) {
        String kodeCari = bacaTeks(scanner, "Kode paket: ");
        if (cariPaket(kodeCari) == -1) {
            System.out.println("Paket tidak ditemukan.");
            return;
        }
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
        if (!dataValid(namaBaru, mbps, hargaBaru)) return false;

        nama[i] = namaBaru;
        kecepatan[i] = mbps;
        harga[i] = hargaBaru;
        return true;
    }

    // Cancel paket
    void nonaktifkanPaket(Scanner scanner, Pelanggan pelanggan) {
        String kodeCari = bacaTeks(scanner, "Kode paket: ");
        if (nonaktifkanPaket(kodeCari)) {
            System.out.println("Paket dinonaktifkan.");
        }
    }

    boolean nonaktifkanPaket(String kodeCari) {
        int i = cariPaket(kodeCari);
        if (i == -1) {
            System.out.println("Paket tidak ditemukan.");
            return false;
        }
        if (!aktif[i]) {
            System.out.println("Paket sudah nonaktif.");
            return false;
        }
        if (masihDipakai(i)) {
            System.out.println("Paket masih dipakai (bulan ini atau bulan depan), tidak bisa dinonaktifkan.");
            return false;
        }
        aktif[i] = false;
        return true;
    }

    // Pemakaian paket 
    boolean masihDipakai(int i) {
        return pemakaiSekarang[i] > 0 || pemakaiBulanDepan[i] > 0;
    }

    boolean ambilPaket(String kodeCari, boolean bulanDepan) {
        int i = cariPaket(kodeCari);
        if (i == -1 || !aktif[i]) {
            System.out.println("Paket tidak ditemukan atau tidak tersedia.");
            return false;
        }
        if (bulanDepan) pemakaiBulanDepan[i]++;
        else pemakaiSekarang[i]++;
        return true;
    }

    boolean lepasPaket(String kodeCari, boolean bulanDepan) {
        int i = cariPaket(kodeCari);
        if (i == -1) {
            System.out.println("Paket tidak ditemukan.");
            return false;
        }
        int[] pemakai = bulanDepan ? pemakaiBulanDepan : pemakaiSekarang;
        if (pemakai[i] == 0) {
            System.out.println("Tidak ada pemakai pada periode itu.");
            return false;
        }
        pemakai[i]--;
        return true;
    }

    boolean isAktif(int i) {
        return i >= 0 && i < jumlah && aktif[i];
    }

    int getHarga(int i) {
        return harga[i];
    }

    int getKecepatan(int i) {
        return kecepatan[i];
    }

    private boolean dataValid(String namaBaru, int mbps, int hargaBaru) {
        if (namaBaru.isBlank() || mbps <= 0 || hargaBaru <= 0) {
            System.out.println("Data paket tidak valid (nama, kecepatan, atau harga).");
            return false;
        }
        return true;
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