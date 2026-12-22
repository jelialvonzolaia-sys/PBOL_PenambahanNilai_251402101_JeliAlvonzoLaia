public class Soal3 {

    // Simpan aturan tarif parkir Pak Joko dalam konstanta supaya angkanya jelas dan terpusat
    private static final int TARIF_JAM_PERTAMA = 3000;
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    private static final int BIAYA_MAKSIMAL = 15000;

    public static int hitungBiaya(int jam) {
        // Tolak kalau jam parkirnya minus, dan kalau 0 jam langsung kembalikan 0 karena belum terhitung parkir
        if (jam < 0) {
            throw new IllegalArgumentException("Durasi parkir tidak boleh negatif: " + jam);
        }
        if (jam == 0) {
            return 0;
        }

        // Hitung pakai long dulu supaya perkaliannya tidak overflow kalau nanti ada input jam yang sangat besar
        long biaya;
        // Parkir 1 jam cukup kena tarif awal Rp3.000, selebihnya ditambah Rp2.000 per jam berikutnya
        if (jam == 1) {
            biaya = TARIF_JAM_PERTAMA;
        } else {
            biaya = (long) TARIF_JAM_PERTAMA + (long) (jam - 1) * TARIF_JAM_BERIKUTNYA;
        }

        // Batasi maksimal Rp15.000 per hari supaya biayanya tidak terus naik melebihi tarif harian
        if (biaya > BIAYA_MAKSIMAL) {
            return BIAYA_MAKSIMAL;
        } else {
            return (int) biaya;
        }
    }

    public static void main(String[] args) {
        // Simpan durasi ketiga motor dalam array, lalu panggil method hitungBiaya lewat loop supaya tidak diulang-ulang
        int[] durasiMotor = {1, 4, 10};
        // Pakai long untuk total pendapatan supaya aman menampung akumulasi biaya
        long totalPendapatan = 0L;

        try {
            for (int i = 0; i < durasiMotor.length; i++) {
                int jam = durasiMotor[i];
                int biaya = hitungBiaya(jam);
                totalPendapatan += biaya;

                // Format %-17s dipakai supaya titik dua tetap rata untuk durasi 1 digit maupun 2 digit
                String label = "Motor " + (i + 1) + " (" + jam + " jam)";
                System.out.println(String.format("%-17s: Rp%d", label, biaya));
            }
            System.out.println(String.format("%-17s: Rp%d", "Total pendapatan", totalPendapatan));
        } catch (IllegalArgumentException e) {
            // Tangkap error jika sewaktu-waktu ada durasi parkir negatif yang masuk ke daftar
            System.err.println("Perhitungan parkir gagal: " + e.getMessage());
        }
    }
}
