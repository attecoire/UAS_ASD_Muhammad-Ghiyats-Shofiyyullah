/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
import java.util.Scanner;
public class Main {
    private static final ProductLinkedList katalog = new ProductLinkedList();
    private static final ProductBST bstProduk = new ProductBST();
    private static final OrderQueue antreanPesanan = new OrderQueue(50);
    private static final OrderHistoryStack riwayatAksi = new OrderHistoryStack(100);
    private static final CourierCircularList daftarKurir = new CourierCircularList();
    private static final DeliveryGraph petaRute = new DeliveryGraph();
    private static int nomorUrutOrder = 1;

    public static void main(String[] args) {
        muatDataAwal();
        Scanner scanner = new Scanner(System.in);
        boolean jalan = true;

        while (jalan) {
            tampilMenu();
            System.out.print("Pilih menu: ");
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1" -> lihatKatalog(scanner);
                case "2" -> tambahProduk(scanner);
                case "3" -> buatPesananMasuk(scanner);
                case "4" -> prosesPesananDanKurir(scanner);
                case "5" -> undoAksiTerakhir();
                case "6" -> kelolaBSTProduk(scanner);
                case "7" -> kelolaRuteGraf(scanner);
                case "8" -> laporanRekursifDanStatus(scanner);
                case "0" -> {
                    jalan = false;
                    System.out.println("Program KurirUMKM selesai.");
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }

    private static void tampilMenu() {
        System.out.println("\n=== KURIR UMKM — SISTEM GUDANG & PENGIRIMAN (SDGs 8 & 9) ===");
        System.out.println("1. Lihat Katalog Produk (Linked List) & Antrean Pesanan (Queue)");
        System.out.println("2. Tambah Produk Baru ke Katalog & BST");
        System.out.println("3. Input Pesanan Masuk ke Antrean (Enqueue + Push Undo)");
        System.out.println("4. Proses Pesanan Berikutnya & Tugaskan Kurir (Dequeue + Circular List)");
        System.out.println("5. Undo Aksi Terakhir (Stack)");
        System.out.println("6. Pencarian & Traversal Produk (BST + Hapus 2 Anak)");
        System.out.println("7. Cek Rute Terpendek Dijkstra, BFS & Keterhubungan Graf");
        System.out.println("8. Hitung Rekursif (Stok Kategori & Total Nilai Antrean) + Daftar Kurir");
        System.out.println("0. Keluar");
    }

    private static void lihatKatalog(Scanner scanner) {
        System.out.println("\n--- Katalog Produk (Linked List) ---");
        katalog.tampil();
        System.out.println("\n--- Antrean Pesanan Masuk (Queue) ---");
        antreanPesanan.print();
        System.out.print("\nCari SKU di Linked List (kosongkan jika tidak): ");
        String sku = scanner.nextLine().trim();
        if (!sku.isEmpty()) {
            Product p = katalog.cari(sku);
            System.out.println(p != null ? "Ditemukan: " + p : "Produk SKU " + sku + " tidak ditemukan.");
        }
    }

    private static void tambahProduk(Scanner scanner) {
        System.out.print("SKU: ");
        String sku = scanner.nextLine().trim();
        System.out.print("Nama Produk: ");
        String nama = scanner.nextLine().trim();
        System.out.print("Kategori (Kuliner/Kriya/Fashion/Pertanian): ");
        String kategori = scanner.nextLine().trim();
        System.out.print("Harga: ");
        double harga = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Stok: ");
        int stok = Integer.parseInt(scanner.nextLine().trim());

        Product baru = new Product(sku, nama, kategori, harga, stok);
        katalog.insertBelakang(baru);
        bstProduk.insert(baru);
        System.out.println("Produk berhasil ditambahkan ke Linked List dan BST.");
    }

    private static void buatPesananMasuk(Scanner scanner) {
        if (antreanPesanan.isFull()) {
            System.out.println("Antrean pesanan penuh!");
            return;
        }
        System.out.print("Nama Pelanggan: ");
        String pelanggan = scanner.nextLine().trim();
        petaRute.tampilLokasi();
        System.out.print("Tujuan Lokasi: ");
        String tujuan = scanner.nextLine().trim();
        if (!petaRute.adaSimpul(tujuan)) {
            System.out.println("Tujuan lokasi tidak ada di graf rute.");
            return;
        }
        System.out.print("SKU Produk: ");
        String sku = scanner.nextLine().trim();
        Product produk = bstProduk.search(sku);
        if (produk == null) {
            System.out.println("Produk dengan SKU " + sku + " tidak ditemukan.");
            return;
        }
        System.out.print("Jumlah: ");
        int jumlah = Integer.parseInt(scanner.nextLine().trim());
        if (jumlah <= 0 || produk.getStok() < jumlah) {
            System.out.println("Jumlah tidak valid atau stok tidak mencukupi (stok: " + produk.getStok() + ").");
            return;
        }

        produk.setStok(produk.getStok() - jumlah);
        String idOrder = String.format("ORD-%03d", nomorUrutOrder++);
        Order order = new Order(idOrder, pelanggan, tujuan, produk.getSku(), jumlah, produk.getHarga() * jumlah);

        if (antreanPesanan.enqueue(order)) {
            Order snapshot = new Order(idOrder, pelanggan, tujuan, produk.getSku(), jumlah, order.getTotalHarga());
            snapshot.setStatus(order.getStatus());
            snapshot.setKurirDitugaskan(order.getKurirDitugaskan());
            riwayatAksi.push(new OrderAction("ENQUEUE_ORDER", snapshot, order.getStatus(), order.getKurirDitugaskan()));
            System.out.println("Pesanan masuk antrean: " + order);
        }
    }

    private static void prosesPesananDanKurir(Scanner scanner) {
        if (antreanPesanan.isEmpty()) {
            System.out.println("Antrean pesanan kosong, tidak ada pesanan yang diproses.");
            return;
        }
        if (daftarKurir.getSize() == 0) {
            System.out.println("Tidak ada kurir aktif.");
            return;
        }

        Order order = antreanPesanan.dequeue();
        String statusLama = order.getStatus();
        String kurirLama = order.getKurirDitugaskan();

        String kurirTerpilih = daftarKurir.putarKeBerikutnya();
        order.setKurirDitugaskan(kurirTerpilih);
        order.setStatus("DIKIRIM");

        Order snapshot = new Order(order.getIdPesanan(), order.getNamaPelanggan(), order.getTujuanLokasi(),
                order.getSkuProduk(), order.getJumlah(), order.getTotalHarga());
        snapshot.setStatus(order.getStatus());
        snapshot.setKurirDitugaskan(order.getKurirDitugaskan());

        riwayatAksi.push(new OrderAction("ASSIGN_COURIER", snapshot, statusLama, kurirLama));

        System.out.println("Diproses: " + order);
        petaRute.cariRuteTerpendekDijkstra("GudangPusat", order.getTujuanLokasi());
        System.out.print("Tekan Enter untuk kembali ke menu...");
        scanner.nextLine();
    }

    private static void undoAksiTerakhir() {
        if (riwayatAksi.isEmpty()) {
            System.out.println("Tidak ada aksi di Stack untuk di-undo.");
            return;
        }
        OrderAction last = riwayatAksi.pop();
        Order snap = last.getOrderSnapshot();

        if ("ENQUEUE_ORDER".equals(last.getJenisAksi())) {
            Product p = bstProduk.search(snap.getSkuProduk());
            if (p != null) {
                p.setStok(p.getStok() + snap.getJumlah());
            }
            System.out.println("Undo ENQUEUE_ORDER: stok produk " + snap.getSkuProduk()
                    + " dikembalikan +" + snap.getJumlah() + " (Order " + snap.getIdPesanan() + " dibatalkan).");
        } else if ("ASSIGN_COURIER".equals(last.getJenisAksi())) {
            antreanPesanan.enqueue(snap);
            snap.setStatus(last.getStatusSebelumnya());
            snap.setKurirDitugaskan(last.getKurirSebelumnya());
            System.out.println("Undo ASSIGN_COURIER: Order " + snap.getIdPesanan()
                    + " dikembalikan ke antrean dengan status " + snap.getStatus());
        }
    }

    private static void kelolaBSTProduk(Scanner scanner) {
        System.out.println("\n--- BST Produk ---");
        System.out.println("Min SKU: " + bstProduk.min());
        System.out.println("Max SKU: " + bstProduk.max());
        System.out.println("Inorder:");
        bstProduk.inorder();
        System.out.println("Preorder:");
        bstProduk.preorder();
        System.out.println("Postorder:");
        bstProduk.postorder();

        System.out.print("\nCari SKU di BST (kosongkan jika lewati): ");
        String cari = scanner.nextLine().trim();
        if (!cari.isEmpty()) {
            Product found = bstProduk.search(cari);
            System.out.println(found != null ? "Hasil BST: " + found : "SKU tidak ditemukan di BST.");
        }

        System.out.print("Hapus SKU di BST [termasuk 2 anak] (kosongkan jika lewati): ");
        String hapusSku = scanner.nextLine().trim();
        if (!hapusSku.isEmpty()) {
            boolean terhapus = bstProduk.delete(hapusSku) && katalog.hapus(hapusSku);
            System.out.println(terhapus ? "SKU " + hapusSku + " berhasil dihapus." : "SKU tidak ditemukan.");
        }
    }

    private static void kelolaRuteGraf(Scanner scanner) {
        System.out.printf("\nGraf memiliki %d simpul dan %d sisi. Terhubung penuh (BFS): %s%n",
                petaRute.jumlahSimpul(), petaRute.jumlahSisi(), petaRute.isConnected() ? "YA" : "TIDAK");
        petaRute.tampilLokasi();
        System.out.print("Asal: ");
        String asal = scanner.nextLine().trim();
        System.out.print("Tujuan: ");
        String tujuan = scanner.nextLine().trim();

        petaRute.cariRuteTerpendekDijkstra(asal, tujuan);
        System.out.println("Urutan BFS dari " + asal + ": " + petaRute.bfsTraversal(asal));
    }

    private static void laporanRekursifDanStatus(Scanner scanner) {
        System.out.print("Masukkan nama kategori untuk hitung total stok rekursif (Kuliner/Kriya/Fashion/Pertanian): ");
        String kat = scanner.nextLine().trim();
        int totalStok = katalog.hitungTotalStokKategori(kat);
        double totalNilaiAntrean = antreanPesanan.hitungTotalNilaiRekursif();

        System.out.printf("Total stok kategori [%s] (Rekursif): %d unit%n", kat, totalStok);
        System.out.printf("Total nilai pesanan di antrean (Rekursif): Rp%.0f%n", totalNilaiAntrean);
        System.out.println("\n--- Rotasi Kurir (Circular Linked List) ---");
        daftarKurir.tampilSemuaKurir();
        System.out.println("Stack kosong? " + riwayatAksi.isEmpty() + " | Queue kosong? " + antreanPesanan.isEmpty());
    }

    private static void muatDataAwal() {
        Product[] dataProduk = {
                new Product("SKU-105", "Kopi Liberika Meratus", "Kuliner", 45000, 30),
                new Product("SKU-102", "Sasirangan Jumputan Alam", "Fashion", 185000, 15),
                new Product("SKU-108", "Anyaman Purun Tas", "Kriya", 75000, 22),
                new Product("SKU-101", "Amplang Ikan Tenggiri", "Kuliner", 28000, 50),
                new Product("SKU-104", "Madumurni Hutan Loksado", "Kuliner", 95000, 18),
                new Product("SKU-110", "Topi Anyam Bambu", "Kriya", 55000, 20),
                new Product("SKU-107", "Kaus Bordir Borneo", "Fashion", 110000, 25),
                new Product("SKU-103", "Sambal Acan Kemasan", "Kuliner", 24000, 40),
                new Product("SKU-109", "Dompet Kulit Sasirangan", "Fashion", 85000, 16),
                new Product("SKU-106", "Keripik Mandai Lahan", "Kuliner", 32000, 35),
                new Product("SKU-112", "Beras Siam Unus Lokal", "Pertanian", 68000, 45),
                new Product("SKU-115", "Pupuk Organik Kompos", "Pertanian", 40000, 28),
                new Product("SKU-111", "Selendang Tenun Pagatan", "Fashion", 210000, 12),
                new Product("SKU-114", "Gula Aren Cair Organik", "Pertanian", 38000, 26),
                new Product("SKU-118", "Lampu Hias Rotan", "Kriya", 130000, 14),
                new Product("SKU-113", "Dodol Kandangan Original", "Kuliner", 30000, 32),
                new Product("SKU-116", "Benih Cabai Rawit Unggul", "Pertanian", 25000, 38),
                new Product("SKU-119", "Kemeja Batik Motif Sungai", "Fashion", 155000, 19),
                new Product("SKU-117", "Keranjang Belanja Pandan", "Kriya", 62000, 24),
                new Product("SKU-120", "Teh Rosela Kering Lokal", "Pertanian", 29000, 27)
        };

        for (Product p : dataProduk) {
            katalog.insertBelakang(p);
            bstProduk.insert(p);
        }

        daftarKurir.insert("Rizky");
        daftarKurir.insert("Aulia");
        daftarKurir.insert("Dimas");
        daftarKurir.insert("Nadia");
        daftarKurir.insert("Fajar");

        petaRute.muatDataDefault();
    }
}
