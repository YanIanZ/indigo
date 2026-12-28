class Pelanggan {
    // Hint:
    // 1. Simpan ID, nama, alamat, kode paket saat ini, kode rencana bulan depan,
    // tagihan berjalan, status aktif, dan status lunas pada array sejajar.
    // 2. Mulai dari int cariPelanggan(String id). Kembalikan indeks atau -1.
    // Saat daftar, cek ID unik dan cari paket aktif lewat PaketInternet.
    // 3. Salin harga paket menjadi tagihan berjalan. Isi kedua kode paket
    // dengan kode yang sama. Pelanggan baru aktif dan belum lunas.
    // 4. Saat upgrade, pastikan paket tujuan aktif dan lebih cepat dari paket
    // saat ini. Ubah hanya kode rencana bulan depan.
    // 5. Saat pelanggan lunas dinonaktifkan, pertahankan ID dan riwayatnya.
    private final String[] id = new String[50];
    private final String[] nama = new String[50];
    private final String[] alamat = new String[50];
    private final String[] kodePaketSaatIni = new String[50];
    private final String[] kodePaketBulanDepan = new String[50];
    private final int[] tagihanBerjalan = new int[50];
    private final boolean[] aktif = new boolean[50];
    private final boolean[] lunas = new boolean[50];
    private int jumlah = 0;

    int cariPelanggan(String idCari) {
        if (idCari == null) {
            return -1;
        }

        String idBersih = idCari.trim();
        for (int i = 0; i < jumlah; i++) {
            if (id[i].equals(idBersih)) {
                return i;
            }
        }

        return -1;
    }

    boolean daftarkanPelanggan(String idBaru, String namaBaru, String alamatBaru, String kodePaket,
            PaketInternet katalog) {
        if (jumlah == id.length) {
            System.out.println("Slot pelanggan penuh.");
            return false;
        }

        if (idBaru == null || idBaru.isBlank() || namaBaru == null || namaBaru.isBlank() || alamatBaru == null
                || alamatBaru.isBlank() || kodePaket == null || kodePaket.isBlank()) {
            System.out.println("Data pelanggan tidak boleh kosong.");
            return false;
        }

        String idBersih = idBaru.trim();
        String namaBersih = namaBaru.trim();
        String alamatBersih = alamatBaru.trim();
        String kodePaketBersih = kodePaket.trim();

        if (cariPelanggan(idBersih) != -1) {
            System.out.println("ID pelanggan sudah digunakan.");
            return false;
        }

        int indeksPaket = katalog.cariPaket(kodePaketBersih);
        if (indeksPaket == -1 || !katalog.isAktif(indeksPaket)) {
            System.out.println("Paket tidak ditemukan atau sedang nonaktif.");
            return false;
        }

        id[jumlah] = idBersih;
        nama[jumlah] = namaBersih;
        alamat[jumlah] = alamatBersih;
        kodePaketSaatIni[jumlah] = kodePaketBersih;
        kodePaketBulanDepan[jumlah] = kodePaketBersih;
        tagihanBerjalan[jumlah] = katalog.getHarga(indeksPaket);
        aktif[jumlah] = true;
        lunas[jumlah] = false;
        katalog.ambilPaket(kodePaketBersih, false);
        katalog.ambilPaket(kodePaketBersih, true);
        jumlah++;
        return true;
    }

    void tampilkanDaftarPelanggan() {
        if (jumlah == 0) {
            System.out.println("Belum ada pelanggan terdaftar.");
            return;
        }

        System.out.printf("%-6s %-16s %-18s %-10s %-12s %-10s %-10s %s%n", "ID", "Nama", "Alamat", "Paket",
                "Bulan Depan", "Tagihan", "Status", "Bayar");
        for (int i = 0; i < jumlah; i++) {
            String statusAktif = aktif[i] ? "Aktif" : "Nonaktif";
            String statusBayar = lunas[i] ? "Lunas" : "Belum Lunas";
            System.out.printf("%-6s %-16s %-18s %-10s %-12s %-10d %-10s %s%n", id[i], nama[i], alamat[i],
                    kodePaketSaatIni[i], kodePaketBulanDepan[i], tagihanBerjalan[i], statusAktif, statusBayar);
        }
    }

    boolean ajukanUpgrade(String idCari, String kodePaketBaru, PaketInternet katalog) {
        if (idCari == null || kodePaketBaru == null || kodePaketBaru.isBlank()) {
            System.out.println("Data upgrade tidak boleh kosong.");
            return false;
        }

        int i = cariPelanggan(idCari);
        if (i == -1) {
            System.out.println("Pelanggan tidak ditemukan.");
            return false;
        }
        if (!aktif[i]) {
            System.out.println("Pelanggan sudah nonaktif.");
            return false;
        }

        String kodeBaruBersih = kodePaketBaru.trim();
        int indeksSaatIni = katalog.cariPaket(kodePaketSaatIni[i]);
        int indeksBaru = katalog.cariPaket(kodeBaruBersih);
        if (indeksSaatIni == -1 || indeksBaru == -1 || !katalog.isAktif(indeksBaru)) {
            System.out.println("Paket tujuan tidak ditemukan atau sedang nonaktif.");
            return false;
        }
        if (katalog.getKecepatan(indeksBaru) <= katalog.getKecepatan(indeksSaatIni)) {
            System.out.println("Upgrade ditolak: kecepatan paket baru harus lebih tinggi.");
            return false;
        }

        if (!kodePaketBulanDepan[i].equalsIgnoreCase(kodeBaruBersih)) {
            katalog.lepasPaket(kodePaketBulanDepan[i], true);
            katalog.ambilPaket(kodeBaruBersih, true);
            kodePaketBulanDepan[i] = kodeBaruBersih;
        }

        return true;
    }

    boolean nonaktifkanPelanggan(String idCari, PaketInternet katalog) {
        int i = cariPelanggan(idCari);
        if (i == -1) {
            System.out.println("Pelanggan tidak ditemukan.");
            return false;
        }
        if (!aktif[i]) {
            System.out.println("Pelanggan sudah nonaktif.");
            return false;
        }
        if (!lunas[i]) {
            System.out.println("Ditolak: tagihan pelanggan belum lunas.");
            return false;
        }

        katalog.lepasPaket(kodePaketSaatIni[i], false);
        katalog.lepasPaket(kodePaketBulanDepan[i], true);
        aktif[i] = false;
        return true;
    }

    boolean paketMasihDipakai(String kodePaket) {
        if (kodePaket == null) {
            return false;
        }
        String kodeCari = kodePaket.trim();
        for (int i = 0; i < jumlah; i++) {
            if (aktif[i] && (kodePaketSaatIni[i].equalsIgnoreCase(kodeCari)
                    || kodePaketBulanDepan[i].equalsIgnoreCase(kodeCari))) {
                return true;
            }
        }
        return false;
    }
}
