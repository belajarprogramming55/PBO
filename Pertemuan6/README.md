<<<<<<< HEAD
# Pertemuan 6: Enkapsulasi dan Constructor

Pada Pertemuan 6, program Data Absensi Mahasiswa ditambahkan dua konsep OOP, yaitu **enkapsulasi** dan **constructor**.

| File | Peran terkait materi |
|---|---|
| `mahasiswa.java` | Menerapkan enkapsulasi dan constructor berparameter |
| `DataAbsensi.java` | Memiliki constructor untuk mengisi data awal |
| `mainnn.java` | Memanggil constructor `DataAbsensi` |

---

## 1. Enkapsulasi

Enkapsulasi adalah cara membungkus data di dalam class dan membatasi akses langsung dari luar class. Data hanya diakses lewat method yang disediakan.

### a. Atribut dibuat `private`

```java
private String nama, absen;
private double nilai;
```

Atribut `nama`, `absen`, dan `nilai` hanya bisa diakses langsung di dalam class `mahasiswa`.

### b. Getter untuk membaca data

```java
public String getNama() {
    return nama;
}
public double getNilai() {
    return nilai;
}
public String getAbsen() {
    return absen;
}
```

### c. Setter untuk mengubah data

```java
public void setNilai(double nilai) {
    this.nilai = nilai;
}
```

Hanya `nilai` yang memiliki setter.

| Atribut | Getter | Setter | Akses dari luar class |
|---|---|---|---|
| `nama` | `getNama()` | tidak ada | Hanya bisa dibaca |
| `absen` | `getAbsen()` | tidak ada | Hanya bisa dibaca |
| `nilai` | `getNilai()` | `setNilai()` | Bisa dibaca dan diubah |

### d. Penggunaan di `DataAbsensi`

```java
// Membaca data lewat getter
System.out.println(m.getNama() + " - " + m.getNilai());

// Mengubah data lewat setter
DABSEN.get(no - 1).setNilai(nilai);
```

Penulisan seperti `m.nilai = 90;` di class `DataAbsensi` akan menyebabkan error saat kompilasi, karena `nilai` bersifat `private`.

---

## 2. Fungsi Enkapsulasi

1. **Melindungi data.** Class lain tidak bisa mengubah atribut secara langsung dan sembarangan.
2. **Mengatur hak akses.** Programmer menentukan data mana yang hanya bisa dibaca (`nama`, `absen`) dan mana yang bisa diubah (`nilai`).
3. **Memungkinkan validasi.** Aturan dapat diletakkan di dalam setter, misalnya nilai harus 0 sampai 100. Pada kode saat ini, `setNilai()` belum memiliki validasi.
4. **Memudahkan perawatan kode.** Jika cara penyimpanan atau aturan data berubah, perubahan cukup dilakukan di class `mahasiswa` selama nama dan bentuk method-nya tetap.
5. **Membuat kode lebih rapi.** Data dan method yang mengelolanya berada dalam satu class.

---

## 3. Constructor

Constructor adalah bagian khusus dari class yang otomatis dijalankan saat object dibuat dengan `new`. Namanya sama dengan nama class dan tidak memiliki tipe kembalian.

### a. Constructor `mahasiswa` (berparameter)

```java
public mahasiswa(String nama, double nilai, String absen) {
    this.nama = nama;
    this.nilai = nilai;
    this.absen = absen;
}
```

- Berfungsi mengisi nilai awal atribut saat object mahasiswa dibuat.
- `this.nama` merujuk ke atribut milik object, sedangkan `nama` merujuk ke parameter.

Contoh pemanggilan:

```java
new mahasiswa("Giovanni Mahendra", 0, "HADIR")
```

Urutan argumen harus sesuai: **nama, nilai, absen**.

### b. Constructor `DataAbsensi` (tanpa parameter)

```java
public DataAbsensi() {
    DABSEN.add(new mahasiswa ("Giovanni Mahendra", 0, "HADIR"));
    DABSEN.add(new mahasiswa ("Graze", 1, "HADIR"));
    DABSEN.add(new mahasiswa ("Aryaaa", 9, "HADIR"));
    DABSEN.add(new mahasiswa ("Erghaaaa", 99, "ALPHA"));
    DABSEN.add(new mahasiswa ("CIkumunyahh", 69, "SAKIT"));
}
```

Berfungsi memasukkan 5 data mahasiswa awal ke dalam `ArrayList` bernama `DABSEN`.

Constructor ini dijalankan dari `mainnn` melalui baris berikut:

```java
DataAbsensi Absen = new DataAbsensi();
```

---

## Kesimpulan

- **Enkapsulasi** menjaga data mahasiswa dengan atribut `private`, lalu menyediakan akses lewat getter dan setter.
- **Constructor** memastikan object langsung memiliki data awal saat dibuat.
=======
Pada Pertemuan 6 ini saya menambahkan Enkapsulasi dan Constructor

Disini program Data Absensi Mahasiswa ditambahkan dua konsep OOP, yaitu **enkapsulasi** dan **constructor**.

| File | Peran terkait materi |
|---|---|
| `mahasiswa.java` | Menerapkan enkapsulasi dan constructor berparameter |
| `DataAbsensi.java` | Memiliki constructor untuk mengisi data awal |
| `mainnn.java` | Memanggil constructor `DataAbsensi` |

---

## 1. Enkapsulasi

Enkapsulasi adalah cara membungkus data di dalam class dan membatasi akses langsung dari luar class. Data hanya diakses lewat method yang disediakan.

### a. Atribut dibuat `private`

```java
private String nama, absen;
private double nilai;
```

Atribut `nama`, `absen`, dan `nilai` hanya bisa diakses langsung di dalam class `mahasiswa`.

### b. Getter untuk membaca data

```java
public String getNama() {
    return nama;
}
public double getNilai() {
    return nilai;
}
public String getAbsen() {
    return absen;
}
```

### c. Setter untuk mengubah data

```java
public void setNilai(double nilai) {
    this.nilai = nilai;
}
```

Hanya `nilai` yang memiliki setter.

| Atribut | Getter | Setter | Akses dari luar class |
|---|---|---|---|
| `nama` | `getNama()` | tidak ada | Hanya bisa dibaca |
| `absen` | `getAbsen()` | tidak ada | Hanya bisa dibaca |
| `nilai` | `getNilai()` | `setNilai()` | Bisa dibaca dan diubah |

### d. Penggunaan di `DataAbsensi`

```java
// Membaca data lewat getter
System.out.println(m.getNama() + " - " + m.getNilai());

// Mengubah data lewat setter
DABSEN.get(no - 1).setNilai(nilai);
```

Penulisan seperti `m.nilai = 90;` di class `DataAbsensi` akan menyebabkan error saat kompilasi, karena `nilai` bersifat `private`.

---

## 2. Fungsi Enkapsulasi

1. **Melindungi data.** Class lain tidak bisa mengubah atribut secara langsung dan sembarangan.
2. **Mengatur hak akses.** Programmer menentukan data mana yang hanya bisa dibaca (`nama`, `absen`) dan mana yang bisa diubah (`nilai`).
3. **Memungkinkan validasi.** Aturan dapat diletakkan di dalam setter, misalnya nilai harus 0 sampai 100. Pada kode saat ini, `setNilai()` belum memiliki validasi.
4. **Memudahkan perawatan kode.** Jika cara penyimpanan atau aturan data berubah, perubahan cukup dilakukan di class `mahasiswa` selama nama dan bentuk method-nya tetap.
5. **Membuat kode lebih rapi.** Data dan method yang mengelolanya berada dalam satu class.

---

## 3. Constructor

Constructor adalah bagian khusus dari class yang otomatis dijalankan saat object dibuat dengan `new`. Namanya sama dengan nama class dan tidak memiliki tipe kembalian.

### a. Constructor `mahasiswa` (berparameter)

```java
public mahasiswa(String nama, double nilai, String absen) {
    this.nama = nama;
    this.nilai = nilai;
    this.absen = absen;
}
```

- Berfungsi mengisi nilai awal atribut saat object mahasiswa dibuat.
- `this.nama` merujuk ke atribut milik object, sedangkan `nama` merujuk ke parameter.

Contoh pemanggilan:

```java
new mahasiswa("Giovanni Mahendra", 0, "HADIR")
```

Urutan argumen harus sesuai: **nama, nilai, absen**.

### b. Constructor `DataAbsensi` (tanpa parameter)

```java
public DataAbsensi() {
    DABSEN.add(new mahasiswa ("Giovanni Mahendra", 0, "HADIR"));
    DABSEN.add(new mahasiswa ("Graze", 1, "HADIR"));
    DABSEN.add(new mahasiswa ("Aryaaa", 9, "HADIR"));
    DABSEN.add(new mahasiswa ("Erghaaaa", 99, "ALPHA"));
    DABSEN.add(new mahasiswa ("CIkumunyahh", 69, "SAKIT"));
}
```

Berfungsi memasukkan 5 data mahasiswa awal ke dalam `ArrayList` bernama `DABSEN`.

Constructor ini dijalankan dari `mainnn` melalui baris berikut:

```java
DataAbsensi Absen = new DataAbsensi();
```

---
>>>>>>> 0d11062bb06a3e8f1ba58106c6acfadca278d3eb
