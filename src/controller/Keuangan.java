package controller;

import model.TransaksiDAO;
import model.Transaksi;
import java.util.ArrayList;

public class Keuangan {

    private TransaksiDAO dao;

    public Keuangan() {
        dao = new TransaksiDAO();
    }

    // ================== INSERT DATA ==================
    public boolean tambahTransaksi(String jenis, String tanggal, String kategori, String jumlahText, String deskripsi) {

        // Validasi
        if (jenis.isEmpty() || tanggal.isEmpty() || kategori.isEmpty() || jumlahText.isEmpty()) {
            System.out.println("Data tidak boleh kosong!");
            return false;
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(jumlahText);
        } catch (NumberFormatException e) {
            System.out.println("Jumlah harus angka!");
            return false;
        }

        // Buat object transaksi
        Transaksi t = new Transaksi(jenis, tanggal, kategori, jumlah, deskripsi);

        // Kirim ke DAO
        dao.insert(t);

        return true;
    }

    // ================== GET SEMUA DATA ==================
    public ArrayList<Transaksi> ambilSemuaTransaksi() {
        return dao.getAll();
    }
}
