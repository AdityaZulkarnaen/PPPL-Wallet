import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import java.util.List;
import java.util.Map;

@DisplayName("Wallet Class Unit Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class WalletTest {

    private Wallet wallet;
    private Wallet walletWithOwner;

    // ===================== TEST LIFE CYCLE =====================

    @BeforeAll
    static void initAll() {
        System.out.println("=== [BeforeAll] Memulai semua unit test Wallet ===");
    }

    @BeforeEach
    void setUp() {
        wallet = new Wallet();
        walletWithOwner = new Wallet("John Doe");
        System.out.println("[BeforeEach] Membuat instance Wallet baru untuk setiap test");
    }

    @AfterEach
    void tearDown() {
        wallet.kosongkanDompet();
        System.out.println("[AfterEach] Mengosongkan dompet setelah setiap test");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("=== [AfterAll] Semua unit test Wallet selesai dijalankan ===");
    }

    // ===================== TEST METHODS (menggunakan @Order) =====================

    @Test
    @Order(1)
    @DisplayName("Test Constructor dan Set Owner")
    void testConstructorDanSetOwner() {
        // Test default constructor
        Assertions.assertNull(wallet.getOwner(), "Owner should be null for default constructor");

        // Test constructor with owner
        Assertions.assertEquals("John Doe", walletWithOwner.getOwner(), "Owner should be set correctly");

        // Test setter
        wallet.setOwner("Jane Smith");
        Assertions.assertEquals("Jane Smith", wallet.getOwner(), "Owner should be updated correctly");
    }

    @Test
    @Order(2)
    @DisplayName("Test Fungsionalitas Kartu - Menambah dan Mengambil")
    void testFungsionalitasKartu() {
        // Test menambah kartu
        wallet.tambahKartu("KTP");
        wallet.tambahKartu("SIM");
        wallet.tambahKartu("Kartu Kredit");

        Assertions.assertEquals(3, wallet.getJumlahKartu(), "Should have 3 cards");

        List<String> kartuList = wallet.getKartuList();
        Assertions.assertTrue(kartuList.contains("KTP"), "Should contain KTP");
        Assertions.assertTrue(kartuList.contains("SIM"), "Should contain SIM");
        Assertions.assertTrue(kartuList.contains("Kartu Kredit"), "Should contain Kartu Kredit");

        // Test mengambil kartu yang ada
        boolean berhasilAmbil = wallet.ambilKartu("SIM");
        Assertions.assertTrue(berhasilAmbil, "Should successfully remove existing card");
        Assertions.assertEquals(2, wallet.getJumlahKartu(), "Should have 2 cards after removal");
        Assertions.assertFalse(wallet.getKartuList().contains("SIM"), "Should not contain SIM after removal");

        // Test mengambil kartu yang tidak ada
        boolean gagalAmbil = wallet.ambilKartu("Kartu Tidak Ada");
        Assertions.assertFalse(gagalAmbil, "Should fail to remove non-existing card");
        Assertions.assertEquals(2, wallet.getJumlahKartu(), "Card count should remain same");
    }

    @Test
    @Order(3)
    @DisplayName("Test Validasi Input Kartu")
    void testValidasiInputKartu() {
        int initialCount = wallet.getJumlahKartu();

        // Test null input
        wallet.tambahKartu(null);
        Assertions.assertEquals(initialCount, wallet.getJumlahKartu(), "Should not add null card");

        // Test empty string
        wallet.tambahKartu("");
        Assertions.assertEquals(initialCount, wallet.getJumlahKartu(), "Should not add empty card");

        // Test whitespace only
        wallet.tambahKartu("   ");
        Assertions.assertEquals(initialCount, wallet.getJumlahKartu(), "Should not add whitespace-only card");
    }

    @Test
    @Order(4)
    @DisplayName("Test Fungsionalitas Uang Kertas")
    void testFungsionalitasUangKertas() {
        // Test menambah uang kertas
        wallet.tambahUangKertas(100000, 2); // 2 lembar 100rb
        wallet.tambahUangKertas(50000, 3);  // 3 lembar 50rb
        wallet.tambahUangKertas(100000, 1); // 1 lembar 100rb lagi

        Map<Integer, Integer> uangKertas = wallet.getUangKertas();
        Assertions.assertEquals(3, (int) uangKertas.get(100000), "Should have 3 pieces of 100k notes");
        Assertions.assertEquals(3, (int) uangKertas.get(50000), "Should have 3 pieces of 50k notes");

        // Test mengambil uang kertas
        boolean berhasilAmbil = wallet.ambilUangKertas(100000, 2);
        Assertions.assertTrue(berhasilAmbil, "Should successfully take money");
        Assertions.assertEquals(1, (int) wallet.getUangKertas().get(100000), "Should have 1 piece of 100k left");

        // Test mengambil lebih dari yang ada
        boolean gagalAmbil = wallet.ambilUangKertas(50000, 5);
        Assertions.assertFalse(gagalAmbil, "Should fail to take more than available");
        Assertions.assertEquals(3, (int) wallet.getUangKertas().get(50000), "Amount should remain unchanged");

        // Test mengambil semua
        boolean ambilSemua = wallet.ambilUangKertas(50000, 3);
        Assertions.assertTrue(ambilSemua, "Should successfully take all notes");
        Assertions.assertNull(wallet.getUangKertas().get(50000), "Should remove denomination when empty");
    }

    @Test
    @Order(5)
    @DisplayName("Test Fungsionalitas Uang Koin")
    void testFungsionalitasUangKoin() {
        // Test menambah uang koin
        wallet.tambahUangKoin(1000, 5); // 5 koin 1000
        wallet.tambahUangKoin(500, 8);  // 8 koin 500
        wallet.tambahUangKoin(1000, 2); // 2 koin 1000 lagi

        Map<Integer, Integer> uangKoin = wallet.getUangKoin();
        Assertions.assertEquals(7, (int) uangKoin.get(1000), "Should have 7 coins of 1000");
        Assertions.assertEquals(8, (int) uangKoin.get(500), "Should have 8 coins of 500");

        // Test mengambil uang koin
        boolean berhasilAmbil = wallet.ambilUangKoin(1000, 3);
        Assertions.assertTrue(berhasilAmbil, "Should successfully take coins");
        Assertions.assertEquals(4, (int) wallet.getUangKoin().get(1000), "Should have 4 coins of 1000 left");

        // Test mengambil lebih dari yang ada
        boolean gagalAmbil = wallet.ambilUangKoin(500, 10);
        Assertions.assertFalse(gagalAmbil, "Should fail to take more than available");

        // Test mengambil semua
        boolean ambilSemua = wallet.ambilUangKoin(500, 8);
        Assertions.assertTrue(ambilSemua, "Should successfully take all coins");
        Assertions.assertNull(wallet.getUangKoin().get(500), "Should remove denomination when empty");
    }

    @Test
    @Order(6)
    @DisplayName("Test Validasi Input Uang")
    void testValidasiInputUang() {
        Map<Integer, Integer> initialKertas = wallet.getUangKertas();
        Map<Integer, Integer> initialKoin = wallet.getUangKoin();

        // Test denominasi negatif atau nol
        wallet.tambahUangKertas(-1000, 5);
        wallet.tambahUangKertas(0, 5);
        wallet.tambahUangKoin(-500, 3);
        wallet.tambahUangKoin(0, 3);

        Assertions.assertEquals(initialKertas.size(), wallet.getUangKertas().size(),
            "Should not add negative or zero denomination");
        Assertions.assertEquals(initialKoin.size(), wallet.getUangKoin().size(),
            "Should not add negative or zero denomination");

        // Test jumlah negatif atau nol
        wallet.tambahUangKertas(10000, -1);
        wallet.tambahUangKertas(10000, 0);
        wallet.tambahUangKoin(1000, -1);
        wallet.tambahUangKoin(1000, 0);

        Assertions.assertEquals(initialKertas.size(), wallet.getUangKertas().size(),
            "Should not add negative or zero quantity");
        Assertions.assertEquals(initialKoin.size(), wallet.getUangKoin().size(),
            "Should not add negative or zero quantity");
    }

    @Test
    @Order(7)
    @DisplayName("Test Menghitung Total Uang")
    void testMenghitungTotalUang() {
        // Test dompet kosong
        Assertions.assertEquals(0, wallet.getTotalUang(), "Empty wallet should have 0 total");

        // Tambah uang kertas dan koin
        wallet.tambahUangKertas(100000, 2); // 200,000
        wallet.tambahUangKertas(50000, 1);  // 50,000
        wallet.tambahUangKoin(1000, 5);     // 5,000
        wallet.tambahUangKoin(500, 10);     // 5,000

        int expectedTotal = 200000 + 50000 + 5000 + 5000;
        Assertions.assertEquals(expectedTotal, wallet.getTotalUang(),
            "Total should be sum of all money");

        // Test setelah mengambil uang
        wallet.ambilUangKertas(50000, 1);   // -50,000
        wallet.ambilUangKoin(500, 5);       // -2,500

        int newExpectedTotal = expectedTotal - 50000 - 2500;
        Assertions.assertEquals(newExpectedTotal, wallet.getTotalUang(),
            "Total should be updated after taking money");
    }

    @Test
    @Order(8)
    @DisplayName("Test Get Detail Uang")
    void testGetDetailUang() {
        // Test dompet kosong
        String detailKosong = wallet.getDetailUang();
        Assertions.assertTrue(detailKosong.contains("Tidak ada"), "Should show 'Tidak ada' for empty wallet");

        // Tambah uang
        wallet.tambahUangKertas(100000, 2);
        wallet.tambahUangKoin(1000, 5);

        String detail = wallet.getDetailUang();
        Assertions.assertTrue(detail.contains("100000"), "Should contain denomination");
        Assertions.assertTrue(detail.contains("2"), "Should contain quantity");
        Assertions.assertTrue(detail.contains("1000"), "Should contain coin denomination");
        Assertions.assertTrue(detail.contains("5"), "Should contain coin quantity");
    }

    @Test
    @Order(9)
    @DisplayName("Test Kosongkan Dompet")
    void testKosongkanDompet() {
        // Tambah beberapa item
        wallet.tambahKartu("KTP");
        wallet.tambahKartu("SIM");
        wallet.tambahUangKertas(100000, 2);
        wallet.tambahUangKoin(1000, 5);

        // Pastikan ada isinya
        Assertions.assertTrue(wallet.getJumlahKartu() > 0, "Should have cards before clearing");
        Assertions.assertTrue(wallet.getTotalUang() > 0, "Should have money before clearing");

        // Kosongkan dompet
        wallet.kosongkanDompet();

        // Pastikan kosong
        Assertions.assertEquals(0, wallet.getJumlahKartu(), "Should have no cards after clearing");
        Assertions.assertEquals(0, wallet.getTotalUang(), "Should have no money after clearing");
        Assertions.assertTrue(wallet.getUangKertas().isEmpty(), "Paper money map should be empty");
        Assertions.assertTrue(wallet.getUangKoin().isEmpty(), "Coin map should be empty");
    }

    @Test
    @Order(10)
    @DisplayName("Test Encapsulation - List Kartu")
    void testEncapsulationListKartu() {
        wallet.tambahKartu("KTP");
        wallet.tambahKartu("SIM");

        List<String> kartuList = wallet.getKartuList();

        // Modifikasi list yang dikembalikan
        kartuList.add("Kartu Baru");
        kartuList.remove("KTP");

        // Pastikan list asli tidak terpengaruh
        Assertions.assertEquals(2, wallet.getJumlahKartu(),
            "Original list should not be affected by external modifications");
        Assertions.assertTrue(wallet.getKartuList().contains("KTP"),
            "Original card should still exist");
        Assertions.assertFalse(wallet.getKartuList().contains("Kartu Baru"),
            "New card should not exist in original list");
    }

    @Test
    @Order(11)
    @DisplayName("Test Encapsulation - Map Uang")
    void testEncapsulationMapUang() {
        wallet.tambahUangKertas(100000, 2);
        wallet.tambahUangKoin(1000, 5);

        Map<Integer, Integer> uangKertas = wallet.getUangKertas();
        Map<Integer, Integer> uangKoin = wallet.getUangKoin();

        // Modifikasi map yang dikembalikan
        uangKertas.put(50000, 10);
        uangKoin.put(500, 20);
        uangKertas.remove(100000);

        // Pastikan map asli tidak terpengaruh
        Assertions.assertFalse(wallet.getUangKertas().containsKey(50000),
            "Original map should not be affected by external modifications");
        Assertions.assertTrue(wallet.getUangKertas().containsKey(100000),
            "Original denomination should still exist");
        Assertions.assertFalse(wallet.getUangKoin().containsKey(500),
            "New coin denomination should not exist in original map");
    }

    @Test
    @Order(12)
    @DisplayName("Test Multiple Operations Integration")
    void testMultipleOperationsIntegration() {
        // Set owner
        wallet.setOwner("Test User");

        // Tambah berbagai item
        wallet.tambahKartu("KTP");
        wallet.tambahKartu("SIM");
        wallet.tambahKartu("Kartu ATM");

        wallet.tambahUangKertas(100000, 3);
        wallet.tambahUangKertas(50000, 2);
        wallet.tambahUangKoin(1000, 10);
        wallet.tambahUangKoin(500, 8);

        // Test semua assertion yang berbeda
        Assertions.assertEquals("Test User", wallet.getOwner());
        Assertions.assertEquals(3, wallet.getJumlahKartu());
        Assertions.assertNotNull(wallet.getKartuList());
        Assertions.assertNotEquals(0, wallet.getTotalUang());
        Assertions.assertTrue(wallet.getTotalUang() > 300000);
        Assertions.assertFalse(wallet.getKartuList().isEmpty());

        // Test beberapa operasi berturut-turut
        boolean[] results = new boolean[4];
        results[0] = wallet.ambilKartu("SIM");
        results[1] = wallet.ambilUangKertas(50000, 1);
        results[2] = wallet.ambilUangKoin(1000, 5);
        results[3] = wallet.ambilKartu("Kartu Tidak Ada");

        Assertions.assertArrayEquals(new boolean[]{true, true, true, false}, results,
            "Operations should return expected results");

        // Final state assertions
        Assertions.assertEquals(2, wallet.getJumlahKartu());
        Assertions.assertEquals(3, (int) wallet.getUangKertas().get(100000));
        Assertions.assertEquals(1, (int) wallet.getUangKertas().get(50000));
        Assertions.assertEquals(5, (int) wallet.getUangKoin().get(1000));
    }
}
