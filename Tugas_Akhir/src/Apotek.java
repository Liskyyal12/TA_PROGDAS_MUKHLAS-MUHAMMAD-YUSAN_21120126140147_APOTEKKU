package src;
import java.util.ArrayList;

// Class pengelola seluruh logika
public class Apotek {
    public static final int BATAS_STOK_MENIPIS = 10;
    private ArrayList<Obat> daftarObat = new ArrayList<Obat>();
    private AntrianResep antrian = new AntrianResep();
    private RiwayatPelayanan riwayat = new RiwayatPelayanan();
    private int nomorUrut = 1;

    public Apotek() {
        DataAwal();
    }

    private void DataAwal() {
        daftarObat.add(new ObatBebas("OB01", "Paracetamol 500mg", 25));
        daftarObat.add(new ObatBebas("OB02", "Vitamin C 500mg", 40));
        daftarObat.add(new ObatBebas("OB03", "Antasida Doen", 8));
        daftarObat.add(new ObatBebas("OB04", "Oralit Sachet", 15));
        daftarObat.add(new ObatKeras("OK01", "Amoxicillin 500mg", 18));
        daftarObat.add(new ObatKeras("OK02", "Cefadroxil 500mg", 6));
        daftarObat.add(new ObatKeras("OK03", "Asam Mefenamat 500mg", 20));
        daftarObat.add(new ObatKeras("OK04", "Amlodipine 5mg", 12));
    }

    public ArrayList<Obat> getDaftarObat() {
        return daftarObat;
    }
    public AntrianResep getAntrian() {
        return antrian;
    }
    public RiwayatPelayanan getRiwayat() {
        return riwayat;
    }

    // mencari obat berdasarkan kode
    public Obat cariObat(String kode) {
        for (int i = 0; i < daftarObat.size(); i++) {
            Obat o = daftarObat.get(i);
            if (o.getKode().equalsIgnoreCase(kode)) {
                return o;
            }
        }
        return null;
    }

    public boolean tambahObat(Obat obatBaru) {
        if (cariObat(obatBaru.getKode()) != null) {
            return false;
        }
        daftarObat.add(obatBaru);
        return true;
    }

    public boolean hapusObat(String kode) {
        Obat target = cariObat(kode);
        if (target != null) {
            daftarObat.remove(target);
            return true;
        }
        return false;
    }

    public Pasien daftarkanPasien(String nama, boolean membawaResep, Obat obat, int jumlah) {
        String noAntrian = String.format("A-%03d", nomorUrut++);
        Pasien pasienBaru = new Pasien(noAntrian, nama, membawaResep, obat, jumlah);
        antrian.enqueue(pasienBaru);
        return pasienBaru;
    }

    // Pengambilan obat
    public Pasien panggilBerikutnya() {
        Pasien p = antrian.dequeue();
        if (p == null) {
            return null;
        }
        Obat obat = p.getObat();
        if (obat.butuhResep() && !p.isMembawaResep()) {
            p.setStatus("Ditolak");
            p.setKeterangan("Obat keras wajib memakai resep dokter");
        } else if (p.getJumlah() > obat.getBatasPerPasien()) {
            p.setStatus("Ditolak");
            p.setKeterangan("Melebihi batas maksimal (" + obat.getBatasPerPasien() + ")");
        } else if (p.getJumlah() > obat.getStok()) {
            p.setStatus("Ditolak");
            p.setKeterangan("Stok obat tidak mencukupi");
        } else {
            obat.setStok(obat.getStok() - p.getJumlah());
            p.setStatus("Selesai");
            p.setKeterangan("src.Obat berhasil diserahkan");
        }
        riwayat.push(p);
        return p;
    }

    // membatalkan pelayanan terakhir
    public Pasien batalkanPelayananTerakhir() {
        Pasien terakhir = riwayat.pop();
        if (terakhir == null) {
            return null;
        }
        if (terakhir.getStatus().equals("Selesai")) {
            Obat obat = terakhir.getObat();
            obat.setStok(obat.getStok() + terakhir.getJumlah());
        }
        return terakhir;
    }
}