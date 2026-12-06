package tokoretail;

public class Produk {
    // Atribut produk
    private String id;
    private String nama;
    private String kategori;
    private double harga;
    private int stok;

    // Constructor
    public Produk(String id, String nama, String kategori, double harga, int stok) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter dan Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Menampilkan informasi produk
    @Override
    public String toString() {
        return "ID: " + id +
               " | Nama: " + nama +
               " | Kategori: " + kategori +
               " | Harga: Rp" + harga +
               " | Stok: " + stok;
    }
}
