package Pertemuan3;
import java.util.Scanner;

public class diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah Pembelian: ");
        int harga = input.nextInt();

        double diskon = harga * 0.20;
        double bayar = harga - diskon;
        System.out.println("Harga Pembelian: " + harga);
        System.out.println("Diskon : " + diskon);
        System.out.println("Total Bayar : " + bayar);

        input.close();
    }
}