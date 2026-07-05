package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Iklan {
    private String judul;
    private String deskripsi;
    private String author; // Tambahan Author
    private String tanggal; // Tambahan Tanggal
    private int likes;
    private int views;
    private ArrayList<String> daftarKomentar;

    public Iklan(String judul, String deskripsi, String author) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.author = author;
        
        // Mengambil tanggal hari ini secara otomatis
        LocalDate hariIni = LocalDate.now();
        DateTimeFormatter formatTanggal = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        this.tanggal = hariIni.format(formatTanggal);

        this.likes = 0;
        this.views = 0;
        this.daftarKomentar = new ArrayList<>();
    }

    // Getter data utama
    public String getJudul() { return judul; }
    public String getDeskripsi() { return deskripsi; }
    public String getAuthor() { return author; }
    public String getTanggal() { return tanggal; }

    // Fitur Interaksi
    public int getLikes() { return likes; }
    public void tambahLike() { this.likes++; }

    public int getViews() { return views; }
    public void tambahView() { this.views++; }

    public ArrayList<String> getDaftarKomentar() { return daftarKomentar; }
    public void tambahKomentar(String komentar) { 
        this.daftarKomentar.add(komentar); 
    }
}