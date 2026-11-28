package Pertemuan7.QUIZ1;
import java.util.Scanner;
import java.util.ArrayList;

public class Buku {
    String judul;
    String penulis;
    String tahunTerbit;

    public Buku(String judul, String penulis, String tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public static void menu() {
        System.out.println("");
        System.out.println("=== MENU DATA BUKU ===");
        System.out.println("1. Masukkan Data Buku: ");
        System.out.println("2. Tampilkan Info");
        System.out.println("0. Keluar dari program!");
        System.out.print("Masukkan Pilihan: ");
    }

    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println("");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Buku> DTBUKU = new ArrayList<>();
        int pilihan;

        do {
            menu();
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan judul buku: ");
                    String judul = input.nextLine();

                    System.out.print("Masukkan nama penulis: ");
                    String penulis = input.nextLine();

                    System.out.print("Masukkan Tahun Terbit: ");
                    String tahunTerbit = input.nextLine();

                    DTBUKU.add(new Buku(judul, penulis, tahunTerbit));
                    break;

                case 2:
                    for (Buku bk : DTBUKU) {
                        bk.tampilkanInfo();
                    }
                    break;

                case 0:
                    System.out.println("Anda keluar MENU!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!!");
            }

        } while (pilihan != 0);

        input.close();
    }
}