public class Kendaraan {
    private String jenisKendaraan;
    private double durasiParkir; // dalam jam

    private static final double TARIF_MOTOR  = 2000;
    private static final double TARIF_MOBIL  = 5000;
    private static final double TARIF_TRUK   = 10000;
    private static final int    BATAS_DISKON  = 5;
    private static final double PERSEN_DISKON = 0.10;

    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan.toLowerCase();
        this.durasiParkir   = 0;
    }

    public String getJenisKendaraan() { return jenisKendaraan; }
    public double getDurasiParkir()   { return durasiParkir;   }
    private double getTarifPerJam() {
        switch (jenisKendaraan) {
            case "motor": return TARIF_MOTOR;
            case "mobil": return TARIF_MOBIL;
            case "truk" : return TARIF_TRUK;
            default:
                System.out.println("[PERINGATAN] Jenis kendaraan tidak dikenal, tarif default motor digunakan.");
                return TARIF_MOTOR;
        }
    }

    public double hitungBiayaParkir(double jamParkir) {
        this.durasiParkir = jamParkir;
        double biaya = jamParkir * getTarifPerJam();

        if (jamParkir > BATAS_DISKON) {
            biaya = biaya * (1 - PERSEN_DISKON);
        }
        return biaya;
    }

    public double hitungBiayaParkir(int jamMasuk, int jamKeluar) {
        double durasi = jamKeluar - jamMasuk;
        if (durasi <= 0) {
            System.out.println("[ERROR] Jam keluar harus lebih besar dari jam masuk.");
            return 0;
        }
        return hitungBiayaParkir(durasi); 
    }

    public void tampilkanRingkasan() {
        double biaya = hitungBiayaParkir(durasiParkir);
        boolean adaDiskon = durasiParkir > BATAS_DISKON;

        System.out.println("--------------------------------");
        System.out.println("Jenis Kendaraan : " + jenisKendaraan.toUpperCase());
        System.out.printf ("Durasi Parkir   : %.0f jam%n", durasiParkir);
        System.out.printf ("Tarif/Jam       : Rp %.0f%n", getTarifPerJam());
        if (adaDiskon) {
            System.out.println("Diskon          : 10% (parkir > 5 jam)");
        }
        System.out.printf ("Total Biaya     : Rp %.0f%n", biaya);
        System.out.println("--------------------------------");
    }

    public double getTotalBiaya() {
        return hitungBiayaParkir(durasiParkir);
    }
}
