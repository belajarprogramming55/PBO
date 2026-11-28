package Pertemuan2;

import java.lang.Math;
import java.util.Scanner;

public class LuasTabung {
    static double hitungluas (int r, int t){
        return 2*Math.PI*r*(r + t);
    }
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        int r,t;
        
        System.out.print("Masukkan Jari-Jari = ");
        r = kbd.nextInt();

        System.out.print("Masukkan Tinggi = ");
        t = kbd.nextInt();

        double luastabung = hitungluas(r,t);

         System.out.println("Jari-Jari = " + r);
         System.out.println("Tinggi = " + t);
         System.out.println ("Luas Tabung = " + Math.ceil(luastabung));
        
        kbd.close(); 
    }
}