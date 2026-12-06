package tokoretail;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class DataStorage {

    private static final String FILE_PRODUK = "produk.txt";
    private static final String FILE_TRANSAKSI = "transaksi.txt";

    // Simpan produk dan transaksi ke file
    public static void simpanSemua(ArrayList<Produk> daftarProduk, ArrayList<Transaksi> daftarTransaksi) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_PRODUK))) {
            for (Produk p : daftarProduk) {
                out.println(p.getId() + "|" + p.getNama() + "|" + p.getKategori()
                        + "|" + p.getHarga() + "|" + p.getStok());
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan produk: " + e.getMessage());
        }

        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_TRANSAKSI))) {
            for (Transaksi t : daftarTransaksi) {
                StringBuilder item = new StringBuilder();
                for (int i = 0; i < t.getDaftarProduk().size(); i++) {
                    if (i > 0) item.append(",");
                    item.append(t.getDaftarProduk().get(i).getId())
                        .append(":").append(t.getJumlahProduk().get(i));
                }
                out.println(t.getIdTransaksi() + "|" + t.getTanggalTransaksi()
                        + "|" + t.getMetodePembayaran() + "|" + item);
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan transaksi: " + e.getMessage());
        }
    }

    // Muat produk dari file ke list yang sudah ada
    public static void muatProduk(ArrayList<Produk> daftarProduk) {
        File file = new File(FILE_PRODUK);
        if (!file.exists()) return;

        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = in.readLine()) != null) {
                String[] d = baris.split("\\|");
                if (d.length < 5) continue;
                daftarProduk.add(new Produk(d[0], d[1], d[2],
                        Double.parseDouble(d[3]), Integer.parseInt(d[4])));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat produk: " + e.getMessage());
        }
    }

    // Muat transaksi dari file (produk harus sudah dimuat lebih dulu)
    public static void muatTransaksi(ArrayList<Transaksi> daftarTransaksi, ArrayList<Produk> daftarProduk) {
        File file = new File(FILE_TRANSAKSI);
        if (!file.exists()) return;

        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = in.readLine()) != null) {
                String[] d = baris.split("\\|", -1);
                if (d.length < 4) continue;

                Transaksi t = new Transaksi(d[0]);
                t.setTanggalTransaksi(LocalDate.parse(d[1]));
                t.setMetodePembayaran(d[2]);

                if (!d[3].isEmpty()) {
                    for (String item : d[3].split(",")) {
                        String[] kv = item.split(":");
                        for (Produk p : daftarProduk) {
                            if (p.getId().equals(kv[0])) {
                                t.muatItem(p, Integer.parseInt(kv[1]));
                                break;
                            }
                        }
                    }
                }
                daftarTransaksi.add(t);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat transaksi: " + e.getMessage());
        }
    }
}	
