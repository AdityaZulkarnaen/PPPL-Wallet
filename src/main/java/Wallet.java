import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Kelas Wallet untuk menyimpan kartu dan uang
 */
public class Wallet {
    private String owner;
    private List<String> kartuList;
    private Map<Integer, Integer> uangKertas; // denomination -> quantity
    private Map<Integer, Integer> uangKoin;   // denomination -> quantity

    public Wallet() {
        this.kartuList = new ArrayList<>();
        this.uangKertas = new HashMap<>();
        this.uangKoin = new HashMap<>();
    }

    public Wallet(String owner) {
        this();
        this.owner = owner;
    }

    // Getter dan Setter untuk owner
    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    // Fungsionalitas untuk kartu
    public void tambahKartu(String kartu) {
        if (kartu != null && !kartu.trim().isEmpty()) {
            kartuList.add(kartu);
        }
    }

    public boolean ambilKartu(String kartu) {
        return kartuList.remove(kartu);
    }

    public List<String> getKartuList() {
        return new ArrayList<>(kartuList); // Return copy untuk encapsulation
    }

    public int getJumlahKartu() {
        return kartuList.size();
    }

    // Fungsionalitas untuk uang kertas
    public void tambahUangKertas(int denominasi, int jumlah) {
        if (denominasi > 0 && jumlah > 0) {
            uangKertas.put(denominasi, uangKertas.getOrDefault(denominasi, 0) + jumlah);
        }
    }

    public boolean ambilUangKertas(int denominasi, int jumlah) {
        if (denominasi > 0 && jumlah > 0) {
            int currentAmount = uangKertas.getOrDefault(denominasi, 0);
            if (currentAmount >= jumlah) {
                if (currentAmount == jumlah) {
                    uangKertas.remove(denominasi);
                } else {
                    uangKertas.put(denominasi, currentAmount - jumlah);
                }
                return true;
            }
        }
        return false;
    }

    // Fungsionalitas untuk uang koin
    public void tambahUangKoin(int denominasi, int jumlah) {
        if (denominasi > 0 && jumlah > 0) {
            uangKoin.put(denominasi, uangKoin.getOrDefault(denominasi, 0) + jumlah);
        }
    }

    public boolean ambilUangKoin(int denominasi, int jumlah) {
        if (denominasi > 0 && jumlah > 0) {
            int currentAmount = uangKoin.getOrDefault(denominasi, 0);
            if (currentAmount >= jumlah) {
                if (currentAmount == jumlah) {
                    uangKoin.remove(denominasi);
                } else {
                    uangKoin.put(denominasi, currentAmount - jumlah);
                }
                return true;
            }
        }
        return false;
    }

    // Menampilkan total nilai uang di dompet
    public int getTotalUang() {
        int total = 0;

        // Hitung total uang kertas
        for (Map.Entry<Integer, Integer> entry : uangKertas.entrySet()) {
            total += entry.getKey() * entry.getValue();
        }

        // Hitung total uang koin
        for (Map.Entry<Integer, Integer> entry : uangKoin.entrySet()) {
            total += entry.getKey() * entry.getValue();
        }

        return total;
    }

    // Getter untuk debugging dan testing
    public Map<Integer, Integer> getUangKertas() {
        return new HashMap<>(uangKertas);
    }

    public Map<Integer, Integer> getUangKoin() {
        return new HashMap<>(uangKoin);
    }

    // Method untuk menampilkan detail uang
    public String getDetailUang() {
        StringBuilder detail = new StringBuilder();
        detail.append("Uang Kertas: ");
        if (uangKertas.isEmpty()) {
            detail.append("Tidak ada");
        } else {
            for (Map.Entry<Integer, Integer> entry : uangKertas.entrySet()) {
                detail.append(String.format("Rp %d (%d lembar) ", entry.getKey(), entry.getValue()));
            }
        }

        detail.append("\nUang Koin: ");
        if (uangKoin.isEmpty()) {
            detail.append("Tidak ada");
        } else {
            for (Map.Entry<Integer, Integer> entry : uangKoin.entrySet()) {
                detail.append(String.format("Rp %d (%d koin) ", entry.getKey(), entry.getValue()));
            }
        }

        return detail.toString();
    }

    // Method untuk mengosongkan dompet
    public void kosongkanDompet() {
        kartuList.clear();
        uangKertas.clear();
        uangKoin.clear();
    }
}
