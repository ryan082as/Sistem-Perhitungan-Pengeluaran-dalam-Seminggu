/**
 * Kelas abstrak dasar untuk entitas keuangan yang menangani pengeluaran harian.
 * Kelas ini menyediakan penyimpanan data, konstanta umum, dan perhitungan total dasar.
 * Ini adalah hasil dari Refactoring 7: Extract Superclass.
 */
public abstract class BaseKeuangan {

    // Refactoring 5: Introduce Constant
    /** Konstanta untuk jumlah total hari dalam seminggu. */
    protected static final int JUMLAH_HARI_MINGGU = 7;
    /** Konstanta untuk jumlah hari kerja (Senin-Jumat). */
    protected static final int JUMLAH_HARI_KERJA = 5;
    /** Konstanta untuk jumlah hari akhir pekan (Sabtu-Minggu). */
    protected static final int JUMLAH_HARI_AKHIR_MINGGU = 2;
    /** Array string yang menyimpan nama-nama hari dalam seminggu. */
    protected static final String[] NAMA_HARI = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu"};

    // Refactoring 6: Encapsulate Field
    /** Menyimpan data pengeluaran harian sebagai array double. */
    private double[] pengeluaranHarian;

    // Refactoring 1: Rename (dari totalPengeluaran)
    /** Menyimpan total jumlah dari semua pengeluaran. */
    protected double totalJumlah;

    /**
     * Konstruktor untuk BaseKeuangan.
     * * @param pengeluaranHarian Array double berisi pengeluaran untuk 7 hari.
     */
    public BaseKeuangan(double[] pengeluaranHarian) {
        this.pengeluaranHarian = pengeluaranHarian;
        hitungTotal(); // Hitung total saat objek dibuat
    }

    /**
     * Mendapatkan array data pengeluaran harian.
     * * @return Array double dari pengeluaran harian.
     */
    public double[] getPengeluaranHarian() {
        return pengeluaranHarian;
    }

    /**
     * Metode privat untuk menghitung total pengeluaran dari array harian
     * dan menyimpannya di field {@code totalJumlah}.
     */
    private void hitungTotal() {
        this.totalJumlah = 0;
        for (double p : this.pengeluaranHarian) {
            this.totalJumlah += p;
        }
    }

    // Metode abstrak yang harus diimplementasikan oleh subclass

    /**
     * Metode abstrak untuk menghitung rata-rata pengeluaran.
     * * @return Rata-rata pengeluaran.
     */
    public abstract double hitungRataRata();

    /**
     * Metode abstrak untuk mendapatkan total jumlah pengeluaran.
     * * @return Total jumlah pengeluaran.
     */
    public abstract double getTotalJumlah();

    /**
     * Metode abstrak untuk menghitung total pengeluaran pada hari kerja (Senin-Jumat).
     * * @return Total pengeluaran hari kerja.
     */
    public abstract double getTotalHariKerja();

    /**
     * Metode abstrak untuk menghitung total pengeluaran pada akhir pekan (Sabtu-Minggu).
     * * @return Total pengeluaran akhir pekan.
     */
    public abstract double getTotalAkhirMinggu();
}