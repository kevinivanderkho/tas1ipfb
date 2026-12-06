package tokoretail;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Produk> daftarProduk = new ArrayList<>();
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();
        DataStorage.muatProduk(daftarProduk);
        DataStorage.muatTransaksi(daftarTransaksi, daftarProduk);

        int pilihan;

        do { DataStorage.simpanSemua(daftarProduk, daftarTransaksi);
            System.out.println("\n===== SISTEM MANAJEMEN TOKO RETAIL =====");
            System.out.println("1. Manajemen Produk");
            System.out.println("2. Pemrosesan Transaksi");
            System.out.println("3. Laporan dan Analitik");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            try {
                pilihan = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();   // buang input yang salah
                pilihan = 0;
            }

            switch (pilihan) {
            case 1:
                System.out.println("\n===== MANAJEMEN PRODUK =====");
                System.out.println("1. Tambah Produk");
                System.out.println("2. Lihat Daftar Produk");
                System.out.println("3. Cari Produk");
                System.out.println("4. Update Stok Produk");
                System.out.println("5. Edit Produk");
                System.out.println("6. Hapus Produk");
                System.out.print("Pilih menu: ");

                int menuProduk;
                try {
                    menuProduk = input.nextInt();
                } catch (InputMismatchException e) {
                    menuProduk = 0;   // masuk ke "Pilihan tidak tersedia."
                }
                input.nextLine();     // buang sisa input

                if (menuProduk == 1) {
                    // TAMBAH PRODUK
                    System.out.print("ID Produk: ");
                    String id = input.nextLine();

                    // cek ID kembar
                    boolean idKembar = false;
                    for (Produk p : daftarProduk) {
                        if (p.getId().equalsIgnoreCase(id)) {
                            idKembar = true;
                            break;
                        }
                    }

                    if (idKembar) {
                        System.out.println("ID sudah dipakai. Produk tidak ditambahkan.");
                    } else {
                        System.out.print("Nama Produk: ");
                        String nama = input.nextLine();

                        System.out.print("Kategori: ");
                        String kategori = input.nextLine();

                        try {
                            System.out.print("Harga: ");
                            double harga = Double.parseDouble(input.nextLine());
                            System.out.print("Stok: ");
                            int stok = Integer.parseInt(input.nextLine());

                            daftarProduk.add(new Produk(id, nama, kategori, harga, stok));
                            System.out.println("Produk berhasil ditambahkan!");
                        } catch (NumberFormatException e) {
                            System.out.println("Harga dan stok harus berupa angka. Produk tidak ditambahkan.");
                        }
                    }

                } else if (menuProduk == 2) {
                    // LIHAT DAFTAR PRODUK
                    for (Produk produk : daftarProduk) {
                        System.out.println(produk);
                    }

                } else if (menuProduk == 3) {
                    // CARI PRODUK
                    System.out.print("Masukkan nama atau kategori produk: ");
                    String kataKunci = input.nextLine();

                    boolean ditemukan = false;
                    for (Produk produk : daftarProduk) {
                        if (produk.getNama().equalsIgnoreCase(kataKunci)
                                || produk.getKategori().equalsIgnoreCase(kataKunci)) {
                            System.out.println(produk);
                            ditemukan = true;
                        }
                    }
                    if (!ditemukan) {
                        System.out.println("Produk tidak ditemukan.");
                    }

                } else if (menuProduk == 4) {
                    // UPDATE STOK
                    System.out.print("Masukkan ID Produk: ");
                    String idCari = input.nextLine();

                    boolean ditemukan = false;
                    for (Produk produk : daftarProduk) {
                        if (produk.getId().equalsIgnoreCase(idCari)) {
                            try {
                                System.out.print("Masukkan stok baru: ");
                                int stokBaru = Integer.parseInt(input.nextLine());
                                produk.setStok(stokBaru);
                                System.out.println("Stok produk berhasil diperbarui!");
                            } catch (NumberFormatException e) {
                                System.out.println("Stok harus berupa angka.");
                            }
                            ditemukan = true;
                            break;
                        }
                    }
                    if (!ditemukan) {
                        System.out.println("Produk tidak ditemukan.");
                    }

                } else if (menuProduk == 5) {
                    // EDIT PRODUK
                    System.out.print("Masukkan ID Produk yang mau diedit: ");
                    String idEdit = input.nextLine();

                    int index = -1;
                    for (int i = 0; i < daftarProduk.size(); i++) {
                        if (daftarProduk.get(i).getId().equalsIgnoreCase(idEdit)) {
                            index = i;
                            break;
                        }
                    }

                    if (index == -1) {
                        System.out.println("Produk tidak ditemukan.");
                    } else {
                        try {
                            System.out.println("Data lama: " + daftarProduk.get(index));

                            System.out.print("ID baru: ");
                            String idBaru = input.nextLine();
                            System.out.print("Nama baru: ");
                            String namaBaru = input.nextLine();
                            System.out.print("Kategori baru: ");
                            String kategoriBaru = input.nextLine();
                            System.out.print("Harga baru: ");
                            double hargaBaru = Double.parseDouble(input.nextLine());
                            System.out.print("Stok baru: ");
                            int stokBaru = Integer.parseInt(input.nextLine());

                            daftarProduk.set(index,
                                    new Produk(idBaru, namaBaru, kategoriBaru, hargaBaru, stokBaru));
                            System.out.println("Produk berhasil diperbarui!");
                        } catch (NumberFormatException e) {
                            System.out.println("Harga dan stok harus berupa angka. Edit dibatalkan.");
                        }
                    }

                } else if (menuProduk == 6) {
                    // HAPUS PRODUK
                    System.out.print("Masukkan ID Produk yang mau dihapus: ");
                    String idHapus = input.nextLine();

                    Produk target = null;
                    for (Produk produk : daftarProduk) {
                        if (produk.getId().equalsIgnoreCase(idHapus)) {
                            target = produk;
                            break;
                        }
                    }

                    if (target == null) {
                        System.out.println("Produk tidak ditemukan.");
                    } else {
                        System.out.println("Data: " + target);
                        System.out.print("Yakin hapus? (y/n): ");
                        if (input.nextLine().equalsIgnoreCase("y")) {
                            daftarProduk.remove(target);
                            System.out.println("Produk berhasil dihapus!");
                        } else {
                            System.out.println("Penghapusan dibatalkan.");
                        }
                    }

                } else {
                    System.out.println("Pilihan tidak tersedia.");
                }
                break;
                
            case 2:
                System.out.println("\n===== PEMROSESAN TRANSAKSI =====");

                if (daftarProduk.isEmpty()) {
                    System.out.println("Belum ada produk yang tersedia.");
                    break;
                }

                input.nextLine();

                System.out.print("Masukkan ID Transaksi: ");
                String idTransaksi = input.nextLine();

                Transaksi transaksi = new Transaksi(idTransaksi);

                String tambahLagi;

                do {
                    System.out.println("\n===== DAFTAR PRODUK =====");

                    for (Produk produk : daftarProduk) {
                        System.out.println(produk);
                    }

                    System.out.print("Masukkan ID Produk yang dibeli: ");
                    String idProduk = input.nextLine();

                    Produk produkDipilih = null;

                    for (Produk produk : daftarProduk) {
                        if (produk.getId().equalsIgnoreCase(idProduk)) {
                            produkDipilih = produk;
                            break;
                        }
                    }

                    if (produkDipilih != null) {
                    	try {
                            System.out.print("Masukkan jumlah pembelian: ");
                            int jumlah = Integer.parseInt(input.nextLine());
                            transaksi.tambahProduk(produkDipilih, jumlah);
                            System.out.println("Produk berhasil ditambahkan ke transaksi.");
                        } catch (NumberFormatException e) {
                            System.out.println("Jumlah harus berupa angka.");
                        } catch (IllegalArgumentException | StokTidakCukupException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("Produk tidak ditemukan.");
                    }

                    System.out.print("Tambah produk lain? (y/n): ");
                    tambahLagi = input.nextLine();

                } while (tambahLagi.equalsIgnoreCase("y"));

                if (transaksi.getTotalHarga() > 0) {
                	 System.out.println("\nPilih Metode Pembayaran:");
                	    System.out.println("1. Tunai");
                	    System.out.println("2. Transfer");

                	    int pembayaran;
                	    while (true) {
                	        try {
                	            System.out.print("Pilihan (1/2): ");
                	            pembayaran = Integer.parseInt(input.nextLine());
                	            if (pembayaran == 1 || pembayaran == 2) break;
                	            System.out.println("Pilih 1 atau 2.");
                	        } catch (NumberFormatException e) {
                	            System.out.println("Input harus berupa angka.");
                	        }
                	    }

                	    double uangBayar = 0;
                	    if (pembayaran == 1) {
                	        transaksi.setMetodePembayaran("Tunai");
                	        System.out.println("Total yang harus dibayar: Rp" + transaksi.getTotalBayar());
                	        while (true) {
                	            try {
                	                System.out.print("Uang dibayar: Rp");
                	                uangBayar = Double.parseDouble(input.nextLine());
                	                if (uangBayar >= transaksi.getTotalBayar()) break;
                	                System.out.println("Uang kurang.");
                	            } catch (NumberFormatException e) {
                	                System.out.println("Input harus berupa angka.");
                	            }
                	        }
                	    } else {
                	        transaksi.setMetodePembayaran("Transfer");
                	    }

                	    transaksi.tampilkanStruk();
                	    if (pembayaran == 1) {
                	        System.out.println("Uang Dibayar: Rp" + uangBayar);
                	        System.out.println("Kembalian: Rp" + (uangBayar - transaksi.getTotalBayar()));
                	    }
                	    daftarTransaksi.add(transaksi);
                }

                break;

            case 3:
                System.out.println("\n===== LAPORAN PENJUALAN HARIAN =====");

                double totalPendapatan = 0;
                int jumlahTransaksi = 0;

                for (Transaksi t : daftarTransaksi) {
                    if (t.getTanggalTransaksi().equals(java.time.LocalDate.now())) {
                        totalPendapatan += t.getTotalBayar();
                        jumlahTransaksi++;
                    }
                }

                System.out.println("Tanggal: " + java.time.LocalDate.now());
                System.out.println("Jumlah Transaksi: " + jumlahTransaksi);
                System.out.println("Total Pendapatan: Rp" + totalPendapatan);

                System.out.println("\n===== PRODUK DENGAN STOK RENDAH =====");

                boolean adaStokRendah = false;

                for (Produk produk : daftarProduk) {
                    if (produk.getStok() < 10) {
                        System.out.println(produk);
                        adaStokRendah = true;
                    }
                }

                if (!adaStokRendah) {
                    System.out.println("Tidak ada produk dengan stok rendah.");
                }

                System.out.println("\n===== TOP 3 PRODUK TERLARIS =====");

                HashMap<String, Integer> jumlahTerjual = new HashMap<>();

                for (Transaksi t : daftarTransaksi) {
                    for (int i = 0; i < t.getDaftarProduk().size(); i++) {
                        Produk produk = t.getDaftarProduk().get(i);
                        int jumlah = t.getJumlahProduk().get(i);

                        jumlahTerjual.put(
                            produk.getId(),
                            jumlahTerjual.getOrDefault(produk.getId(), 0) + jumlah
                        );
                    }
                }

                ArrayList<Produk> urutanProduk = new ArrayList<>(daftarProduk);

                Collections.sort(urutanProduk, (p1, p2) ->
                    Integer.compare(
                        jumlahTerjual.getOrDefault(p2.getId(), 0),
                        jumlahTerjual.getOrDefault(p1.getId(), 0)
                    )
                );

                int batas = Math.min(3, urutanProduk.size());

                for (int i = 0; i < batas; i++) {
                    Produk produk = urutanProduk.get(i);
                    int jumlah = jumlahTerjual.getOrDefault(produk.getId(), 0);

                    if (jumlah > 0) {
                        System.out.println(
                            (i + 1) + ". " + produk.getNama()
                            + " - Terjual: " + jumlah + " unit"
                        );
                    }
                }
                break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}
