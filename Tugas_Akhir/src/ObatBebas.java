package src;
// Subclass pertama dari class obat
public class ObatBebas extends Obat {
    public static final int BATAS_OBAT_BEBAS = 30;
    public ObatBebas(String kode, String nama, int stok) {
        super(kode, nama, stok);
    }

    // Polymorphism (aturan khusus obat bebas)
    @Override
    public boolean butuhResep() {
        return false;
    }

    @Override
    public int getBatasPerPasien() {
        return BATAS_OBAT_BEBAS;
    }

    @Override
    public String getGolongan() {
        return "Bebas";
    }
}