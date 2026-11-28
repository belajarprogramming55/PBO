package Pertemuan7.QUIZ2;

public class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUts() {
        return nilaiUTS;
    }

    public double getNilaiUas() {
        return nilaiUAS;
    }

    public void setNilai(double nilaiTugas) {
        this.nilaiTugas = nilaiTugas;
    }

    public void setNUTS(double nilaiUTS) {
        this.nilaiUTS = nilaiUTS;
    }

    public void setNUAS(double nilaiUAS) {
        this.nilaiUAS = nilaiUAS;
    }
}