# Kalkulator Pengeluaran Mingguan

Program Java sederhana berbasis konsol untuk menghitung dan merekapitulasi pengeluaran keuangan selama satu minggu (7 hari). Program ini meminta pengguna memasukkan pengeluaran harian dari Senin hingga Minggu, kemudian menghitung total, rata-rata, serta total gabungan untuk hari kerja dan akhir pekan.

## 🚀 Fitur

* **Input Pengeluaran Harian:** Memasukkan data pengeluaran untuk 7 hari (Senin-Minggu).
* **Validasi Input:** Memastikan input yang dimasukkan adalah angka yang valid dan tidak negatif.
* **Kalkulasi Total:** Menghitung total pengeluaran selama satu minggu.
* **Kalkulasi Rata-rata:** Menghitung rata-rata pengeluaran harian.
* **Kalkulasi per Kategori:** Memisahkan dan menghitung total pengeluaran untuk:
    * Hari Kerja (Senin - Jumat)
    * Akhir Pekan (Sabtu - Minggu)
* **Laporan Rekapitulasi:** Menampilkan laporan yang terformat rapi berisi rincian harian dan semua hasil kalkulasi.

## 📂 Struktur Program & Arsitektur

Program ini dirancang menggunakan prinsip-prinsip Object-Oriented Programming (OOP) dasar, termasuk *Inheritance* dan *Interface*, untuk memisahkan tanggung jawab (Separation of Concerns).

* `MainProgram.java`: Kelas utama yang berfungsi sebagai *entry point* aplikasi. Bertanggung jawab untuk menangani interaksi dengan pengguna (Input/Output) di konsol.
* `BaseKeuangan.java`: Sebuah kelas `abstract` yang berfungsi sebagai *superclass*. Menyimpan data inti (array pengeluaran harian), konstanta (jumlah hari, nama hari), dan logika dasar untuk menghitung total.
* `IHitungKeuangan.java`: Sebuah `interface` yang mendefinisikan "kontrak" atau metode-metode yang harus dimiliki oleh kelas kalkulasi keuangan. Ini memastikan bahwa setiap kelas implementasi pasti memiliki metode seperti `getTotalJumlah()`, `hitungRataRata()`, dll.
* `PengeluaranMingguan.java`: Kelas implementasi konkret. Kelas ini `extends BaseKeuangan` (mewarisi data dan logika total) dan `implements IHitungKeuangan` (menyediakan logika spesifik untuk menghitung rata-rata, total hari kerja, dan total akhir pekan).

## 💻 Cara Menjalankan

Anda memerlukan Java Development Kit (JDK) yang terinstal di sistem Anda untuk mengkompilasi dan menjalankan program ini.

1.  **Simpan Semua File:**
    Pastikan semua file `.java` (`MainProgram.java`, `BaseKeuangan.java`, `IHitungKeuangan.java`, `PengeluaranMingguan.java`) berada dalam direktori yang sama.

2.  **Buka Terminal atau Command Prompt:**
    Navigasikan ke direktori tempat Anda menyimpan file-file tersebut.

3.  **Kompilasi (Compile) Kode:**
    Jalankan perintah `javac` untuk mengkompilasi semua file Java.

    ```bash
    javac *.java
    ```

4.  **Jalankan (Run) Program:**
    Setelah kompilasi berhasil (tidak ada error), jalankan program utama.

    ```bash
    java MainProgram
    ```

5.  **Ikuti Instruksi:**
    Program akan meminta Anda memasukkan pengeluaran untuk setiap hari, dimulai dari Senin.

## 📊 Contoh Output

```
==================================================
  SISTEM PERHITUNGAN PENGELUARAN DALAM SEMINGGU
==================================================

--- Masukkan Pengeluaran ---
Masukkan pengeluaran hari Senin (Rp): 100000
Masukkan pengeluaran hari Selasa (Rp): 75000
Masukkan pengeluaran hari Rabu (Rp): 80000
Masukkan pengeluaran hari Kamis (Rp): 120000
Masukkan pengeluaran hari Jumat (Rp): 150000
Masukkan pengeluaran hari Sabtu (Rp): 250000
Masukkan pengeluaran hari Minggu (Rp): 50000

==================================================
             REKAPITULASI PENGELUARAN
==================================================
RINCIAN PENGELUARAN HARIAN:
Senin    : Rp 100,000.00
Selasa   : Rp 75,000.00
Rabu     : Rp 80,000.00
Kamis    : Rp 120