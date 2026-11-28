package Pertemuan8;

class pekerja {
    int salary = 500000;
}

class guru extends pekerja {
    int benefits = 800000;
}

class satpam extends pekerja {
    int benefits = 900000;
}

public class employee {
    public static void main(String[] args) {
        guru gr = new guru();
        satpam stp = new satpam();

        System.out.println("Gaji guru: ");
        System.out.println("Gaji = " + gr.salary);
        System.out.println("benefit guru = " + gr.benefits);
        System.out.println();

        System.out.println("Gaji satpam: ");
        System.out.println("Gaji = " + stp.salary);
        System.out.println("benefits = " + stp.benefits);

    }
}