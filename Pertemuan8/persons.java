package Pertemuan8;

class person {
    String ras = "Manusia";
    String berakal = "Baik dan buruk";
}

class kerjaan extends person {
    String kerjaan = "Programming";
}

class tugas extends kerjaan {
    String tugas = "membuat program untuk menyelesaikan masalah yang ada pada bisnis dan game";
}

public class persons {
    public static void main(String[] args) {
        kerjaan k = new kerjaan();
        tugas t = new tugas();

        System.out.println("=== tentang manusia ===");
        System.out.println("rasnya itu " + k.ras + " Sifatnya " + k.berakal);
        System.out.println("Pekerjaannya " + k.kerjaan);
        System.out.println("Tugas dari " + t.kerjaan + " Adalah " + t.tugas);
    }
}