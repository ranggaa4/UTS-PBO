public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;
    private String tanggalBergabung;
    private String divisi;

    public Karyawan(String id, String nama, String posisi, double gaji,
                    String tanggalBergabung, String divisi) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
        this.tanggalBergabung = tanggalBergabung;
        this.divisi = divisi;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public double getGaji() { return gaji; }
    public String getTanggalBergabung() { return tanggalBergabung; }
    public String getDivisi() { return divisi; }

    public void setPosisi(String posisi) { this.posisi = posisi; }
    public void setGaji(double gaji) { this.gaji = gaji; }

    public void tampilkanInfo() {
        System.out.println("-------------------------------");
        System.out.println("ID              : " + id);
        System.out.println("Nama            : " + nama);
        System.out.println("Posisi          : " + posisi);
        System.out.printf ("Gaji            : Rp %.0f%n", gaji);
        System.out.println("Divisi          : " + divisi);
        System.out.println("Tgl Bergabung   : " + tanggalBergabung);
    }
}
