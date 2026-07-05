package controller;

import model.Iklan;
import java.util.ArrayList;

public class IklanController {
    // Database sementara
    public static ArrayList<Iklan> daftarIklan = new ArrayList<>();

    // Menambahkan parameter author
    public static void tambahIklan(String judul, String deskripsi, String author) {
        daftarIklan.add(new Iklan(judul, deskripsi, author));
    }

    public static void hapusIklan(int index) {
        if (index >= 0 && index < daftarIklan.size()) {
            daftarIklan.remove(index);
        }
    }
}