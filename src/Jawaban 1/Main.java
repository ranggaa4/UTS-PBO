import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan("PT. Maju Bersama");
        int pilihan;

        System.out.println("============================================");
        System.out.println("   SISTEM MANAJEMEN DATA KARYAWAN");
        System.out.println("   PT. Maju Bersama");
        System.out.println("============================================");

        do {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi Karyawan");
            System.out.println("4. Ubah Gaji Karyawan");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Cari Karyawan by ID");
            System.out.println("7. Filter Karyawan by Posisi");
            System.out.println("8. Laporan Total Gaji");
            System.out.println("9. Keluar");
            System.out.print("Masukkan pilihan: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID       : ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Masukkan Nama     : ");
                    String nama = scanner.nextLine().trim();
                    System.out.print("Masukkan Posisi   : ");
                    String posisi = scanner.nextLine().trim();
                    System.out.print("Masukkan Gaji     : ");
                    double gaji = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Masukkan Divisi   : ");
                    String divisi = scanner.nextLine().trim();
                    System.out.print("Tanggal Bergabung : ");
                    String tgl = scanner.nextLine().trim();
                    
                    Karyawan karyawanBaru = new Karyawan(id, nama, posisi, gaji, tgl, divisi);
                    perusahaan.tambahKaryawan(karyawanBaru);
                    break;

                case 2:
                    System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                    String idHapus = scanner.nextLine().trim();
                    perusahaan.hapusKaryawan(idHapus);
                    break;

                case 3:
                    System.out.print("Masukkan ID karyawan: ");
                    String idPosisi = scanner.nextLine().trim();
                    System.out.print("Masukkan Posisi Baru: ");
                    String posisiBaru = scanner.nextLine().trim();
                    perusahaan.ubahPosisi(idPosisi, posisiBaru);
                    break;

                case 4:
                    System.out.print("Masukkan ID karyawan: ");
                    String idGaji = scanner.nextLine().trim();
                    System.out.print("Masukkan Gaji Baru  : ");
                    double gajiBaru = scanner.nextDouble();
                    scanner.nextLine();
                    perusahaan.ubahGaji(idGaji, gajiBaru);
                    break;

                case 5:
                    perusahaan.tampilkanSemuaKaryawan();
                    break;

                case 6:
                    System.out.print("Masukkan ID karyawan yang dicari: ");
                    String idCari = scanner.nextLine().trim();
                    Karyawan hasil = perusahaan.cariKaryawanById(idCari);
                    if (hasil != null) {
                        hasil.tampilkanInfo();
                    } else {
                        System.out.println("[INFO] Karyawan dengan ID '" + idCari + "' tidak ditemukan.");
                    }
                    break;

                case 7:
                    System.out.print("Masukkan Posisi yang dicari: ");
                    String posisiFilter = scanner.nextLine().trim();
                    perusahaan.filterBerdasarkanPosisi(posisiFilter);
                    break;

                case 8:
                    perusahaan.laporanTotalGaji();
                    break;

                case 9:
                    System.out.println("Terima kasih. Program selesai.");
                    break;

                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Masukkan angka 1-9.");
            }

        } while (pilihan != 9);

        scanner.close();
    }
}
