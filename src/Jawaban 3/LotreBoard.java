import java.util.Random;

public class LotreBoard {
    private static final int BARIS  = 4;
    private static final int KOLOM  = 5;
    private static final int JML_BOM = 2;
    private static final int TOTAL_AMAN = (BARIS * KOLOM) - JML_BOM; // 18

    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;
    private int kotakAmanTerbuka;
    private boolean bomDitemukan;

    public LotreBoard() {
        board    = new char[BARIS][KOLOM];
        revealed = new boolean[BARIS][KOLOM];
        data     = new int[BARIS][KOLOM];
        kotakAmanTerbuka = 0;
        bomDitemukan     = false;

        generateBoard();
    }

    public void generateBoard() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                board[i][j]    = '*';
                revealed[i][j] = false;
                data[i][j]     = 0;
            }
        }

        Random random = new Random();
        int bomDitempatkan = 0;
        while (bomDitempatkan < JML_BOM) {
            int r = random.nextInt(BARIS);
            int c = random.nextInt(KOLOM);
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bomDitempatkan++;
            }
        }
    }

    public void displayBoard() {
        System.out.println("\n  --- PAPAN LOTRE GOSOK ---");

        System.out.print("     ");
        for (int j = 0; j < KOLOM; j++) {
            System.out.print("Kol" + (j + 1) + " ");
        }
        System.out.println();

        for (int i = 0; i < BARIS; i++) {
            System.out.print("Baris" + (i + 1) + " ");
            for (int j = 0; j < KOLOM; j++) {
                System.out.print("  " + board[i][j] + "   ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Kotak aman terbuka: " + kotakAmanTerbuka + " / " + TOTAL_AMAN);
    }

    public boolean guess(int row, int col) {
        int r = row - 1;
        int c = col - 1;

        if (r < 0 || r >= BARIS || c < 0 || c >= KOLOM) {
            System.out.println("[ERROR] Posisi di luar papan. Baris 1-" + BARIS + ", Kolom 1-" + KOLOM + ".");
            return true;
        }

        if (revealed[r][c]) {
            System.out.println("[INFO] Kotak ini sudah pernah dibuka, pilih kotak lain.");
            return true;
        }

        revealed[r][c] = true;

        if (data[r][c] == 1) {
            board[r][c]  = 'X';
            bomDitemukan = true;
            return false;
        } else {
            board[r][c] = 'O';
            kotakAmanTerbuka++;
            return true;
        }
    }
    public boolean isGameOver() {
        return bomDitemukan || (kotakAmanTerbuka == TOTAL_AMAN);
    }

    public boolean isWin() {
        return !bomDitemukan && (kotakAmanTerbuka == TOTAL_AMAN);
    }

    public void ungkapSemuaKotak() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (!revealed[i][j]) {
                    board[i][j] = (data[i][j] == 1) ? 'X' : 'O';
                }
            }
        }
    }
}
