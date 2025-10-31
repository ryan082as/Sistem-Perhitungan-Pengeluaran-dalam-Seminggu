import java.util.Scanner;

/**
 * Kelas utama (entry point) untuk aplikasi Sistem Perhitungan Pengeluaran Mingguan.
 * Kelas ini bertanggung jawab untuk:
 * 1. Menangani input pengguna melalui konsol.
 * 2. Menginstansiasi objek {@link PengeluaranMingguan}.
 * 3. Menampilkan hasil rekapitulasi pengeluaran.
 */
public class MainProgram {

    /**
     * Metode helper statis untuk mengambil input pengeluaran harian dari pengguna.
     * Metode ini juga melakukan validasi input (harus angka dan tidak boleh negatif).
     * * @param input Objek {@link Scanner} untuk membaca input dari konsol.
     * @return Sebuah array double dengan 7 elemen yang berisi pengeluaran harian.
     */
    private static double[] getInputPengeluaran(Scanner input) {
        double[] data = new double[BaseKeuangan.JUMLAH_HARI_MINGGU];
        System.out.println("\n--- Masukkan Pengeluaran ---");

        for (int i = 0; i < BaseKeuangan.JUMLAH_HARI_MINGGU; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.print("Masukkan pengeluaran hari " + BaseKeuangan.NAMA_HARI[i] + " (Rp): ");

                if (input.hasNextDouble()) {
                    // Refactoring 3: Inline Variable (pengeluaranInput di-inline)
                    double pengeluaran = input.nextDouble();

                    if (pengeluaran < 0) {
                        System.out.println("Peringatan: Pengeluaran tidak boleh negatif.");
                    } else {
                        data[i] = pengeluaran;
                        valid = true;
                    }
                } else {
                    System.out.println("Input salah. Mohon masukkan angka yang valid.");
                    input.next(); // Membersihkan buffer scanner
                }
            }
        }
        return data;
    }

    /**
     * Metode helper statis untuk menampilkan hasil perhitungan pengeluaran.
     * Metode ini menerima objek {@link PengeluaranMingguan} dan menampilkan
     * rincian harian, total, rata-rata, total hari kerja, dan total akhir pekan.
     * * @param laporan Objek {@link PengeluaranMingguan} yang sudah diproses
     * dan berisi data pengeluaran.
     */
    private static void tampilkanHasil(PengeluaranMingguan laporan) {
        // Output menggunakan Interface IHitungKeuangan untuk fleksibilitas
        IHitungKeuangan perhitungan = laporan;

        System.out.println("\n==================================================");
        System.out.println("             REKAPITULASI PENGELUARAN");
        System.out.println("==================================================");

        System.out.println("RINCIAN PENGELUARAN HARIAN:");
        // Refactoring 6: Menggunakan Getter dari superclass
        double[] harian = laporan.getPengeluaranHarian();

        for (int i = 0; i < BaseKeuangan.JUMLAH_HARI_MINGGU; i++) {
            System.out.printf("%-8s : Rp %,.2f%n", BaseKeuangan.NAMA_HARI[i], harian[i]);
        }

        System.out.println("--------------------------------------------------");
        // Refactoring 1: Nama metode dan output sudah berubah (totalJumlah)
        System.out.printf("Total Pengeluaran Minggu Ini : Rp %,.2f%n", perhitungan.getTotalJumlah());
        System.out.printf("Rata-rata Pengeluaran Harian : Rp %,.2f%n", perhitungan.hitungRataRata());
        System.out.println("==================================================");

        // Menampilkan total pengeluaran berdasarkan kategori hari
        System.out.println("--------------------------------------------------");
        System.out.printf("Total Pengeluaran Senin-Jumat : Rp %,.2f%n", perhitungan.getTotalHariKerja());
        System.out.printf("Total Pengeluaran Sabtu-Minggu : Rp %,.2f%n", perhitungan.getTotalAkhirMinggu());

        System.out.println("==================================================");
    }

    /**
     * Metode main (entry point) aplikasi.
     * Mengatur alur program: menampilkan judul, mengambil input,
     * memproses data, dan menampilkan hasil.
     * * @param args Argumen baris perintah (tidak digunakan dalam program ini).
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println("  SISTEM PERHITUNGAN PENGELUARAN DALAM SEMINGGU");
        System.out.println("==================================================");

        // 1. INPUT
        double[] dataPengeluaran = getInputPengeluaran(input);

        // 2. PROSES (Instansiasi Subclass)
        PengeluaranMingguan laporanMingguan = new PengeluaranMingguan(dataPengeluaran);

        // 3. OUTPUT
        tampilkanHasil(laporanMingguan);

        input.close();
    }
}