import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean mainLagi = true;

        System.out.println("==========================================");
        System.out.println("      LOTRE GOSOK - Bang Budi's Edition");
        System.out.println("==========================================");
        System.out.println("Papan: 4 baris x 5 kolom (20 kotak)");
        System.out.println("Ada 2 bom tersembunyi. Buka semua 18 kotak aman untuk menang!");
        System.out.println("==========================================");

        while (mainLagi) {
            LotreBoard papan = new LotreBoard();

            System.out.println("\n[MULAI] Papan baru telah disiapkan. Selamat mencoba!\n");
            papan.displayBoard();

            while (!papan.isGameOver()) {
                System.out.print("Masukkan baris (1-4): ");
                int baris;
                int kolom;

                try {
                    baris = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Masukkan kolom (1-5): ");
                    kolom = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Input harus berupa angka.");
                    continue;
                }

                boolean aman = papan.guess(baris, kolom);

                if (!aman) {
                    System.out.println("\n*** BOOOOM! Kamu mengenai bom! Permainan berakhir. ***");
                    papan.ungkapSemuaKotak();
                    papan.displayBoard();
                } else {
                    papan.displayBoard();

                    if (papan.isGameOver() && papan.isWin()) {
                        System.out.println("\n*** SELAMAT! Kamu berhasil membuka semua kotak aman! ***");
                        System.out.println("*** Kamu MENANG! ***");
                    }
                }
            }

            System.out.print("\nIngin main lagi? (y/t): ");
            String jawaban = scanner.nextLine().trim().toLowerCase();
            if (!jawaban.equals("y")) {
                mainLagi = false;
            }
        }

        System.out.println("\nTerima kasih telah bermain Lotre Gosok Bang Budi!");
        System.out.println("==========================================");
        scanner.close();
    }
}
