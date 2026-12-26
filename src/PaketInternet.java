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

        // Tambah paket internet baru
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
}