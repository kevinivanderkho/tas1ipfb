# Sistem Manajemen Toko Retail 

## Anggota Tim dan Pembagian Tugas
- (REVA AZARINE GRYSELDA) : Manajemen Produk
- (KEVIN IVANDER KHO) : Pemrosesan Transaksi
- ( AARON EAGAN & SABRINA ACINTHIA) : Laporan & Analitik

## Cara Menjalankan
1. Buka project di Eclipse (File > Import > Existing Projects into Workspace).
2. Jalankan Main.java.
3. Data tersimpan otomatis di produk.txt dan transaksi.txt (folder project).

## Daftar Kelas
| Kelas | Field | Keterangan |
|---|---|---|
| Produk | id (String), nama (String), kategori (String), harga (double), stok (int) | Data produk, getter/setter, toString() |
| Transaksi | idTransaksi (String), tanggalTransaksi (LocalDate), daftarProduk (ArrayList<Produk>), jumlahProduk (ArrayList<Integer>), totalHarga (double), diskon (double), metodePembayaran (String) | Keranjang, hitung diskon, struk |
| StokTidakCukupException | - | Custom exception saat stok kurang |
| DataStorage | FILE_PRODUK, FILE_TRANSAKSI (String) | Simpan dan muat data ke file teks |
| Main | - | Menu utama dan alur program |

## Aturan Diskon
- Total >= Rp100.000 : diskon 10%
- Total >= Rp50.000  : diskon 5%
- Di bawah itu       : tanpa diskon

## Konsep Java yang Dipakai
Scanner dan System.out, kelas dan objek (konstruktor, getter/setter, toString),
if/switch dan while/for/do-while, ArrayList dan HashMap,
try-catch (InputMismatchException, NumberFormatException, IOException),
custom exception, file I/O.

