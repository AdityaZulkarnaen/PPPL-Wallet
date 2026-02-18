import org.junit.jupiter.api.Assertions;

public class KalkulatorTest {
    public static void main(String[] args) {
        Kalkulator k = new Kalkulator();
        k.setNumber1(6);
        k.setNumber2(7);
        int hasil = k.penjumlahan();
        System.out.println(hasil);
        Assertions.assertEquals(13, hasil);
    }
}
