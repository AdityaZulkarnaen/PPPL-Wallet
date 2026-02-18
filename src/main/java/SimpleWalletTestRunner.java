/**
 * Simple test runner untuk menjalankan beberapa test cases dari WalletTest
 * Karena JUnit mungkin tidak tersedia di environment ini,
 * ini adalah implementasi manual untuk mendemonstrasikan testing
 */
public class SimpleWalletTestRunner {

    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("=== Running Wallet Tests ===\n");

        // Menjalankan berbagai test cases
        testConstructorAndOwner();
        testCardFunctionality();
        testPaperMoneyFunctionality();
        testCoinFunctionality();
        testTotalMoney();
        testInputValidation();
        testEmptyWallet();
        testEncapsulation();

        // Menampilkan hasil
        System.out.println("\n=== Test Results ===");
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed);
        System.out.println("Total Tests: " + (testsPassed + testsFailed));

        if (testsFailed == 0) {
            System.out.println("All tests PASSED! ✓");
        } else {
            System.out.println("Some tests FAILED! ✗");
        }
    }

    private static void testConstructorAndOwner() {
        System.out.println("Testing Constructor and Owner...");

        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet("John Doe");

        // Test default constructor
        assertEquals(null, wallet1.getOwner(), "Default constructor should have null owner");

        // Test parameterized constructor
        assertEquals("John Doe", wallet2.getOwner(), "Parameterized constructor should set owner");

        // Test setter
        wallet1.setOwner("Jane Smith");
        assertEquals("Jane Smith", wallet1.getOwner(), "Setter should update owner");

        System.out.println("✓ Constructor and Owner tests passed\n");
    }

    private static void testCardFunctionality() {
        System.out.println("Testing Card Functionality...");

        Wallet wallet = new Wallet();

        // Test adding cards
        wallet.tambahKartu("KTP");
        wallet.tambahKartu("SIM");
        assertEquals(2, wallet.getJumlahKartu(), "Should have 2 cards");

        // Test card list content
        assertTrue(wallet.getKartuList().contains("KTP"), "Should contain KTP");
        assertTrue(wallet.getKartuList().contains("SIM"), "Should contain SIM");

        // Test removing existing card
        assertTrue(wallet.ambilKartu("KTP"), "Should successfully remove KTP");
        assertEquals(1, wallet.getJumlahKartu(), "Should have 1 card after removal");

        // Test removing non-existing card
        assertFalse(wallet.ambilKartu("Kartu Tidak Ada"), "Should fail to remove non-existing card");

        // Test invalid input
        wallet.tambahKartu(null);
        wallet.tambahKartu("");
        wallet.tambahKartu("   ");
        assertEquals(1, wallet.getJumlahKartu(), "Should not add invalid cards");

        System.out.println("✓ Card functionality tests passed\n");
    }

    private static void testPaperMoneyFunctionality() {
        System.out.println("Testing Paper Money Functionality...");

        Wallet wallet = new Wallet();

        // Test adding paper money
        wallet.tambahUangKertas(100000, 2);
        wallet.tambahUangKertas(50000, 3);

        assertEquals(2, (int) wallet.getUangKertas().get(100000), "Should have 2 pieces of 100k");
        assertEquals(3, (int) wallet.getUangKertas().get(50000), "Should have 3 pieces of 50k");

        // Test taking paper money
        assertTrue(wallet.ambilUangKertas(100000, 1), "Should successfully take money");
        assertEquals(1, (int) wallet.getUangKertas().get(100000), "Should have 1 piece left");

        // Test taking more than available
        assertFalse(wallet.ambilUangKertas(100000, 5), "Should fail to take more than available");

        System.out.println("✓ Paper money functionality tests passed\n");
    }

    private static void testCoinFunctionality() {
        System.out.println("Testing Coin Functionality...");

        Wallet wallet = new Wallet();

        // Test adding coins
        wallet.tambahUangKoin(1000, 5);
        wallet.tambahUangKoin(500, 8);

        assertEquals(5, (int) wallet.getUangKoin().get(1000), "Should have 5 coins of 1000");
        assertEquals(8, (int) wallet.getUangKoin().get(500), "Should have 8 coins of 500");

        // Test taking coins
        assertTrue(wallet.ambilUangKoin(1000, 2), "Should successfully take coins");
        assertEquals(3, (int) wallet.getUangKoin().get(1000), "Should have 3 coins left");

        System.out.println("✓ Coin functionality tests passed\n");
    }

    private static void testTotalMoney() {
        System.out.println("Testing Total Money Calculation...");

        Wallet wallet = new Wallet();

        // Test empty wallet
        assertEquals(0, wallet.getTotalUang(), "Empty wallet should have 0 total");

        // Add money and test total
        wallet.tambahUangKertas(100000, 2); // 200,000
        wallet.tambahUangKertas(50000, 1);  // 50,000
        wallet.tambahUangKoin(1000, 5);     // 5,000
        wallet.tambahUangKoin(500, 10);     // 5,000

        assertEquals(260000, wallet.getTotalUang(), "Total should be 260,000");

        System.out.println("✓ Total money calculation tests passed\n");
    }

    private static void testInputValidation() {
        System.out.println("Testing Input Validation...");

        Wallet wallet = new Wallet();

        // Test invalid money inputs
        wallet.tambahUangKertas(-1000, 5);
        wallet.tambahUangKertas(0, 5);
        wallet.tambahUangKertas(1000, -1);
        wallet.tambahUangKertas(1000, 0);

        assertEquals(0, wallet.getTotalUang(), "Should not add invalid money");

        System.out.println("✓ Input validation tests passed\n");
    }

    private static void testEmptyWallet() {
        System.out.println("Testing Empty Wallet Functionality...");

        Wallet wallet = new Wallet();

        // Add some items
        wallet.tambahKartu("KTP");
        wallet.tambahUangKertas(100000, 1);
        wallet.tambahUangKoin(1000, 5);

        // Clear wallet
        wallet.kosongkanDompet();

        assertEquals(0, wallet.getJumlahKartu(), "Should have no cards");
        assertEquals(0, wallet.getTotalUang(), "Should have no money");
        assertTrue(wallet.getUangKertas().isEmpty(), "Paper money should be empty");
        assertTrue(wallet.getUangKoin().isEmpty(), "Coins should be empty");

        System.out.println("✓ Empty wallet tests passed\n");
    }

    private static void testEncapsulation() {
        System.out.println("Testing Encapsulation...");

        Wallet wallet = new Wallet();
        wallet.tambahKartu("KTP");
        wallet.tambahUangKertas(100000, 1);

        // Get collections and modify them
        wallet.getKartuList().clear();
        wallet.getUangKertas().clear();

        // Original should not be affected
        assertEquals(1, wallet.getJumlahKartu(), "Card list should not be affected");
        assertEquals(100000, wallet.getTotalUang(), "Money should not be affected");

        System.out.println("✓ Encapsulation tests passed\n");
    }

    // Helper assertion methods
    private static void assertEquals(Object expected, Object actual, String message) {
        if ((expected == null && actual == null) ||
            (expected != null && expected.equals(actual))) {
            testsPassed++;
        } else {
            testsFailed++;
            System.out.println("FAIL: " + message +
                             " (Expected: " + expected + ", Actual: " + actual + ")");
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (condition) {
            testsPassed++;
        } else {
            testsFailed++;
            System.out.println("FAIL: " + message + " (Expected: true, Actual: false)");
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (!condition) {
            testsPassed++;
        } else {
            testsFailed++;
            System.out.println("FAIL: " + message + " (Expected: false, Actual: true)");
        }
    }
}
