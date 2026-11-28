package Pertemuan3;
import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Bilangan: ");
        int nilai = input.nextInt();

        if(nilai % 2 == 0){
            System.out.println("Bilangan " + nilai + " adalah bilangan genap");
        }
        else{
            System.out.println("Bilangan " + nilai + " adalah Bilangan Ganjil");
        }
        input.close();
    }
}