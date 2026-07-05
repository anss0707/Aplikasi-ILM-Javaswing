import java.awt.*;
import javax.swing.*;
import view.HalamanAdmin;
import view.HalamanPublik;

public class Main {
    public static void main(String[] args) {
        // Tampilan dasar aplikasi
        JFrame frameMenu = new JFrame("Portal Iklan Layanan Masyarakat");
        frameMenu.setSize(300, 200);
        frameMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameMenu.setLayout(new GridLayout(2, 1, 10, 10));

        JButton btnAdmin = new JButton("Masuk sebagai Admin");
        JButton btnPublik = new JButton("Lihat Papan Publik");

        frameMenu.add(btnAdmin);
        frameMenu.add(btnPublik);

        btnAdmin.addActionListener(e -> {
            new HalamanAdmin().setVisible(true);
        });

        btnPublik.addActionListener(e -> {
            new HalamanPublik().setVisible(true);
        });

        frameMenu.setLocationRelativeTo(null);
        frameMenu.setVisible(true);
    }
}