import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Kendaraan> daftarKendaraan = new ArrayList<>();
        double totalBiayaSeluruh = 0;
        boolean lanjut = true;

        System.out.println("===========================================");
        System.out.println("     SISTEM PARKIR PARKIRCHAN");
        System.out.println("===========================================");

        while (lanjut) {
            System.out.println("\n--- MENU JENIS KENDARAAN ---");
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. Truk");
            System.out.println("4. Selesai / Keluar");
            System.out.print("Pilih jenis kendaraan: ");
            int pilihanKendaraan = scanner.nextInt();
            scanner.nextLine();

            if (pilihanKendaraan == 4) {
                lanjut = false;
                break;
            }

            String jenisKendaraan;
            switch (pilihanKendaraan) {
                case 1: jenisKendaraan = "motor"; break;
                case 2: jenisKendaraan = "mobil"; break;
                case 3: jenisKendaraan = "truk";  break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid.");
                    continue;
            }

            Kendaraan kendaraan = new Kendaraan(jenisKendaraan);

            System.out.println("\n--- CARA INPUT DURASI ---");
            System.out.println("1. Input langsung jumlah jam");
            System.out.println("2. Input jam masuk dan jam keluar");
            System.out.print("Pilih cara input: ");
            int caraDurasi = scanner.nextInt();
            scanner.nextLine();

            double biaya = 0;

            if (caraDurasi == 1) {
                System.out.print("Masukkan jumlah jam parkir: ");
                double jamParkir = scanner.nextDouble();
                scanner.nextLine();
                if (jamParkir <= 0) {
                    System.out.println("[ERROR] Durasi parkir harus lebih dari 0.");
                    continue;
                }
                biaya = kendaraan.hitungBiayaParkir(jamParkir);

            } else if (caraDurasi == 2) {
                System.out.print("Masukkan jam masuk  (0-23): ");
                int jamMasuk = scanner.nextInt();
                System.out.print("Masukkan jam keluar (0-23): ");
                int jamKeluar = scanner.nextInt();
                scanner.nextLine();
                biaya = kendaraan.hitungBiayaParkir(jamMasuk, jamKeluar);
                if (biaya == 0) continue; 

            } else {
                System.out.println("[ERROR] Pilihan cara input tidak valid.");
                continue;
            }

            System.out.println("\n=== RINGKASAN PARKIR ===");
            kendaraan.tampilkanRingkasan();

            daftarKendaraan.add(kendaraan);
            totalBiayaSeluruh += biaya;

            System.out.print("\nTambah kendaraan lagi? (y/t): ");
            String jawaban = scanner.nextLine().trim().toLowerCase();
            if (!jawaban.equals("y")) {
                lanjut = false;
            }
        }

        System.out.println("\n==========================================");
        System.out.println("           RINGKASAN AKHIR SESI");
        System.out.println("==========================================");
        System.out.println("Total kendaraan diproses : " + daftarKendaraan.size());
        System.out.printf ("Total seluruh biaya parkir: Rp %.0f%n", totalBiayaSeluruh);
        System.out.println("==========================================");
        System.out.println("Terima kasih telah menggunakan ParkirChan!");

        scanner.close();
    }
}
