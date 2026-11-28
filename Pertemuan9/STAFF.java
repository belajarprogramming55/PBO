package Pertemuan9;

public class STAFF {
    String Fakultas = "=== Teknik Informatika ===";
}

class dosen extends STAFF {
    public void ldos(){
        System.out.println("Aryaaa   | PBO");
        System.out.println("Eghaa    | Sistem Operasi");
        System.out.println("Meilanda | Algoritma");
        System.out.println("Rizki    | Kalkulus");
        System.out.println("Rizka    | Sistem Informasi");
    }
}

class asdos extends STAFF {
    public void lasdos() {
        System.out.println("pikrii | Semester 7");
        System.out.println("Erghaa | Semester 8");
        System.out.println("Dikaaa | Semester 6");
        System.out.println("Saripp | Semester 5");
        System.out.println("Cjuann | Semester 4");
    }
}