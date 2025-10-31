// Refactoring 4: Extract Interface
/**
 * Interface yang mendefinisikan kontrak untuk operasi perhitungan keuangan.
 * Setiap kelas yang mengimplementasikan interface ini harus menyediakan
 * logika untuk metode-metode perhitungan yang didefinisikan.
 */
public interface IHitungKeuangan {

    /** * Mengembalikan total jumlah dari item keuangan.
     * * @return Total jumlah.
     */
    double getTotalJumlah();

    /** * Menghitung dan mengembalikan rata-rata harian.
     * * @return Rata-rata harian.
     */
    double hitungRataRata();
// kscnskcnsk
    /** * Mengembalikan total pengeluaran hari Senin-Jumat.
     * * @return Total pengeluaran hari kerja.
     */
    double getTotalHariKerja();

    /** * Mengembalikan total pengeluaran hari Sabtu-Minggu.
     * * @return Total pengeluaran akhir pekan.
     */
    double getTotalAkhirMinggu();
}