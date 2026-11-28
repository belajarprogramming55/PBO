package Pertemuan9;
import java.util.Scanner;
import java.util.ArrayList;

public class DataAbsensi {
    Scanner input = new Scanner(System.in);
    ArrayList<mahasiswa> DABSEN = new ArrayList<>();

    public DataAbsensi() {
        DABSEN.add(new mahasiswa ("Giovanni Mahendra", 0, "HADIR"));
        DABSEN.add(new mahasiswa ("Graze", 1, "HADIR"));
        DABSEN.add(new mahasiswa ("Aryaaa", 9, "HADIR"));
        DABSEN.add(new mahasiswa ("Erghaaaa", 99, "ALPHA"));
        DABSEN.add(new mahasiswa ("CIkumunyahh", 69, "SAKIT"));
    }

    public void MENU() {
        System.out.println("=== Menu Manajemen Mahasiswa ===");
        System.out.println("1. Liat Daftar Mahasiswa");
        System.out.println("2. Lihat Status Absensi Mahasiswa");
        System.out.println("3. Lihat Nilai Mahasiswa");
        System.out.println("4. Atur Nilai Mahasiswa");
        System.out.println("5. Lihat Daftar Dosen");
        System.out.println("6. Lihat Daftar Asdos");
        System.out.println("0. Keluar");
        System.out.print("Masukkan pilihan: ");
    }

    public void DMHS() {
        System.out.println("=== DAFTAR MAHASISWA ===");
        for (mahasiswa m : DABSEN) {
            System.out.println(m.getNama());
        }
    }

    public void SABSEN() {
        System.out.println("=== STATUS ABSENSI MAHASISWA ===");
        for (mahasiswa m : DABSEN) {
            System.out.println(m.getNama() + " - " + m.getAbsen());
        }
    }

    public void DNILAI() {
        System.out.println("=== DAFTAR NILAI MAHASISWA ===");
        for (mahasiswa m : DABSEN) {
            System.out.println(m.getNama() + " - " + m.getNilai());
        }
    }

    public void AturNilai() {
        DNILAI();
        System.out.println();
        System.out.println("=== Menu Mengubah NILAI Mahasiswa ===");
        System.out.print("Pilih Nomor Mahasiswa: ");
        int no = input.nextInt();

        if (no < 1 || no > DABSEN.size()) {
            System.out.println("Nomor Tidak Valid!!");
        } else {
            System.out.print("Masukkan Nilai Baru: ");
            double nilai = input.nextDouble();
                DABSEN.get(no - 1).setNilai(nilai);
                System.out.println("Nilai berhasil di ubah");  
        }
    }
    
}