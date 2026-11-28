package Pertemuan2;
import java.util.Scanner;

public class HitungPrismaSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM MENGHITUNG PRISMA SEGITIGA ===");

        System.out.print("Masukkan alas segitiga (a): ");
        double alasSegitiga = input.nextDouble();
        
        System.out.print("Masukkan tinggi segitiga (t): ");
        double tinggiSegitiga = input.nextDouble();
        
        System.out.print("Masukkan sisi miring segitiga (s): ");
        double sisiMiring = input.nextDouble();
        
        System.out.print("Masukkan tinggi prisma (tp): ");
        double tinggiPrisma = input.nextDouble();
        
        double luasAlas = 0.5 * alasSegitiga * tinggiSegitiga;
        
        double kelilingAlas = alasSegitiga + alasSegitiga + sisiMiring;
        
        double luasPermukaan = (2 * luasAlas) + (kelilingAlas * tinggiPrisma);
        
        double volume = luasAlas * tinggiPrisma;

        System.out.println("\n----------------------------------------");
        System.out.printf("Luas Alas Prisma    : %.2f\n", luasAlas);
        System.out.printf("Keliling Alas Prisma: %.2f\n", kelilingAlas);
        System.out.printf("Luas Permukaan      : %.2f\n", luasPermukaan);
        System.out.printf("Volume Prisma       : %.2f\n", volume);
        System.out.println("----------------------------------------");
        
        input.close();
    }
}