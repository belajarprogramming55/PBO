package Pertemuan7.TASKS;

public class MemoryManagement {

    static class Mahasiswa {
        String nama;
        int nilai;

        Mahasiswa(String nama, int nilai) {
            this.nama = nama;
            this.nilai = nilai;
        }
    }

    //A. A typical calling sequence
    public static void m2() {
        System.out.println("Starting m2");
        System.out.println("m2 calling m3");
        m3();
        System.out.println("m2 calling m4");
        m4();
        System.out.println("Leaving m2");
        return;
    }

    public static void m3() {
        System.out.println("Starting m3");
        System.out.println("Leaving m3");
        return;
    }

    public static void m4() {
        System.out.println("Starting m4");
        System.out.println("Leaving m4");
        return;
    }

    //B. Call frame simple variables
    static void ubahSimple(int x) {
        System.out.println("x awal   = " + x);
        x = x + 10;
        System.out.println("x sesudah = " + x + " (hanya salinan)");
    }

    //C. Call frame references variables
    static void ubahIsiObjek(Mahasiswa m) {
        System.out.println("alamat objek = @" + System.identityHashCode(m));
        System.out.println("nilai awal   = " + m.nilai);
        m.nilai = m.nilai + 10; // mengubah objek asli di heap
        System.out.println("nilai akhir  = " + m.nilai);
    }

    static void gantiReference(Mahasiswa m) {
        System.out.println("sebelum: alamat = @" + System.identityHashCode(m));
        m = new Mahasiswa("Objek Baru", 0); // hanya mengubah reference lokal di frame ini
        System.out.println("sesudah: alamat = @" + System.identityHashCode(m)
                + " (objek baru, reference lokal saja)");
    }

    // MAIN
    public static void main(String[] args) {
        System.out.println("=== a. A TYPICAL CALLING SEQUENCE ===");
        System.out.println("Starting main");
        System.out.println("main calling m2");
        m2();
        System.out.println("Leaving main");

        System.out.println();
        System.out.println("=== b. CALL FRAMES - SIMPLE VARIABLES ===");
        int angka = 50;
        System.out.println("angka sebelum = " + angka);
        ubahSimple(angka);
        System.out.println("angka sesudah = " + angka + " (tidak berubah, pass by value)");

        System.out.println();
        System.out.println("=== C. CALL FRAME - REFERENCE VARIABLES ===");
        Mahasiswa mhs = new Mahasiswa("Budi", 70); // objek di heap, 'mhs' di stack
        System.out.println("mhs -> alamat @" + System.identityHashCode(mhs)
                + ", nama=" + mhs.nama + ", nilai=" + mhs.nilai);

        ubahIsiObjek(mhs);
        System.out.println("nilai sesudah ubahIsiObjek = " + mhs.nilai + " (berubah, objek di heap sama)");

        gantiReference(mhs);
        System.out.println("mhs setelah gantiReference -> alamat @" + System.identityHashCode(mhs)
                + ", nama=" + mhs.nama + " (tetap objek lama)");
    }
}