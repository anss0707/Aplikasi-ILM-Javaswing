package view;

import controller.IklanController;
import model.Iklan;

import javax.swing.*;
import java.awt.*;

public class HalamanPublik extends JFrame {

    public HalamanPublik() {
        // Pengaturan dasar Jendela Halaman Publik
        setTitle("Papan Informasi - Iklan Layanan Masyarakat");
        setSize(550, 650); // Ukuran disesuaikan agar muat banyak konten
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // Memposisikan jendela di tengah layar
        
        // Panel utama tempat menampung semua kartu iklan
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Pengecekan apakah ada iklan yang sudah dibuat oleh Admin
        if (IklanController.daftarIklan.isEmpty()) {
            JLabel lblKosong = new JLabel("Belum ada Iklan Layanan Masyarakat saat ini.", SwingConstants.CENTER);
            lblKosong.setFont(new Font("Arial", Font.BOLD, 14));
            lblKosong.setAlignmentX(Component.CENTER_ALIGNMENT);
            mainPanel.add(lblKosong);
        } else {
            // Loop untuk menampilkan setiap iklan yang ada di Controller
            for (Iklan iklan : IklanController.daftarIklan) {
                // Setiap kali halaman publik dibuka/direfresh, jumlah View bertambah 1
                iklan.tambahView(); 

                // Membuat Wadah Kartu (Card) untuk satu konten ILM
                JPanel card = new JPanel(new BorderLayout(10, 10));
                card.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createEtchedBorder(), "📢 " + iklan.getJudul()
                ));
                
                // ==========================================
                // 1. BAGIAN ATAS (HEADER): AUTHOR & TANGGAL
                // ==========================================
                JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel lblInfo = new JLabel("✍️ Ditulis oleh: " + iklan.getAuthor() + "  |  📅 " + iklan.getTanggal());
                lblInfo.setFont(new Font("Arial", Font.ITALIC, 11)); // Format teks miring
                lblInfo.setForeground(Color.GRAY); // Warna teks abu-abu agar elegan
                headerPanel.add(lblInfo);

                // ==========================================
                // 2. BAGIAN TENGAH (BODY): ISI KONTEN ILM
                // ==========================================
                JPanel bodyPanel = new JPanel(new BorderLayout());
                JTextArea konten = new JTextArea(iklan.getDeskripsi());
                konten.setEditable(false); // Pengunjung publik tidak bisa mengedit teks iklan
                konten.setLineWrap(true); // Teks otomatis turun ke bawah jika terlalu panjang
                konten.setWrapStyleWord(true);
                konten.setBackground(new Color(245, 245, 245)); // Warna latar belakang abu-abu terang
                konten.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
                
                bodyPanel.add(headerPanel, BorderLayout.NORTH);
                bodyPanel.add(new JScrollPane(konten), BorderLayout.CENTER);
                
                card.add(bodyPanel, BorderLayout.NORTH);

                // ==========================================
                // 3. BAGIAN BAWAH (INTERAKSI): LIKES & VIEWS
                // ==========================================
                JPanel interaksiPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                JLabel lblView = new JLabel("👁️ Dilihat: " + iklan.getViews() + " kali  |  ");
                JLabel lblLike = new JLabel("❤️ Disukai: " + iklan.getLikes() + "  ");
                JButton btnLike = new JButton("👍 Suka");

                // Logika aksi saat tombol Suka ditekan oleh publik
                btnLike.addActionListener(e -> {
                    iklan.tambahLike();
                    lblLike.setText("❤️ Disukai: " + iklan.getLikes() + "  ");
                });

                interaksiPanel.add(lblView);
                interaksiPanel.add(lblLike);
                interaksiPanel.add(btnLike);

                // ==========================================
                // 4. BAGIAN KOLOM KOMENTAR MASYARAKAT
                // ==========================================
                JPanel komentarPanel = new JPanel(new BorderLayout(5, 5));
                komentarPanel.setBorder(BorderFactory.createTitledBorder("Komentar Masyarakat"));
                
                // Area untuk memunculkan list komentar
                JTextArea areaKomentar = new JTextArea(4, 30);
                areaKomentar.setEditable(false);
                areaKomentar.setLineWrap(true);
                areaKomentar.setWrapStyleWord(true);
                
                // Load ulang komentar yang pernah diketik sebelumnya
                for (String k : iklan.getDaftarKomentar()) {
                    areaKomentar.append("- " + k + "\n");
                }

                // Input kolom teks dan tombol kirim komentar
                JPanel inputKomentarPanel = new JPanel(new BorderLayout(5, 5));
                JTextField inputKomentar = new JTextField();
                JButton btnKirim = new JButton("Kirim");

                // Logika aksi saat tombol Kirim komentar ditekan
                btnKirim.addActionListener(e -> {
                    String teksKomentar = inputKomentar.getText().trim();
                    if (!teksKomentar.isEmpty()) {
                        iklan.tambahKomentar(teksKomentar); // Simpan ke model data
                        areaKomentar.append("- " + teksKomentar + "\n"); // Langsung munculkan di layar
                        inputKomentar.setText(""); // Reset kolom input jadi kosong
                    }
                });

                inputKomentarPanel.add(inputKomentar, BorderLayout.CENTER);
                inputKomentarPanel.add(btnKirim, BorderLayout.EAST);

                komentarPanel.add(new JScrollPane(areaKomentar), BorderLayout.CENTER);
                komentarPanel.add(inputKomentarPanel, BorderLayout.SOUTH);

                // Menyatukan panel interaksi dan panel komentar ke bagian bawah kartu iklan
                JPanel bottomPanel = new JPanel(new BorderLayout());
                bottomPanel.add(interaksiPanel, BorderLayout.NORTH);
                bottomPanel.add(komentarPanel, BorderLayout.CENTER);
                
                card.add(bottomPanel, BorderLayout.CENTER);

                // Mengatur ukuran maksimal kartu agar rapi dan seimbang saat di-scroll
                card.setMaximumSize(new Dimension(800, 320));
                mainPanel.add(card);
                mainPanel.add(Box.createRigidArea(new Dimension(0, 15))); // Memberi spasi antar-iklan sebesar 15px
            }
        }

        // Memasukkan seluruh panel utama ke dalam JScrollPane agar halaman bisa di-scroll ke bawah
        add(new JScrollPane(mainPanel), BorderLayout.CENTER);
    }
}