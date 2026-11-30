package src;

// class induk abstrak untuk data obat
public abstract class Obat {
    private String kode;
    private String nama;
    private int stok;

    // Constructor
    public Obat(String kode, String nama, int stok) {
        this.kode = kode;
        this.nama = nama;
        setStok(stok);
    }

    // Setter Getter
    public String getKode() {
        return kode;
    }
    public void setKode(String kode) {
        this.kode = kode;
    }
    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public int getStok() {
        return stok;
    }

    //mencegah stok bernilai negatif
    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }

    //Polymorphism
    public abstract boolean butuhResep();
    public abstract int getBatasPerPasien();
    public abstract String getGolongan();

    @Override
    public String toString() {
        return kode + " - " + nama + " (" + getGolongan() + ", Stok: " + stok + ")";
    }
}