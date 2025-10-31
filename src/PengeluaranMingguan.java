/**
 * Kelas konkret yang mengelola dan menghitung pengeluaran mingguan.
 * Kelas ini mewarisi {@link BaseKeuangan} dan mengimplementasikan {@link IHitungKeuangan}.
 * Ini menyediakan implementasi spesifik untuk perhitungan rata-rata,
 * total hari kerja, dan total akhir pekan.
 */
public class PengeluaranMingguan extends BaseKeuangan implements IHitungKeuangan {

    /**
     * Konstruktor untuk PengeluaranMingguan.
     * Meneruskan data pengeluaran harian ke superclass {@link BaseKeuangan}.
     * * @param pengeluaranHarian Array double berisi pengeluaran untuk 7 hari.
     */
    public PengeluaranMingguan(double[] pengeluaranHarian) {
        super(pengeluaranHarian);
    }

    /**
     * Mengimplementasikan metode dari {@link IHitungKeuangan}.
     * Mengembalikan total jumlah pengeluaran yang sudah dihitung di superclass.
     * * @return Total jumlah pengeluaran mingguan.
     */
    @Override
    public double getTotalJumlah() {
        return this.totalJumlah;
    }

    /**
     * Mengimplementasikan metode dari {@link IHitungKeuangan}.
     * Menghitung rata-rata pengeluaran harian selama seminggu.
     * (Implementasi Refactoring 2: Extract Method)
     * * @return Rata-rata pengeluaran harian (Total / 7).
     */
    @Override
    public double hitungRataRata() {
        if (JUMLAH_HARI_MINGGU == 0) return 0;
        return this.totalJumlah / JUMLAH_HARI_MINGGU;
    }

    /**
     * Mengimplementasikan metode dari {@link IHitungKeuangan}.
     * Menghitung total pengeluaran pada hari kerja (Senin-Jumat).
     * * @return Total pengeluaran dari hari index 0 hingga 4.
     */
    @Override
    public double getTotalHariKerja() {
        double total = 0;
        // Senin-Jumat: index 0-4
        for (int i = 0; i < JUMLAH_HARI_KERJA; i++) {
            total += getPengeluaranHarian()[i]; // Menggunakan getter dari superclass
        }
        return total;
    }

    /**
     * Mengimplementasikan metode dari {@link IHitungKeuangan}.
     * Menghitung total pengeluaran pada akhir pekan (Sabtu-Minggu).
     * * @return Total pengeluaran dari hari index 5 hingga 6.
     */
    @Override
    public double getTotalAkhirMinggu() {
        double total = 0;
        // Sabtu-Minggu: index 5-6
        for (int i = JUMLAH_HARI_KERJA; i < JUMLAH_HARI_MINGGU; i++) {
            total += getPengeluaranHarian()[i]; // Menggunakan getter dari superclass
        }
        return total;
    }
}