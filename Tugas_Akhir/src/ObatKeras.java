package src;

// Subclass kedua dari class Obat
public class ObatKeras extends Obat {
    public static final int BATAS_OBAT_KERAS = 10;

    public ObatKeras(String kode, String nama, int stok) {
        super(kode, nama, stok);
    }

    // Polymorphism (aturan khusus obat keras)
    @Override
    public boolean butuhResep() {
        return true;
    }

    @Override
    public int getBatasPerPasien() {
        return BATAS_OBAT_KERAS;
    }

    @Override
    public String getGolongan() {
        return "Keras";
    }
}