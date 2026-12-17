import java.util.Scanner;

public class Indigo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Indigo().jalankan(scanner);
        }
    }

    void jalankan(Scanner scanner) {
        while (true) {
            System.out.println("\n=== INDIGO ===\n1. Login Admin\n2. Login Kasir\n0. Keluar");
            System.out.print("Pilihan: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            switch (scanner.nextLine().trim()) {
                case "1":
                    System.out.println("Login Admin menunggu implementasi Paket A.");
                    break;
                case "2":
                    System.out.println("Login Kasir menunggu implementasi Paket A.");
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }
}
