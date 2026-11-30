package src;

import java.util.ArrayList;

// Stack
// untuk riwayat & fitur undo
public class RiwayatPelayanan {
    private ArrayList<Pasien> tumpukan = new ArrayList<Pasien>();
    public void push(Pasien pasien) {
        tumpukan.add(pasien);
    }

    public Pasien pop() {
        if (isEmpty()) {
            return null;
        }
        return tumpukan.remove(tumpukan.size() - 1);
    }

    public Pasien peek() {
        if (isEmpty()) {
            return null;
        }
        return tumpukan.get(tumpukan.size() - 1);
    }

    public boolean isEmpty() {
        return tumpukan.isEmpty();
    }
    public int size() {
        return tumpukan.size();
    }
    public ArrayList<Pasien> getSemuaRiwayat() {
        return tumpukan;
    }
}