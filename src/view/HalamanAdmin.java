package view;

import controller.IklanController;
import model.Iklan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HalamanAdmin extends JFrame {
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField inputJudul;
    private JTextField inputAuthor; // Form baru untuk Author
    private JTextArea inputDeskripsi;

    public HalamanAdmin() {
        setTitle("Panel Admin - Iklan Layanan Masyarakat");
        setSize(700, 450); // Ukuran sedikit dilebarkan
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Form Input
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 5, 5)); // Menjadi 4 baris
        inputJudul = new JTextField();
        inputAuthor = new JTextField();
        inputDeskripsi = new JTextArea(3, 20);
        
        JPanel panelJudul = new JPanel(new BorderLayout());
        panelJudul.add(new JLabel("Judul ILM: "), BorderLayout.WEST);
        panelJudul.add(inputJudul, BorderLayout.CENTER);

        JPanel panelAuthor = new JPanel(new BorderLayout());
        panelAuthor.add(new JLabel("Author / Penulis: "), BorderLayout.WEST);
        panelAuthor.add(inputAuthor, BorderLayout.CENTER);
        
        JPanel panelDeskripsi = new JPanel(new BorderLayout());
        panelDeskripsi.add(new JLabel("Pesan: "), BorderLayout.WEST);
        panelDeskripsi.add(new JScrollPane(inputDeskripsi), BorderLayout.CENTER);

        // Tombol
        JPanel buttonPanel = new JPanel();
        JButton btnTambah = new JButton("Tambah Iklan");
        JButton btnHapus = new JButton("Hapus Terpilih");
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnHapus);

        formPanel.add(panelJudul);
        formPanel.add(panelAuthor); // Memasukkan input author ke form
        formPanel.add(panelDeskripsi);
        formPanel.add(buttonPanel);

        // Tabel Data diperbarui
        String[] kolom = {"Judul", "Penulis", "Tanggal", "Deskripsi"};
        tableModel = new DefaultTableModel(kolom, 0);
        table = new JTable(tableModel);
        refreshTable();

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Event Listeners
        btnTambah.addActionListener(e -> {
            String judul = inputJudul.getText();
            String author = inputAuthor.getText();
            String deskripsi = inputDeskripsi.getText();
            
            // Pengecekan form tidak boleh kosong
            if (!judul.isEmpty() && !deskripsi.isEmpty() && !author.isEmpty()) {
                IklanController.tambahIklan(judul, deskripsi, author);
                inputJudul.setText("");
                inputAuthor.setText("");
                inputDeskripsi.setText("");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Isi semua form, termasuk nama Author!");
            }
        });

        btnHapus.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                IklanController.hapusIklan(selectedRow);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Pilih iklan yang mau dihapus!");
            }
        });
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Iklan iklan : IklanController.daftarIklan) {
            // Memasukkan data Author dan Tanggal ke tabel Admin
            tableModel.addRow(new Object[]{iklan.getJudul(), iklan.getAuthor(), iklan.getTanggal(), iklan.getDeskripsi()});
        }
    }
}