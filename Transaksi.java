package tokoretail;

import java.time.LocalDate;
import java.util.ArrayList;

public class Transaksi {

    private String idTransaksi;
    private LocalDate tanggalTransaksi;
    private ArrayList<Produk> daftarProduk;
    private ArrayList<Integer> jumlahProduk;
    private double totalHarga;
    private double diskon;
    private String metodePembayaran;

    // Constructor
    public Transaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
        this.tanggalTransaksi = LocalDate.now();
        this.daftarProduk = new ArrayList<>();
        this.jumlahProduk = new ArrayList<>();
        this.totalHarga = 0;
        this.diskon = 0;
    }

    // Menambahkan produk ke transaksi
 // Menambahkan produk ke transaksi
    public void tambahProduk(Produk produk, int jumlah) throws StokTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0.");
        }
        if (produk.getStok() < jumlah) {
            throw new StokTidakCukupException("Stok " + produk.getNama()
                    + " tidak cukup. Sisa stok: " + produk.getStok());
        }

        daftarProduk.add(produk);
        jumlahProduk.add(jumlah);
        totalHarga += produk.getHarga() * jumlah;
        produk.setStok(produk.getStok() - jumlah);
    }
   
       

    // Menghitung diskon
    public void hitungDiskon() {
        if (totalHarga >= 100000) {
            diskon = totalHarga * 0.10;
        } else if (totalHarga >= 50000) {
            diskon = totalHarga * 0.05;
        } else {
            diskon = 0;
        }
    }

    // Memilih metode pembayaran
    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    // Menampilkan struk transaksi
    public void tampilkanStruk() {
        hitungDiskon();

        System.out.println("\n===== STRUK TRANSAKSI =====");
        System.out.println("ID Transaksi: " + idTransaksi);

        for (int i = 0; i < daftarProduk.size(); i++) {
            Produk produk = daftarProduk.get(i);

            System.out.println(
                produk.getNama() + " x " + jumlahProduk.get(i)
                + " = Rp" + (produk.getHarga() * jumlahProduk.get(i))
            );
        }

        System.out.println("--------------------------");
        System.out.println("Total Harga: Rp" + totalHarga);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total Bayar: Rp" + (totalHarga - diskon));
        System.out.println("Metode Pembayaran: " + metodePembayaran);
    }

    public double getTotalHarga() {
        return totalHarga;
    
    }
    public LocalDate getTanggalTransaksi() {
        return tanggalTransaksi;
    }

    public ArrayList<Produk> getDaftarProduk() {
        return daftarProduk;
    }

    public ArrayList<Integer> getJumlahProduk() {
        return jumlahProduk;
    }

    public double getTotalBayar() {
        hitungDiskon();
        return totalHarga - diskon;
    }
    
    public double getDiskon() {
        return diskon;
    }
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setTanggalTransaksi(LocalDate tanggalTransaksi) {
        this.tanggalTransaksi = tanggalTransaksi;
    }

    // Dipakai saat memuat data dari file (tidak mengurangi stok lagi)
    public void muatItem(Produk produk, int jumlah) {
        daftarProduk.add(produk);
        jumlahProduk.add(jumlah);
        totalHarga += produk.getHarga() * jumlah;
    }
}    
