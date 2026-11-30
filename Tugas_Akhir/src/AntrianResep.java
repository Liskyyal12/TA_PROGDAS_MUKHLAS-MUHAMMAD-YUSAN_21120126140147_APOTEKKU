package src;

import java.util.ArrayList;
// Queue untuk antrian pasien
public class AntrianResep {
    private ArrayList<Pasien> daftar = new ArrayList<Pasien>();
    public void enqueue(Pasien pasien) {
        daftar.add(pasien);
    }

    public Pasien dequeue() {
        if (isEmpty()) {
            return null;
        }
        return daftar.remove(0);
    }

    public Pasien peek() {
        if (isEmpty()) {
            return null;
        }
        return daftar.get(0);
    }

    public boolean isEmpty() {
        return daftar.isEmpty();
    }

    public int size() {
        return daftar.size();
    }

    public ArrayList<Pasien> getSemuaAntrian() {
        return daftar;
    }
}