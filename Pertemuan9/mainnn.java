package Pertemuan9;
import java.util.Scanner;

public class mainnn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        DataAbsensi Absen = new DataAbsensi();
        dosen d = new dosen();
        asdos a = new asdos();

        do {
            Absen.MENU();
            pilihan = input.nextInt();
            switch (pilihan) {
                case 1:
                    System.out.println();
                    Absen.DMHS();
                    System.out.println();
                    break;

                case 2:
                    System.out.println();
                    Absen.SABSEN();
                    System.out.println();
                    break;
                
                case 3:
                    System.out.println();
                    Absen.DNILAI();
                    System.out.println();
                    break;

                case 4:
                    System.out.println();
                    Absen.AturNilai();
                    System.out.println();
                    break;

                case 5:
                    System.out.println();
                    System.out.println(d.Fakultas);
                    d.ldos();
                    System.out.println();
                    break;

                case 6:
                    System.out.println();
                    System.out.println(a.Fakultas);
                    a.lasdos();
                    System.out.println();
                    break;

                case 0:
                    System.out.println("Anda Keluar Program!!");
                    break;

                default :
                 System.out.println();
                 System.out.println("pilihan tidak valid!!");
                 System.out.println();
            }
        } while(pilihan !=0);
        input.close();
    }
}
