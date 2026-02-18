/**
 * Demo class untuk menunjukkan fungsionalitas Wallet
 */
public class WalletDemo {
    public static void main(String[] args) {
        System.out.println("=== Demo Kelas Wallet ===\n");

        // Membuat wallet baru
        Wallet wallet = new Wallet();
        wallet.setOwner("Budi Santoso");

        System.out.println("1. Owner: " + wallet.getOwner());

        // Demo fungsionalitas kartu
        System.out.println("\n2. Demo Kartu:");
        wallet.tambahKartu("KTP");
        wallet.tambahKartu("SIM");
        wallet.tambahKartu("Kartu ATM BCA");
        wallet.tambahKartu("Kartu Kredit");

        System.out.println("Jumlah kartu: " + wallet.getJumlahKartu());
        System.out.println("Daftar kartu: " + wallet.getKartuList());

        wallet.ambilKartu("SIM");
        System.out.println("Setelah mengambil SIM: " + wallet.getKartuList());

        // Demo fungsionalitas uang kertas
        System.out.println("\n3. Demo Uang Kertas:");
        wallet.tambahUangKertas(100000, 3); // 3 lembar 100rb
        wallet.tambahUangKertas(50000, 2);  // 2 lembar 50rb
        wallet.tambahUangKertas(20000, 5);  // 5 lembar 20rb

        System.out.println("Detail uang kertas: " + wallet.getUangKertas());
        System.out.println("Mengambil 1 lembar 100rb: " + wallet.ambilUangKertas(100000, 1));
        System.out.println("Detail setelah diambil: " + wallet.getUangKertas());

        // Demo fungsionalitas uang koin
        System.out.println("\n4. Demo Uang Koin:");
        wallet.tambahUangKoin(1000, 10); // 10 koin 1000
        wallet.tambahUangKoin(500, 15);  // 15 koin 500
        wallet.tambahUangKoin(200, 8);   // 8 koin 200

        System.out.println("Detail uang koin: " + wallet.getUangKoin());
        System.out.println("Mengambil 5 koin 500: " + wallet.ambilUangKoin(500, 5));
        System.out.println("Detail setelah diambil: " + wallet.getUangKoin());

        // Demo total uang
        System.out.println("\n5. Total Uang di Dompet:");
        System.out.println("Total: Rp " + wallet.getTotalUang());

        // Demo detail lengkap
        System.out.println("\n6. Detail Lengkap Uang:");
        System.out.println(wallet.getDetailUang());

        // Demo error cases
        System.out.println("\n7. Test Error Cases:");
        System.out.println("Mengambil uang yang tidak cukup (100rb, 5 lembar): " +
                          wallet.ambilUangKertas(100000, 5));
        System.out.println("Mengambil kartu yang tidak ada: " +
                          wallet.ambilKartu("Kartu Tidak Ada"));

        // Demo kosongkan dompet
        System.out.println("\n8. Mengosongkan Dompet:");
        wallet.kosongkanDompet();
        System.out.println("Jumlah kartu setelah dikosongkan: " + wallet.getJumlahKartu());
        System.out.println("Total uang setelah dikosongkan: Rp " + wallet.getTotalUang());

        System.out.println("\n=== Demo Selesai ===");
    }
}
