import java.util.Scanner;

public class Indigo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Indigo aplikasi = new Indigo();
        aplikasi.jalankan(scanner);

        scanner.close();
    }

    // 1. Buat satu objek untuk tiap class fitur sebelum perulangan menu agar data
    // bertahan.
    // 2. Ganti pesan sementara pada case "1" dan "2" dengan pemeriksaan akun
    // latihan. Bandingkan username dan password menggunakan .equals().
    // 3. Buka menu Admin atau User sesuai hasil login. Oper Scanner yang sama
    // sebagai parameter bila suatu method perlu membaca input.
    // 4. Setelah menjalankan fitur, tampilkan lagi menu peran. Logout kembali
    // ke menu awal. Pilihan 0 keluar dari program.

    void jalankan(Scanner scanner) {

        String usernameAdmin = "admin";
        String passwordAdmin = "admin123";

        String usernameUser = "kasir";
        String passwordUser = "kasir123";

        System.out.println("Selamat datang di Indigo!");

        int bulan = 0;

        while (bulan < 1 || bulan > 12) {

            System.out.print("Masukkan bulan (1-12): ");

            if (scanner.hasNextInt()) {
                bulan = scanner.nextInt();

                if (bulan < 1 || bulan > 12) {
                    System.out.println("Bulan harus antara 1 sampai 12!");
                }

            } else {
                System.out.println("Input harus berupa angka!");
                scanner.nextLine();
            }
        }

        int tahun = 0;

        while (tahun == 0) {

            System.out.print("Masukkan tahun: ");

            if (scanner.hasNextInt()) {
                tahun = scanner.nextInt();

                if (tahun <= 0) {
                    System.out.println("Tahun harus lebih dari 0!");
                    tahun = 0;
                }

            } else {
                System.out.println("Input harus berupa angka!");
                scanner.nextLine();
            }
        }

        scanner.nextLine();

        System.out.println("Periode: " + bulan + "/" + tahun);

        PaketInternet paket = new PaketInternet();
        Pelanggan pelanggan = new Pelanggan();

        while (true) {
            System.out.println("\n=== INDIGO ===\n1. Login Admin\n2. Login Kasir\n0. Keluar");
            System.out.print("Pilihan: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            switch (scanner.nextLine().trim()) {
                case "1":
                    System.out.println("\n=== LOGIN ADMIN ===");

                    System.out.print("Username: ");
                    String inputUsernameAdmin = scanner.nextLine();

                    System.out.print("Password: ");
                    String inputPasswordAdmin = scanner.nextLine();

                    if (inputUsernameAdmin.equals(usernameAdmin) && inputPasswordAdmin.equals(passwordAdmin)) {
                        System.out.println("Login Admin berhasil!");
                        menuAdmin(scanner, paket, pelanggan);
                    } else {
                        System.out.println("Username atau password salah.");
                    }
                    break;
                case "2":
                    System.out.println("\n=== LOGIN KASIR ===");

                    System.out.print("Username: ");
                    String inputUsernameUser = scanner.nextLine();

                    System.out.print("Password: ");
                    String inputPasswordUser = scanner.nextLine();

                    if (inputUsernameUser.equals(usernameUser) && inputPasswordUser.equals(passwordUser)) {
                        System.out.println("Login Kasir berhasil!");
                        menuUser(scanner, paket, pelanggan);
                    } else {
                        System.out.println("Username atau password salah.");
                    }
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    void menuAdmin(Scanner scanner, PaketInternet paket, Pelanggan pelanggan) {

        while (true) {
            System.out.println("\n=== MENU ADMIN INDIGO ===");
            System.out.println("1. Tambah Paket Internet");
            System.out.println("2. Lihat Paket Internet");
            System.out.println("3. Ubah Paket Internet");
            System.out.println("4. Nonaktifkan Paket");
            System.out.println("5. Lihat Data Pelanggan");
            System.out.println("6. Ubah Biodata Pelanggan");
            System.out.println("7. Nonaktifkan Pelanggan");
            System.out.println("8. Lihat Laporan");
            System.out.println("0. Logout");

            System.out.print("Pilihan: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    paket.tambahPaket(scanner);
                    break;

                case "2":
                    paket.tampilkanKatalog();
                    break;

                case "3":
                    paket.ubahPaket(scanner);
                    break;

                case "4":
                    paket.nonaktifkanPaket(scanner, pelanggan);
                    break;

                case "5":
                    pelanggan.tampilkanDaftarPelanggan();
                    break;

                case "6":
                    System.out.println("\n=== UBAH BIODATA PELANGGAN ===");
                    System.out.print("ID Pelanggan: ");
                    String idUbah = scanner.nextLine();
                    System.out.print("Nama baru (kosongkan jika tidak diubah): ");
                    String namaUbah = scanner.nextLine();
                    System.out.print("Alamat baru (kosongkan jika tidak diubah): ");
                    String alamatUbah = scanner.nextLine();
                    if (pelanggan.ubahBiodata(idUbah, namaUbah, alamatUbah)) {
                        System.out.println("Biodata pelanggan berhasil diperbarui!");
                    }
                    break;

                case "7":
                    System.out.println("\n=== NONAKTIFKAN PELANGGAN ===");
                    System.out.print("ID Pelanggan: ");
                    String idNonaktif = scanner.nextLine();
                    if (pelanggan.nonaktifkanPelanggan(idNonaktif, paket)) {
                        System.out.println("Pelanggan berhasil dinonaktifkan!");
                    }
                    break;

                case "8":
                    System.out.println("Fitur Lihat Laporan");
                    break;

                case "0":
                    System.out.println("Logout berhasil!");
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    void menuUser(Scanner scanner, PaketInternet paket, Pelanggan pelanggan) {

        while (true) {
            System.out.println("\n=== MENU KASIR INDIGO ===");
            System.out.println("1. Lihat Paket Internet");
            System.out.println("2. Daftarkan Pelanggan");
            System.out.println("3. Upgrade Paket Pelanggan");
            System.out.println("4. Pembayaran Tagihan");
            System.out.println("5. Perkiraan Tagihan Bulan Depan");
            System.out.println("6. Riwayat Transaksi");
            System.out.println("0. Logout");

            System.out.print("Pilihan: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    paket.tampilkanKatalog();
                    break;

                case "2":
                    System.out.println("\n=== DAFTAR PELANGGAN ===");

                    System.out.print("ID Pelanggan: ");
                    String idBaru = scanner.nextLine();

                    System.out.print("Nama Pelanggan: ");
                    String namaBaru = scanner.nextLine();

                    System.out.print("Alamat Pelanggan: ");
                    String alamatBaru = scanner.nextLine();

                    paket.tampilkanKatalog();

                    System.out.print("Kode Paket: ");
                    String kodePaket = scanner.nextLine();

                    boolean berhasil = pelanggan.daftarkanPelanggan(
                            idBaru, namaBaru, alamatBaru, kodePaket, paket);

                    if (berhasil) {
                        System.out.println("Pelanggan berhasil didaftarkan!");
                    }

                    break;

                case "3":
                    System.out.println("\n=== UPGRADE PAKET PELANGGAN ===");

                    System.out.print("ID Pelanggan: ");
                    String idUpgrade = scanner.nextLine();

                    paket.tampilkanKatalog();

                    System.out.print("Kode Paket Baru: ");
                    String kodeUpgrade = scanner.nextLine();

                    boolean berhasilUpgrade = pelanggan.ajukanUpgrade(
                            idUpgrade, kodeUpgrade, paket);

                    if (berhasilUpgrade) {
                        System.out.println("Upgrade paket berhasil dijadwalkan!");
                    }

                    break;

                case "4":
                    System.out.println("Fitur Pembayaran Tagihan");
                    break;

                case "5":
                    System.out.println("Fitur Perkiraan Tagihan Bulan Depan");
                    break;

                case "6":
                    System.out.println("Fitur Riwayat Transaksi");
                    break;

                case "0":
                    System.out.println("Logout berhasil!");
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }
}
