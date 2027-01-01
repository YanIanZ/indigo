import java.util.Scanner;

class Pembayaran {
    // Hint:
    // 1. Cari pelanggan lewat Pelanggan. Tolak jika ID tidak ditemukan,
    //    pelanggan nonaktif, tagihan sudah lunas, atau uang kurang dari tagihan.
    // 2. Hitung kembalian = uangBayar - tagihanBerjalan.
    // 3. Panggil pencatat di Laporan. Jika hasilnya -1, tampilkan pesan gagal.
    //    Jika transaksi tersimpan, tandai pelanggan lunas dan cetak struk.
    // 4. Untuk perkiraan, ambil harga paket rencana bulan depan dari
    //    PaketInternet. Jika belum lunas, tambahkan tagihan berjalan
    //    dan denda simulasi sebesar tagihanBerjalan * 5 / 100.
    //    Perkiraan hanya menampilkan hasil.
     private Pelanggan pelanggan;
    private PaketInternet paketInternet;
    private Laporan laporan;
 
    Pembayaran(Pelanggan pelanggan, PaketInternet paketInternet, Laporan laporan) {
        this.pelanggan = pelanggan;
        this.paketInternet = paketInternet;
        this.laporan = laporan;
    }
  void bayarTagihan(Scanner scanner, String periode) {
        System.out.println("\n=== BAYAR TAGIHAN ===");
        System.out.print("ID Pelanggan: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String id = scanner.nextLine().trim();
 
        int i = pelanggan.cariPelanggan(id);
        if (i == -1) {
            System.out.println("Pelanggan tidak ditemukan.");
            return;
        }
        if (!pelanggan.isAktif(i)) {
            System.out.println("Pelanggan sudah nonaktif.");
            return;
        }
        if (pelanggan.isLunas(i)) {
            System.out.println("Tagihan sudah lunas.");
            return;
        }
 
        int tagihan = pelanggan.getTagihan(i);
        System.out.println("Nama   : " + pelanggan.getNama(i));
        System.out.println("Tagihan: Rp" + tagihan);
        System.out.print("Uang bayar: ");
 
        if (!scanner.hasNextInt()) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            System.out.println("Uang harus berupa angka. Pembayaran dibatalkan.");
            return;
        }
        int uangBayar = scanner.nextInt();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
 
        if (uangBayar > 5000000) {
            System.out.println("Uang maksimal Rp5000000.");
            return;
        }
        if (uangBayar < tagihan) {
            System.out.println("Uang belum cukup.");
            return;
        }
 
        int kembalian = uangBayar - tagihan;
 
        int nomor = laporan.catatTransaksi(pelanggan.getId(i), pelanggan.getNama(i),
                pelanggan.getKodePaket(i), periode, tagihan, uangBayar, kembalian);
        if (nomor == -1) {
            System.out.println("Pembayaran gagal: transaksi tidak bisa disimpan.");
            return;
        }
 
        pelanggan.tandaiLunas(pelanggan.getId(i));
        System.out.println("Pembayaran berhasil.");
        laporan.cetakStruk(nomor);
    }
 
    1
    void cekPerkiraan(Scanner scanner, int bulan, int tahun) {
        System.out.println("\n=== PERKIRAAN TAGIHAN BULAN DEPAN ===");
        System.out.print("ID Pelanggan: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        String id = scanner.nextLine().trim();
 
        int i = pelanggan.cariPelanggan(id);
        if (i == -1) {
            System.out.println("Pelanggan tidak ditemukan.");
            return;
        }
        if (!pelanggan.isAktif(i)) {
            System.out.println("Pelanggan sudah nonaktif.");
            return;
        }
 
        int p = paketInternet.cariPaket(pelanggan.getKodeRencana(i));
        if (p == -1) {
            System.out.println("Paket bulan depan tidak ditemukan.");
            return;
        }
 
        int tarif = paketInternet.getHarga(p);
        int tunggakan = 0;
        int denda = 0;
        if (!pelanggan.isLunas(i)) {
            tunggakan = pelanggan.getTagihan(i);
            denda = tunggakan * 5 / 100;
        }
 
        
        int bulanDepan = bulan + 1;
        int tahunDepan = tahun;
        if (bulan == 12) {
            bulanDepan = 1;
            tahunDepan = tahun + 1;
        }
        System.out.println("Nama        : " + pelanggan.getNama(i));
        System.out.println("Periode     : " + bulanDepan + "/" + tahunDepan);
        System.out.println("Tarif paket : Rp" + tarif);
        System.out.println("Tunggakan   : Rp" + tunggakan);
        System.out.println("Denda 5%    : Rp" + denda);
        System.out.println("Perkiraan   : Rp" + (tarif + tunggakan + denda));
}
