package Pertemuan8;

class pohon {
    String akar = "berakar kuat";
}

class fruits extends pohon {
    String buahs = "Apple, Durian, Anggur, dan cherry";
}

class rasa extends fruits {
    String bmanis = "manis dan enak";
}

public class fruit {
    public static void main(String[] args) {
        fruits b = new fruits();
        rasa r = new rasa();

        System.out.println("=== Perpohon dan buahan ===");
        System.out.println("pohon itu " + b.akar);
        System.out.println("Pohon menghasilkan beberapa buah, contoh buahnya ada " + b.buahs);
        System.out.println("Buah " + r.buahs + " Punya rasa yang " + r.bmanis);
    }
}