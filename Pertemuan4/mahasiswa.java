package Pertemuan4;

public class mahasiswa {
    private String nama, absen;
    private double nilai;

    public mahasiswa(String nama, double nilai, String absen) {
        this.nama = nama;
        this.nilai = nilai;
        this.absen = absen;
    }

    public String getNama() {
        return nama;
    }
    public double getNilai() {
        return nilai;
    }
    public void setNilai(double nilai) {
        this.nilai = nilai;
    }

    public String getAbsen() {
        return absen;
    }
}
