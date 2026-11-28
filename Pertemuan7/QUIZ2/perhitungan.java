package Pertemuan7.QUIZ2;
import java.util.ArrayList;
import java.util.Scanner;

public class perhitungan {
    Scanner input = new Scanner(System.in);
    ArrayList<Mahasiswa> MHSEWA = new ArrayList<>();

    public perhitungan() {
        MHSEWA.add(new Mahasiswa("20250801001", "Giovanni", 30, 40, 50));
    }

    public void mhsw() {
        System.out.println("=== DATA MAHASISWA ===");
        for (Mahasiswa mhs : MHSEWA) {
            System.out.println("Nama Mahasiswa: " + mhs.getNama());
            System.out.println("NIM Mahasiswa: " + mhs.getNim());
            System.out.println("Nilai Tugas: " + mhs.getNilaiTugas());
            System.out.println("Nilai UTS: " + mhs.getNilaiUts());
            System.out.println("Nilai UAS: " + mhs.getNilaiUas());
        }
    }

    public void ubahNilai() {
        mhsw();
        System.out.println();

        System.out.println("Mengubah Nilai Mahasiswa: ");
        System.out.println("Pilih nomor mahasiswa: ");
        int no = input.nextInt();

        if (no < 1 || no >= MHSEWA.size()) {
            System.out.println("Nomor tidak valid!!");
        } else {
            System.out.print("Masukkan Nilai Tugas Baru: ");
            double nilai = input.nextDouble();

            System.out.print("Masukkan Nilai UTS: ");
            double NUTS = input.nextDouble();

            System.out.print("Masukkan Nilai UAS: ");
            double NUAS = input.nextDouble();

            MHSEWA.get(no - 1).setNilai(nilai);
            MHSEWA.get(no - 1).setNUTS(NUTS);
            MHSEWA.get(no - 1).setNUAS(NUAS);
        }
    }

    public void hitungNilaiAkhir() {
        for (Mahasiswa mhs : MHSEWA) {
            if (mhs.getNilaiTugas() >= 100) {
                double NTUGAS = 30;
                mhs.setNilai(NTUGAS);
            } else if (mhs.getNilaiTugas() >= 75) {
                double NTUGAS = 20;
                mhs.setNilai(NTUGAS);
            } else if (mhs.getNilaiTugas() >= 60) {
                double NTUGAS = 15;
                mhs.setNilai(NTUGAS);
            }
        }
    }
}