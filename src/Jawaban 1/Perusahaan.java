import java.util.ArrayList;
import java.util.List;

public class Perusahaan {
    private String namaPerusahaan;
    private List<Karyawan> daftarKaryawan;

    public Perusahaan(String namaPerusahaan) {
        this.namaPerusahaan = namaPerusahaan;
        this.daftarKaryawan = new ArrayList<>();
    }

    public Karyawan cariKaryawanById(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equalsIgnoreCase(id)) {
                return k;
            }
        }
        return null;
    }

    public void tambahKaryawan(Karyawan karyawan) {
        if (cariKaryawanById(karyawan.getId()) != null) {
            System.out.println("[ERROR] ID '" + karyawan.getId() + "' sudah terdaftar. Gunakan ID lain.");
            return;
        }
        if (karyawan.getGaji() < 0) {
            System.out.println("[ERROR] Gaji tidak boleh negatif.");
            return;
        }
        daftarKaryawan.add(karyawan);
        System.out.println("[OK] Karyawan '" + karyawan.getNama() + "' berhasil ditambahkan.");
    }

    public void hapusKaryawan(String id) {
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("[ERROR] Karyawan dengan ID '" + id + "' tidak ditemukan.");
            return;
        }
        daftarKaryawan.remove(target);
        System.out.println("[OK] Karyawan '" + target.getNama() + "' berhasil dihapus.");
    }

    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("[ERROR] Karyawan dengan ID '" + id + "' tidak ditemukan.");
            return;
        }
        String posisiLama = target.getPosisi();
        target.setPosisi(posisiBaru);
        System.out.println("[OK] Posisi '" + target.getNama() + "' diubah dari '" 
                           + posisiLama + "' menjadi '" + posisiBaru + "'.");
    }

    public void ubahGaji(String id, double gajiBaru) {
        if (gajiBaru < 0) {
            System.out.println("[ERROR] Gaji tidak boleh negatif.");
            return;
        }
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("[ERROR] Karyawan dengan ID '" + id + "' tidak ditemukan.");
            return;
        }
        double gajiLama = target.getGaji();
        target.setGaji(gajiBaru);
        System.out.printf("[OK] Gaji '%s' diubah dari Rp %.0f menjadi Rp %.0f.%n",
                          target.getNama(), gajiLama, gajiBaru);
    }

    public void tampilkanSemuaKaryawan() {
        System.out.println("\n========== DAFTAR KARYAWAN " + namaPerusahaan + " ==========");
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada karyawan yang terdaftar.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            k.tampilkanInfo();
        }
        System.out.println("-------------------------------");
        System.out.println("Total karyawan: " + daftarKaryawan.size());
    }

    public void laporanTotalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        System.out.printf("%n[LAPORAN] Total pengeluaran gaji %s: Rp %.0f%n", namaPerusahaan, total);
    }

    public void filterBerdasarkanPosisi(String posisi) {
        System.out.println("\n=== Karyawan dengan posisi: " + posisi + " ===");
        boolean ditemukan = false;
        for (Karyawan k : daftarKaryawan) {
            if (k.getPosisi().equalsIgnoreCase(posisi)) {
                k.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada karyawan dengan posisi '" + posisi + "'.");
        }
    }
}
