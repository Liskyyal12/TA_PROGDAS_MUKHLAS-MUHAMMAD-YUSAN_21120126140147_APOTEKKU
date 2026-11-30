package src;

// UDT & Encapsulation
// tipe data untuk menyimpan data pasien
public class Pasien {
    private String nomorAntrian;
    private String nama;
    private boolean membawaResep;
    private Obat obat;
    private int jumlah;
    private String status;
    private String keterangan;

    public Pasien(String nomorAntrian, String nama, boolean membawaResep, Obat obat, int jumlah) {
        this.nomorAntrian = nomorAntrian;
        this.nama = nama;
        this.membawaResep = membawaResep;
        this.obat = obat;
        this.jumlah = jumlah;
        this.status = "Menunggu";
        this.keterangan = "-";
    }

    public String getNomorAntrian() {
        return nomorAntrian;
    }

    public String getNama() {
        return nama;
    }

    public boolean isMembawaResep() {
        return membawaResep;
    }

    public Obat getObat() {
        return obat;
    }

    public int getJumlah() {
        return jumlah;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}