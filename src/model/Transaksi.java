package model;

public class Transaksi {

    private int id;
    private String jenis;
    private String tanggal;
    private String kategori;
    private int jumlah;
    private String deskripsi;

    public Transaksi(String jenis, String tanggal, String kategori, int jumlah, String deskripsi) {
        this.jenis = jenis;
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.deskripsi = deskripsi;
    }

    public Transaksi(int id, String jenis, String tanggal, String kategori, int jumlah, String deskripsi) {
        this.id = id;
        this.jenis = jenis;
        this.tanggal = tanggal;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.deskripsi = deskripsi;
    }

    public int getId() { return id; }
    public String getJenis() { return jenis; }
    public String getTanggal() { return tanggal; }
    public String getKategori() { return kategori; }
    public int getJumlah() { return jumlah; }
    public String getDeskripsi() { return deskripsi; }
    
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setNominal(double nominal) { this.jumlah = jumlah; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
}
