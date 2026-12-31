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
    private static final int MAKS = 10;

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

    // Tambah paket: admin ngisi manual
    void tambahPaket(Scanner scanner) {
        if (jumlah == MAKS) {
            System.out.println("Slot paket penuh.");
            return;
        }
        String kodeBaru = bacaTeks(scanner, "Kode paket (contoh P06): ");
        String namaBaru = bacaTeks(scanner, "Nama paket: ");
        int mbps = bacaAngka(scanner, "Kecepatan (Mbps): ");
        int hargaBaru = bacaAngka(scanner, "Harga per bulan: ");
        if (tambahPaket(kodeBaru, namaBaru, mbps, hargaBaru)) {
            System.out.println("Paket berhasil ditambahkan.");
        }
    }

    boolean tambahPaket(String kodeBaru, String namaBaru, int mbps, int hargaBaru) {
        if (jumlah == MAKS) {
            System.out.println("Slot paket penuh.");
            return false;
        }
        kodeBaru = kodeBaru.trim().toUpperCase();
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
                cetakPaket(i);
                ada = true;
            }
        }
        if (!ada) System.out.println("(kosong)");
    }

    // Katalog terurut selection sort
    void tampilkanKatalogUrut(Scanner scanner) {
        int pilihan = bacaAngka(scanner, "Urutkan: 1. Harga  2. Kecepatan : ");
        if (pilihan != 1 && pilihan != 2) {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }
        int[] urutan = new int[jumlah];
        for (int i = 0; i < jumlah; i++) {
            urutan[i] = i;
        }
        for (int i = 0; i < jumlah - 1; i++) {
            int min = i;
            for (int j = i + 1; j < jumlah; j++) {
                if (nilaiUrut(urutan[j], pilihan) < nilaiUrut(urutan[min], pilihan)) {
                    min = j;
                }
            }
            int sementara = urutan[i];
            urutan[i] = urutan[min];
            urutan[min] = sementara;
        }
        for (int i = 0; i < jumlah; i++) {
            cetakPaket(urutan[i]);
            if (!aktif[urutan[i]]) {
                System.out.println("   (tidak tersedia)");
            }
        }
    }

    private int nilaiUrut(int i, int pilihan) {
        if (pilihan == 1) {
            return harga[i];
        }
        return kecepatan[i];
    }

    private void cetakPaket(int i) {
        System.out.println(kode[i] + " | " + nama[i] + " | " + kecepatan[i]
                + " Mbps | Rp" + harga[i] + " | pemakai: " + pemakaiSekarang[i]
                + " (bulan depan: " + pemakaiBulanDepan[i] + ")");
    }

    // Ubah paket
    void ubahPaket(Scanner scanner) {
        String kodeCari = bacaTeks(scanner, "Kode paket: ");
        int i = cariPaket(kodeCari);
        if (i == -1) {
            System.out.println("Paket tidak ditemukan.");
            return;
        }
        if (!aktif[i]) {
            System.out.println("Paket sudah nonaktif.");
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
        if (!aktif[i]) {
            System.out.println("Paket sudah nonaktif.");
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
        int i = cariPaket(kodeCari);
        if (i == -1) {
            System.out.println("Paket tidak ditemukan.");
        } else if (!aktif[i]) {
            System.out.println("Paket sudah nonaktif.");
        } else if (masihDipakai(i) || pelanggan.paketMasihDipakai(kode[i])) {
            System.out.println("Paket masih dipakai (bulan ini atau bulan depan), tidak bisa dinonaktifkan.");
        } else {
            aktif[i] = false;
            System.out.println("Paket dinonaktifkan.");
        }
    }

    // Pemakaian paket (dipanggil dari Pelanggan)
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
        int[] pemakai = pemakaiSekarang;
        if (bulanDepan) {
            pemakai = pemakaiBulanDepan;
        }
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
        if (namaBaru.isBlank()) {
            System.out.println("Nama paket tidak boleh kosong.");
            return false;
        }
        if (mbps <= 0) {
            System.out.println("Kecepatan harus lebih dari 0 Mbps.");
            return false;
        }
        if (hargaBaru < 1000 || hargaBaru > 1000000 || hargaBaru % 100 != 0) {
            System.out.println("Harga harus Rp1.000 - Rp1.000.000 dan kelipatan 100.");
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
            String teks = bacaTeks(scanner, label);
            if (angkaSemua(teks)) {
                return Integer.parseInt(teks);
            }
            System.out.println("Input harus berupa angka (maksimal 9 digit)!");
        }
    }

    // true jika isinya hanya angka, maksimal 9 digit agar muat di int
    private boolean angkaSemua(String teks) {
        if (teks.isEmpty() || teks.length() > 9) {
            return false;
        }
        for (int i = 0; i < teks.length(); i++) {
            if (!Character.isDigit(teks.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}