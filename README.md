# UAS_ASD_Muhammad-Ghiyats-Shofiyyullah
Ujian Akhir Semester Analisis Struktur Data

KurirUMKM — Sistem Gudang dan Pengiriman UMKM Lokal
Proek Ujian Akhir Semester (UAS) Mata Kuliah Analisis Struktur Data menggunakan bahasa pemrograman Java (JDK 17+). Aplikasi konsol ini dirancang untuk membantu UMKM lokal mengelola katalog produk, antrean pesanan, rotasi kurir, pembatalan transaksi, serta pencarian rute pengiriman terpendek secara efisien.

Keterkaitan dengan SDGs
Proyek ini mendukung pencapaian Sustainable Development Goals (SDGs):
SDG 8 (Pekerjaan Layak dan Pertumbuhan Ekonomi): Meningkatkan efisiensi operasional dan keadilan pembagian tugas kurir lokal bagi pelaku UMKM.
SDG 9 (Industri, Inovasi, dan Infrastruktur): Menerapkan digitalisasi manajemen gudang dan optimasi jalur distribusi berbasis algoritma.

Pemetaan Struktur Data (P09–P15)
Seluruh struktur data inti diimplementasikan secara mandiri (from scratch) tanpa menggunakan pustaka koleksi bawaan seperti java.util.LinkedList, Stack, ArrayDeque, atau TreeMap:
P09
Rekursi
ProductLinkedList, OrderQueue
Menghitung total stok produk per kategori dan total nilai pesanan di antrean secara rekursif.

P10
Linked List Non-Circular
ProductLinkedList.java
Pengelolaan data master katalog produk (insertDepan, insertBelakang, hapus, cari, tampil).

P11
Circular Linked List
CourierCircularList.java
Rotasi pembagian tugas kurir secara bergiliran (round-robin).

P12
Stack
OrderHistoryStack.java
Penyimpanan riwayat aksi dan fitur undo transaksi/pesanan (push, pop, peek, isEmpty, isFull, clear).

P13
Queue
OrderQueue.java
Antrean pesanan masuk dengan prinsip FIFO (enqueue, dequeue, isEmpty, isFull, clear, print).

P14
Binary Search Tree (BST)
ProductBST.java
Pencarian cepat produk berdasarkan SKU, traversal (inorder, preorder, postorder), min/max, serta penghapusan simpul dua anak.

P15
Graf Berbobot
DeliveryGraph.java
Pemodelan jaringan lokasi pengiriman (8 simpul, 12 sisi), traversal BFS, deteksi keterhubungan graf, dan pencarian rute terpendek dengan algoritma Dijkstra.

Fitur Pengayaan
Hapus Simpul BST Dua Anak menggunakan inorder successor di ProductBST.java.
Deteksi Keterhubungan Graf menggunakan Breadth-First Search (BFS) di DeliveryGraph.java.

Struktur Direktori
src/
└── uas/
    └── kurirumkm/
        ├── Product.java
        ├── Order.java
        ├── OrderAction.java
        ├── ProductLinkedList.java
        ├── CourierCircularList.java
        ├── OrderHistoryStack.java
        ├── OrderQueue.java
        ├── ProductBST.java
        ├── DeliveryGraph.java
        └── Main.java


Data Awal (Default Seed)
Saat program dijalankan, data fiktif berikut akan dimuat secara otomatis:
20 data produk UMKM (kategori: Kuliner, Fashion, Kriya, Pertanian).
5 kurir lokal dalam daftar rotasi circular linked list.
8 simpul lokasi dan 12 sisi rute jalan berbobot jarak (km).

Cara Menjalankan Program
Melalui Apache NetBeans
Buka Apache NetBeans.
Buat proyek baru: File → New Project → Java Application (Java with Ant / Maven).
Buat package bernama uas.kurirumkm di dalam folder Source Packages.
Salin seluruh file .java dari folder src/uas/kurirumkm/ ke dalam package tersebut.
Klik kanan pada Main.java lalu pilih Run File (atau tekan Shift + F6).

Melalui Terminal / Command Prompt
Pastikan JDK 17 atau lebih baru sudah terpasang, lalu jalankan perintah berikut dari direktori root proyek:
javac -d out src/uas/kurirumkm/*.java
java -cp out uas.kurirumkm.Main


Menu Aplikasi Konsol
Lihat Katalog Produk (Linked List) & Antrean Pesanan (Queue)
Tambah Produk Baru ke Katalog & BST
Input Pesanan Masuk ke Antrean (Enqueue + Push Undo)
Proses Pesanan Berikutnya & Tugaskan Kurir (Dequeue + Circular List + Dijkstra)
Undo Aksi Terakhir (Stack)
Pencarian & Traversal Produk (BST + Hapus 2 Anak)
Cek Rute Terpendek Dijkstra, BFS & Keterhubungan Graf
Hitung Rekursif (Stok Kategori & Total Nilai Antrean) + Daftar Kurir

Identitas 
Nama: Muhammad Ghiyats Shofiyyullah
NIM: 2511016210014



