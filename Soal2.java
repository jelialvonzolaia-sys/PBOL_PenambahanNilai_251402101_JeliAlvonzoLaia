public class Soal2 {

    // Simpan batas kelulusan dan rentang nilai kuis dalam konstanta supaya gampang disesuaikan kalau perlu
    private static final double BATAS_LULUS = 70.0;
    private static final int NILAI_MIN = 0;
    private static final int NILAI_MAX = 100;

    // Array nilai dibuat private final supaya isinya terlindungi di dalam objek
    private final int[] daftarNilai;

    public Soal2(int[] nilaiKuis) {
        // Tolak array yang null atau kosong supaya nanti tidak error pembagian nol saat hitung rata-rata
        if (nilaiKuis == null || nilaiKuis.length == 0) {
            throw new IllegalArgumentException("Daftar nilai kuis tidak boleh null atau kosong.");
        }

        // Salin ke array baru sambil cek rentang 0-100, jadi data objek aman meskipun array aslinya diubah di luar
        this.daftarNilai = new int[nilaiKuis.length];
        for (int i = 0; i < nilaiKuis.length; i++) {
            if (nilaiKuis[i] < NILAI_MIN || nilaiKuis[i] > NILAI_MAX) {
                throw new IllegalArgumentException("Nilai kuis harus antara 0 sampai 100, ditemukan: " + nilaiKuis[i]);
            }
            this.daftarNilai[i] = nilaiKuis[i];
        }
    }

    public double hitungRataRata() {
        // Jumlahkan semua nilai pakai perulangan for sesuai instruksi soal
        int total = 0;
        for (int i = 0; i < daftarNilai.length; i++) {
            total += daftarNilai[i];
        }
        // Ubah total ke double dulu sebelum dibagi, soalnya kalau int bagi int nanti angka di belakang koma hilang
        return (double) total / daftarNilai.length;
    }

    public int cariNilaiTertinggi() {
        // Elemen pertama dijadikan patokan awal, jadi tetap akurat walaupun semua nilainya kecil
        int tertinggi = daftarNilai[0];
        // Cek mulai indeks 1 dan perbarui kalau ada nilai yang lebih besar
        for (int i = 1; i < daftarNilai.length; i++) {
            if (daftarNilai[i] > tertinggi) {
                tertinggi = daftarNilai[i];
            }
        }
        return tertinggi;
    }

    public int cariNilaiTerendah() {
        // Sama seperti mencari nilai tertinggi, elemen pertama dipakai sebagai patokan awal terendah
        int terendah = daftarNilai[0];
        // Bandingkan satu per satu sisa elemennya untuk menemukan skor yang paling kecil
        for (int i = 1; i < daftarNilai.length; i++) {
            if (daftarNilai[i] < terendah) {
                terendah = daftarNilai[i];
            }
        }
        return terendah;
    }

    // Andi dinyatakan lulus kalau rata-ratanya minimal 70, kalau kurang berarti harus remedial
    public String tentukanStatus(double rataRata) {
        if (rataRata >= BATAS_LULUS) {
            return "Lulus";
        } else {
            return "Remedial";
        }
    }

    public void tampilkanHasil() {
        // Kumpulkan semua hasil hitungan dulu sebelum dicetak ke layar
        double rataRata = hitungRataRata();
        int tertinggi = cariNilaiTertinggi();
        int terendah = cariNilaiTerendah();
        String status = tentukanStatus(rataRata);

        // Spasi pada label diatur supaya posisi tanda titik dua sejajar persis seperti contoh soal
        System.out.println("Rata-rata      : " + rataRata);
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah : " + terendah);
        System.out.println("Status         : " + status);
    }

    public static void main(String[] args) {
        // Simpan kelima nilai kuis Andi sesuai data soal, lalu proses di dalam try-catch untuk jaga-jaga validasi
        int[] nilaiAndi = {70, 85, 90, 60, 75};
        try {
            Soal2 evaluasiAndi = new Soal2(nilaiAndi);
            evaluasiAndi.tampilkanHasil();
        } catch (IllegalArgumentException e) {
            System.err.println("Data nilai tidak valid: " + e.getMessage());
        }
    }
}
