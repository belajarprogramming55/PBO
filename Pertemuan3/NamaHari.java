package Pertemuan3;
import java.util.Scanner;

public class NamaHari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("0. Minggu");
        System.out.println("1. Senin");
        System.out.println("2. Selasa");
        System.out.println("3. Rabu");
        System.out.println("4. Kamis");
        System.out.println("5. Jumat");
        System.out.println("6. Sabtu");
        System.out.println("==================");
        System.out.print("pilih hari berdasarkan nomor: ");
        int hari = input.nextInt();

        if (hari == 0){
            System.out.println(hari + " adalah hari minggu");
        }
        else if (hari == 1){
            System.out.println(hari + " adalah hari senin");
        }
        else if (hari == 2){
            System.out.println(hari + " adalah hari selasa");
        }
        else if (hari == 3){
            System.out.println(hari + " adalah hari rabu");
        }
        else if (hari == 4){
            System.out.println(hari + " adalah hari kamis");
        }
        else if (hari == 5){
            System.out.println(hari + " adalah hari jumat");
        }
        else if (hari == 6){
            System.out.println(hari + " adalah hari sabtu");
        }
        else{
            System.out.println("Pilihan Tidak Valid");
        }

        input.close();
    }
}