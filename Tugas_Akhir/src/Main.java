package src;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

// GUI aplikasi memakai Java Swing
public class Main extends JFrame implements ActionListener {
    private Apotek apotek = new Apotek();
    private JLabel lblStatus = new JLabel("Siap digunakan");

    // Komponen untuk Data Obat
    private DefaultTableModel modelObat;
    private JTable tabelObat;
    private JTextField txtKode = new JTextField();
    private JTextField txtNamaObat = new JTextField();
    private JComboBox<String> cmbGolongan = new JComboBox<String>(new String[]{"Bebas", "Keras"});
    private JTextField txtStok = new JTextField();
    private JTextField txtCari = new JTextField(12);
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnUbah = new JButton("Ubah");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnCari = new JButton("Cari");
    private JButton btnReset = new JButton("Tampilkan Semua");

    // Komponen Tab Antrian
    private JTextField txtNamaPasien = new JTextField();
    private JCheckBox chkResep = new JCheckBox("Membawa Resep");
    private JComboBox<Obat> cmbPilihObat = new JComboBox<Obat>();
    private JTextField txtJumlah = new JTextField();
    private JButton btnDaftarkan = new JButton("Daftarkan");
    private DefaultTableModel modelAntrian;
    private JTable tabelAntrian;
    private JButton btnPanggil = new JButton("Panggil Berikutnya");
    private DefaultTableModel modelRiwayat;
    private JTable tabelRiwayat;
    private JButton btnBatalkan = new JButton("Batalkan Pelayanan Terakhir");

    public Main() {
        setTitle("APOTEKKU - Sistem Manajemen Obat dan Antrian");
        setSize(820, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JTabbedPane tabPane = new JTabbedPane();
        tabPane.addTab("Data Obat", buatPanelObat());
        tabPane.addTab("Antrian", buatPanelAntrian());

        lblStatus.setBorder(BorderFactory.createEmptyBorder(4, 8, 8, 8));
        add(tabPane, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        isiTabelObat("");
        perbaruiComboObat();
    }

    private JPanel buatPanelObat() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Panel Pencarian di Atas
        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCari.add(new JLabel("Cari Kode/Nama:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnReset);

        // Tabel di Tengah
        String[] kolom = {"Kode", "Nama Obat", "Golongan", "Stok", "Keterangan"};
        modelObat = new DefaultTableModel(kolom, 0);
        tabelObat = new JTable(modelObat);

        // Form Input di Bawah
        JPanel panelBawah = new JPanel(new BorderLayout(8, 8));
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 8, 8));
        panelForm.add(new JLabel("Kode"));
        panelForm.add(txtKode);
        panelForm.add(new JLabel("Nama Obat"));
        panelForm.add(txtNamaObat);
        panelForm.add(new JLabel("Golongan"));
        panelForm.add(cmbGolongan);
        panelForm.add(new JLabel("Stok"));
        panelForm.add(txtStok);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);

        btnSimpan.addActionListener(this);
        btnUbah.addActionListener(this);
        btnHapus.addActionListener(this);
        btnCari.addActionListener(this);
        btnReset.addActionListener(this);

        panelBawah.add(panelForm, BorderLayout.CENTER);
        panelBawah.add(panelTombol, BorderLayout.SOUTH);
        panel.add(panelCari, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabelObat), BorderLayout.CENTER);
        panel.add(panelBawah, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelAntrian() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Form Pendaftaran di Atas
        JPanel panelAtas = new JPanel(new BorderLayout(8, 8));
        JLabel lblJudulDaftar = new JLabel("Pendaftaran Pasien");
        lblJudulDaftar.setFont(lblJudulDaftar.getFont().deriveFont(Font.BOLD));
        JPanel formDaftar = new JPanel(new GridLayout(2, 4, 8, 8));
        formDaftar.add(new JLabel("Nama Pasien"));
        formDaftar.add(txtNamaPasien);
        formDaftar.add(new JLabel("Obat"));
        formDaftar.add(cmbPilihObat);
        formDaftar.add(new JLabel("Jumlah "));
        formDaftar.add(txtJumlah);
        formDaftar.add(chkResep);
        formDaftar.add(btnDaftarkan);
        panelAtas.add(lblJudulDaftar, BorderLayout.NORTH);
        panelAtas.add(formDaftar, BorderLayout.CENTER);

        // Tabel Antrian & Riwayat
        JPanel panelTengah = new JPanel(new GridLayout(2, 1, 8, 8));

        JPanel boxAntrian = new JPanel(new BorderLayout(4, 4));
        JLabel lblJudulAntrian = new JLabel("Antrian Menunggu");
        lblJudulAntrian.setFont(lblJudulAntrian.getFont().deriveFont(Font.BOLD));
        modelAntrian = new DefaultTableModel(new String[]{"No. Antrian", "Nama Pasien", "Resep", "Obat", "Jumlah"}, 0);
        tabelAntrian = new JTable(modelAntrian);
        JPanel tombolAntrian = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolAntrian.add(btnPanggil);
        boxAntrian.add(lblJudulAntrian, BorderLayout.NORTH);
        boxAntrian.add(new JScrollPane(tabelAntrian), BorderLayout.CENTER);
        boxAntrian.add(tombolAntrian, BorderLayout.SOUTH);

        JPanel boxRiwayat = new JPanel(new BorderLayout(4, 4));
        JLabel lblJudulRiwayat = new JLabel("Riwayat Pelayanan");
        lblJudulRiwayat.setFont(lblJudulRiwayat.getFont().deriveFont(Font.BOLD));
        modelRiwayat = new DefaultTableModel(new String[]{"No. Antrian", "Nama Pasien", "Obat", "Jumlah", "Status", "Keterangan"}, 0);
        tabelRiwayat = new JTable(modelRiwayat);
        JPanel tombolRiwayat = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolRiwayat.add(btnBatalkan);
        boxRiwayat.add(lblJudulRiwayat, BorderLayout.NORTH);
        boxRiwayat.add(new JScrollPane(tabelRiwayat), BorderLayout.CENTER);
        boxRiwayat.add(tombolRiwayat, BorderLayout.SOUTH);

        btnDaftarkan.addActionListener(this);
        btnPanggil.addActionListener(this);
        btnBatalkan.addActionListener(this);

        panelTengah.add(boxAntrian);
        panelTengah.add(boxRiwayat);
        panel.add(panelAtas, BorderLayout.NORTH);
        panel.add(panelTengah, BorderLayout.CENTER);
        return panel;
    }

    private void isiTabelObat(String kataKunci) {
        modelObat.setRowCount(0);
        ArrayList<Obat> daftar = apotek.getDaftarObat();
        for (int i = 0; i < daftar.size(); i++) {
            Obat o = daftar.get(i);
            boolean cocok = o.getKode().toLowerCase().contains(kataKunci.toLowerCase())
                    || o.getNama().toLowerCase().contains(kataKunci.toLowerCase());
            if (cocok) {
                String ket = o.getStok() < Apotek.BATAS_STOK_MENIPIS ? "Stok menipis" : "";
                modelObat.addRow(new Object[]{o.getKode(), o.getNama(), o.getGolongan(), o.getStok(), ket});
            }
        }
    }

    private void isiTabelAntrian() {
        modelAntrian.setRowCount(0);
        ArrayList<Pasien> list = apotek.getAntrian().getSemuaAntrian();
        for (int i = 0; i < list.size(); i++) {
            Pasien p = list.get(i);
            String resep = p.isMembawaResep() ? "Ya" : "Tidak";
            modelAntrian.addRow(new Object[]{p.getNomorAntrian(), p.getNama(), resep, p.getObat().getNama(), p.getJumlah()});
        }
    }

    private void isiTabelRiwayat() {
        modelRiwayat.setRowCount(0);
        ArrayList<Pasien> list = apotek.getRiwayat().getSemuaRiwayat();
        for (int i = list.size() - 1; i >= 0; i--) {
            Pasien p = list.get(i);
            modelRiwayat.addRow(new Object[]{p.getNomorAntrian(), p.getNama(), p.getObat().getNama(), p.getJumlah(), p.getStatus(), p.getKeterangan()});
        }
    }

    private void perbaruiComboObat() {
        cmbPilihObat.removeAllItems();
        ArrayList<Obat> daftar = apotek.getDaftarObat();
        for (int i = 0; i < daftar.size(); i++) {
            cmbPilihObat.addItem(daftar.get(i));
        }
    }

    private void segarkanSemuaTampilan() {
        isiTabelObat("");
        isiTabelAntrian();
        isiTabelRiwayat();
        perbaruiComboObat();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSimpan) {
            prosesSimpanObat();
        } else if (e.getSource() == btnUbah) {
            prosesUbahObat();
        } else if (e.getSource() == btnHapus) {
            prosesHapusObat();
        } else if (e.getSource() == btnCari) {
            isiTabelObat(txtCari.getText().trim());
            lblStatus.setText("Menampilkan hasil pencarian.");
        } else if (e.getSource() == btnReset) {
            txtCari.setText("");
            isiTabelObat("");
            lblStatus.setText("Menampilkan semua data obat.");
        } else if (e.getSource() == btnDaftarkan) {
            prosesDaftarPasien();
        } else if (e.getSource() == btnPanggil) {
            prosesPanggilPasien();
        } else if (e.getSource() == btnBatalkan) {
            prosesBatalkanTerakhir();
        }
    }

    private void prosesSimpanObat() {
        String kode = txtKode.getText().trim();
        String nama = txtNamaObat.getText().trim();
        String stokTeks = txtStok.getText().trim();
        if (kode.isEmpty() || nama.isEmpty() || stokTeks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom obat wajib diisi.");
            return;
        }
        try {
            int stok = Integer.parseInt(stokTeks);
            if (stok < 0) {
                JOptionPane.showMessageDialog(this, "Stok tidak boleh negatif.");
                return;
            }
            String golongan = cmbGolongan.getSelectedItem().toString();
            Obat obatBaru;
            if (golongan.equals("Bebas")) {
                obatBaru = new ObatBebas(kode, nama, stok);
            } else {
                obatBaru = new ObatKeras(kode, nama, stok);
            }
            if (!apotek.tambahObat(obatBaru)) {
                JOptionPane.showMessageDialog(this, "Kode obat sudah terdaftar.");
                return;
            }
            segarkanSemuaTampilan();
            lblStatus.setText("Obat " + nama + " berhasil disimpan.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Kolom stok harus diisi angka.");
        }
    }

    private void prosesUbahObat() {
        int baris = tabelObat.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris obat di tabel terlebih dahulu.");
            return;
        }
        String kodeLama = modelObat.getValueAt(baris, 0).toString();
        Obat target = apotek.cariObat(kodeLama);
        try {
            int stokBaru = Integer.parseInt(txtStok.getText().trim());
            String namaBaru = txtNamaObat.getText().trim();
            if (namaBaru.isEmpty() || stokBaru < 0) {
                JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong dan stok minimal 0.");
                return;
            }
            target.setNama(namaBaru);
            target.setStok(stokBaru);
            segarkanSemuaTampilan();
            lblStatus.setText("Data obat " + kodeLama + " diperbarui.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Kolom stok harus diisi angka.");
        }
    }

    private void prosesHapusObat() {
        int baris = tabelObat.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris obat yang akan dihapus.");
            return;
        }
        String kode = modelObat.getValueAt(baris, 0).toString();
        apotek.hapusObat(kode);
        segarkanSemuaTampilan();
        lblStatus.setText("Obat " + kode + " berhasil dihapus.");
    }

    private void prosesDaftarPasien() {
        String nama = txtNamaPasien.getText().trim();
        Obat obat = (Obat) cmbPilihObat.getSelectedItem();
        if (nama.isEmpty() || obat == null || txtJumlah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lengkapi nama pasien, obat, dan jumlah.");
            return;
        }
        try {
            int jumlah = Integer.parseInt(txtJumlah.getText().trim());
            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(this, "Jumlah obat minimal 1.");
                return;
            }
            Pasien p = apotek.daftarkanPasien(nama, chkResep.isSelected(), obat, jumlah);
            txtNamaPasien.setText("");
            txtJumlah.setText("");
            chkResep.setSelected(false);
            segarkanSemuaTampilan();
            lblStatus.setText("Pasien " + p.getNomorAntrian() + " masuk antrian.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah obat harus berupa angka.");
        }
    }

    private void prosesPanggilPasien() {
        if (apotek.getAntrian().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada pasien dalam antrian.");
            return;
        }
        Pasien p = apotek.panggilBerikutnya();
        segarkanSemuaTampilan();
        lblStatus.setText("Diproses: " + p.getNomorAntrian() + " (" + p.getStatus() + " - " + p.getKeterangan() + ")");
    }

    private void prosesBatalkanTerakhir() {
        if (apotek.getRiwayat().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Riwayat pelayanan masih kosong.");
            return;
        }
        Pasien p = apotek.batalkanPelayananTerakhir();
        segarkanSemuaTampilan();
        lblStatus.setText("Pelayanan " + p.getNomorAntrian() + " dibatalkan (Undo).");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Tetap lanjut menggunakan tampilan default jika gagal
        }
        Main aplikasi = new Main();
        aplikasi.setVisible(true);
    }
}
