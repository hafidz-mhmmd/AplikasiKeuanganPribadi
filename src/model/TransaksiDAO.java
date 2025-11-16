package model;

import model.Transaksi;
import java.sql.*;
import java.util.ArrayList;

public class TransaksiDAO {

    private Connection connect() {
        try {
            return DriverManager.getConnection("jdbc:sqlite:keuangan.db");
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void insert(Transaksi t) {
        String sql = "INSERT INTO transaksi(jenis, tanggal, kategori, jumlah, deskripsi) VALUES(?,?,?,?,?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getJenis());
            ps.setString(2, t.getTanggal());
            ps.setString(3, t.getKategori());
            ps.setInt(4, t.getJumlah());
            ps.setString(5, t.getDeskripsi());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Transaksi> getAll() {
        ArrayList<Transaksi> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi ORDER BY id DESC";

        try (Connection conn = connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Transaksi(
                        rs.getInt("id"),
                        rs.getString("jenis"),
                        rs.getString("tanggal"),
                        rs.getString("kategori"),
                        rs.getInt("jumlah"),
                        rs.getString("deskripsi")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
