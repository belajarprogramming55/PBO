package Pertemuan3;
import java.util.Scanner;

public class BIlanganTerbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Bilangan Pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan Bilangan Kedua: ");
        int b = input.nextInt();

        if (a < b){
            System.out.println("Bilangan " + a + " lebih kecil dari " + b);
        }
        else if (a > b) {
            System.out.println("Bilangan " + a + "Lebih Besar dari " + b);
        }
        else{
            System.out.println("bilangan " + a + " sama dengan " + b);
        }

        input.close();
    }
 
}