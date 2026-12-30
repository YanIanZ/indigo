class Laporan {
    // Hint:
    // 1. Siapkan array transaksi. Simpan salinan ID, nama, kode paket,
    //    periode, tagihan, uang bayar, dan kembalian agar struk lama tetap akurat.
    // 2. Pencatat mengembalikan -1 jika array penuh. Jika ada ruang, isi
    //    semua kolom, tambah penghitung, lalu kembalikan indeks transaksi baru.
    // 3. Cetak struk dari indeks transaksi tersebut. Untuk riwayat, telusuri
    //    semua transaksi terisi dan tampilkan yang cocok dengan ID pelanggan.
    // 4. Hitung pemasukan dengan menjumlah tagihan transaksi yang tersimpan.
    //    Untuk rekap status, hitung pelanggan aktif yang lunas dan belum lunas.


    // Paket E: array transaksi, struk, riwayat per ID, dan laporan Admin.
    // Setiap transaksi menyimpan SALINAN data saat bayar (ID, nama, kode paket,
    // periode, tagihan, uang, kembalian). Jadi kalau harga katalog atau biodata
    // berubah nanti, struk dan riwayat lama tetap sama.

    private static final int MAX_TRANSAKSI = 100;
    // Sesuai dengan Alur.md

    private String[] idPelanggan;
    private String[] namaPelanggan;
    private String[] kodePaket;
    private String[] periode;
    private double[] tagihan;
    private double[] uangBayar;
    private double[] kembalian;
    private int jumlahTransaksi = 0;

    Laporan() {
        this(MAX_TRANSAKSI);
    }

    Laporan(int kapasitasTransaksi) {
        if (kapasitasTransaksi < 1) {
            kapasitasTransaksi = 1;
        }

        idPelanggan = new String[kapasitasTransaksi];
        namaPelanggan = new String[kapasitasTransaksi];
        kodePaket = new String[kapasitasTransaksi];
        periode = new String[kapasitasTransaksi];
        tagihan = new double[kapasitasTransaksi];
        uangBayar = new double[kapasitasTransaksi];
        kembalian = new double[kapasitasTransaksi];
    }

    // ===== Pencatat untuk Paket D =====
    // Kembalikan indeks transaksi baru, atau -1 kalau array penuh / data tidak valid.
    // D baru boleh menandai pelanggan lunas kalau hasilnya bukan -1.
    int catatTransaksi(String id, String nama, String kode, String periodeBayar, int tagihanBayar, int uang, int kembalian) {
        if (jumlahTransaksi == idPelanggan.length) {
            System.out.println("Riwayat transaksi penuh, transaksi tidak bisa dicatat.");
            return -1;
        }
        if (id == null || id.trim().isEmpty() || tagihanBayar <= 0 || uang < tagihanBayar || kembalian != uang - tagihanBayar) {
            System.out.println("Data transaksi tidak valid, transaksi tidak dicatat.");
            return -1;
        }

        idPelanggan[jumlahTransaksi] = id.trim().toUpperCase();
        namaPelanggan[jumlahTransaksi] = nama; 
        kodePaket[jumlahTransaksi] = kode;
        periode[jumlahTransaksi] = periodeBayar;
        tagihan[jumlahTransaksi] = tagihanBayar;
        uangBayar[jumlahTransaksi] = uang;
        this.kembalian[jumlahTransaksi] = kembalian;
        jumlahTransaksi++;
        return jumlahTransaksi - 1;
    }

    // ===== Cetak struk untuk Paket D =====
    void cetakStruk(int i) {
        if ( i < 0 || i >= jumlahTransaksi) {
            System.out.println("Transaksi tidak ditemukan.");
            return;
        }
        System.out.println("\n========== STRUK INDIGO ==========");
        System.out.println("No. Transaksi : " + (i + 1));
        System.out.println("ID Pelanggan  : " + idPelanggan[i]);
        System.out.println("Nama          : " + namaPelanggan[i]);
        System.out.println("Paket         : " + kodePaket[i]);
        System.out.println("Periode       : " + periode[i]);
        System.out.println("Tagihan       : " + formatRupiah(tagihan[i]));
        System.out.println("Uang Bayar    : " + formatRupiah(uangBayar[i]));
        System.out.println("Kembalian     : " + formatRupiah(kembalian[i]));
        System.out.println("==================================");
    }

    // ===== Riwayat transaksi per ID untuk Paket E =====
    void tampilkanRiwayat(String idCari) {
        if (idCari == null || idCari.trim().isEmpty()) {
            System.out.println("ID pelanggan tidak boleh kosong.");
            return;
        }
        String idBersih = idCari.trim();
        System.out.println("\n=== RIWAYAT TRANSAKSI " + idBersih.toUpperCase() + " ===");

        int ketemu = 0;
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (idPelanggan[i].equalsIgnoreCase(idBersih)) {
                ketemu++;
                System.out.println(ketemu + ". Periode " + periode[i] + " | " + namaPelanggan[i]
                        + " | " + kodePaket[i] + " | Tagihan " + formatRupiah(tagihan[i])
                        + " | Bayar " + formatRupiah(uangBayar[i])
                        + " | Kembali " + formatRupiah(kembalian[i]));
            }
        }
        if (ketemu == 0) {
            System.out.println("Belum ada transaksi untuk ID ini.");
        }
    }

    int jumlahTransaksi(String idCari) {
        int hitung = 0;
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (idCari != null && idPelanggan[i].equalsIgnoreCase(idCari.trim())) {
                hitung++;
            }
        }
        return hitung;
    }

    // ===== Laporan Admin =====
    // Pemasukan = jumlah TAGIHAN dari transaksi sukses, bukan uang yang diserahkan.
    int hitungPemasukan() {
        int total = 0;
        for (int i = 0; i < jumlahTransaksi; i++) {
            total += tagihan[i];
        }
        return total;
    }

    void tampilkanLaporan(Pelanggan pelanggan) {
        int aktifLunas = 0;
        int aktifBelumLunas = 0;

         // Kumpulkan kode paket saat ini dari pelanggan aktif beserta jumlah pemakainya.
         String[] daftarKode = new String[pelanggan.getJumlah()];
         int[] jumlahPemakai = new int[pelanggan.getJumlah()];
         int jumlahKode = 0;

         for (int i = 0; i < pelanggan.getJumlah(); i++) {
            if (!pelanggan.isAktif(i)) {
                continue;
            }
            if (pelanggan.isLunas(i)) {
                aktifLunas++;
            } else {
                aktifBelumLunas++;
            }

            String kode = pelanggan.getKodePaketSaatIni(i);
            int posisi = -1;
            for (int k = 0; k < jumlahKode; k++) {
               if (daftarKode[k].equalsIgnoreCase(kode)) {
                   posisi = k;
               }
            }
            if (posisi == -1) {
               daftarKode[jumlahKode] = kode;
               jumlahPemakai[jumlahKode] = 1;
               jumlahKode++;
            } else {
               jumlahPemakai[posisi]++;
            }
         }

        System.out.println("\n=== LAPORAN INDIGO ===");
        System.out.println("Pelanggan aktif lunas       : " + aktifLunas);
        System.out.println("Pelanggan aktif belum lunas : " + aktifBelumLunas);
        System.out.println("Jumlah transaksi sukses     : " + jumlahTransaksi);
        System.out.println("Total pemasukan             : " + formatRupiah(hitungPemasukan()));

        System.out.println("\nPelanggan aktif per paket:");
        if (jumlahKode == 0) {
            System.out.println("Belum ada data pemakaian paket.");
            return;

        }
        int terbanyak = 0;
        for (int k = 0; k < jumlahKode; k++) {
            System.out.println("- " + daftarKode[k] + " : " + jumlahPemakai[k] + " pelanggan");
            if (jumlahPemakai[k] > terbanyak) {
                terbanyak = jumlahPemakai[k];
            }
        }
        // Kalau seri, tampilkan semua paket dengan jumlah tertinggi.
        String teratas = "";
        for (int k = 0; k < jumlahKode; k++) {
            if (jumlahPemakai[k] == terbanyak) {
                if (!teratas.isEmpty()) {
                    teratas = daftarKode[k];
                } else {
                    teratas = teratas + ", " + daftarKode[k];
                }
            }
        }
        System.out.println("Paket paling banyak dipakai : " + teratas + " (" + terbanyak + " pelanggan)");

    }
    // Ubah 150000 jadi "Rp150.000".
    String formatRupiah(double angka) {
        String teks = String.valueOf(angka);
        String hasil = "";
        int hitung = 0;
        for (int i = teks.length() - 1; i >= 0; i--) {
            hasil = teks.charAt(i) + hasil;
            hitung++;
            if (hitung % 3 == 0 && i != 0) {
                hasil = "." + hasil;
            }
        }
        return "Rp" + hasil;
    }
}