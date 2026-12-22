import java.util.Scanner;

public class Soal1 {

    // Harga dan diskon pakai tipe long dan angka bulat supaya aman kalau pesanannya banyak dan hitungannya pas
    private static final long HARGA_KOPI = 5000L;
    private static final long HARGA_TEH = 3000L;
    private static final long BATAS_DISKON = 50000L;
    private static final long PERSEN_DISKON = 10L;

    // Simpan jumlah pesanan sebagai private supaya nilainya tidak diubah sembarangan dari luar class
    private final int jumlahKopi;
    private final int jumlahTeh;

    // Cek jumlahnya di konstruktor supaya objek transaksi tidak pernah terbentuk dengan angka minus
    public Soal1(int jumlahKopi, int jumlahTeh) {
        if (jumlahKopi < 0 || jumlahTeh < 0) {
            throw new IllegalArgumentException("Jumlah kopi dan teh tidak boleh negatif.");
        }
        this.jumlahKopi = jumlahKopi;
        this.jumlahTeh = jumlahTeh;
    }

    // Total awal dihitung dari harga satuan masing-masing minuman dikali jumlah gelas yang dibeli
    public long hitungTotalHarga() {
        return (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);
    }

    public long hitungDiskon(long totalHarga) {
        // Pembeli baru dapat potongan 10% kalau total belanjanya sudah mencapai minimal Rp50.000
        if (totalHarga >= BATAS_DISKON) {
            return (totalHarga * PERSEN_DISKON) / 100L;
        } else {
            // Kalau masih di bawah Rp50.000, belum ada potongan harga
            return 0L;
        }
    }

    public void tampilkanStruk() {
        // Hitung total awal, diskon, lalu kurangi untuk dapat nominal yang harus dibayar
        long totalHarga = hitungTotalHarga();
        long diskon = hitungDiskon(totalHarga);
        long totalBayar = totalHarga - diskon;

        // Cetak format Rp tanpa pemisah ribuan supaya tampilannya sama persis seperti contoh di soal
        System.out.println("Total harga  : Rp" + totalHarga);
        System.out.println("Diskon       : Rp" + diskon);
        System.out.println("Total bayar  : Rp" + totalBayar);
    }

    // Method bantu ini memastikan input dari user benar-benar angka bulat dan tidak negatif
    private static int bacaJumlah(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);

            // Cek dulu apakah masih ada input, jaga-jaga kalau input dari file atau pipe tiba-tiba habis
            if (!input.hasNextLine()) {
                throw new IllegalStateException("Input berakhir sebelum data selesai dibaca.");
            }

            // Baca per baris lalu parse ke int supaya sisa tombol enter tidak nyangkut saat user salah ketik
            String teksInput = input.nextLine().trim();
            try {
                int nilai = Integer.parseInt(teksInput);
                // Tolak kalau angkanya minus, tapi kalau sudah 0 atau lebih langsung dikembalikan
                if (nilai < 0) {
                    System.out.println("Jumlah tidak boleh negatif. Silakan masukkan angka 0 atau lebih.");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                // Tangkap error parsing kalau user mengetik huruf atau simbol yang bukan angka
                System.out.println("Input harus berupa bilangan bulat yang valid. Silakan coba lagi.");
            }
        }
    }

    public static void main(String[] args) {
        // Pakai try-with-resources supaya Scanner otomatis ditutup begitu program selesai dipakai
        try (Scanner input = new Scanner(System.in)) {
            // Baca jumlah kopi dan teh, lalu buat objek transaksi untuk menampilkan struk
            int jumlahKopi = bacaJumlah(input, "Jumlah kopi  : ");
            int jumlahTeh = bacaJumlah(input, "Jumlah teh   : ");

            Soal1 transaksi = new Soal1(jumlahKopi, jumlahTeh);
            transaksi.tampilkanStruk();
        } catch (IllegalStateException | IllegalArgumentException e) {
            // Tangani kalau stream input terputus atau data transaksinya tidak valid
            System.err.println("Proses kasir dihentikan: " + e.getMessage());
        }
    }
}
