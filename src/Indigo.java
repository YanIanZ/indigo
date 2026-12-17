import java.util.Scanner;

public class Indigo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Indigo().jalankan(scanner);
        }
    }

    // Hint: JANCOK!
    // 1. Buat satu objek untuk tiap class fitur sebelum perulangan menu agar data bertahan.
    // 2. Ganti pesan sementara pada case "1" dan "2" dengan pemeriksaan akun
    //    latihan. Bandingkan username dan password menggunakan .equals().
    // 3. Buka menu Admin atau Kasir sesuai hasil login. Oper Scanner yang sama
    //    sebagai parameter bila suatu method perlu membaca input.
    // 4. Setelah menjalankan fitur, tampilkan lagi menu peran. Logout kembali
    //    ke menu awal. Pilihan 0 keluar dari program.
    void jalankan(Scanner scanner) {
        while (true) {
            System.out.println("\n=== INDIGO ===\n1. Login Admin\n2. Login Kasir\n0. Keluar");
            System.out.print("Pilihan: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            switch (scanner.nextLine().trim()) {
                case "1":
                    System.out.println("Login Admin belum tersedia.");
                    break;
                case "2":
                    System.out.println("Login Kasir belum tersedia.");
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }
}
