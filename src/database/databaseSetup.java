package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class databaseSetup {
    
    public static void main(String[] args) {
        try {
            // Gunakan folder database agar file tidak berpindah-pindah
            String url = "jdbc:sqlite:keuangan.db";
            Connection conn = DriverManager.getConnection(url);

            System.out.println("Database berada di: ");
            System.out.println(new java.io.File("keuangan.db").getAbsolutePath());

            Statement stmt = conn.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS transaksi ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "jenis TEXT NOT NULL,"
                    + "tanggal TEXT NOT NULL,"
                    + "kategori TEXT NOT NULL,"
                    + "jumlah INTEGER NOT NULL,"
                    + "deskripsi TEXT"
                    + ");";

            stmt.execute(sql);
            stmt.close();
            conn.close();

            System.out.println("Database & tabel transaksi berhasil dibuat!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
