/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class ProductLinkedList {
    private static class Node {
        Product data;
        Node next;

        Node(Product data) {
            this.data = data;
        }
    }

    private Node head;

    public void insertDepan(Product p) {
        Node baru = new Node(p);
        baru.next = head;
        head = baru;
    }

    public void insertBelakang(Product p) {
        Node baru = new Node(p);
        if (head == null) {
            head = baru;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = baru;
    }

    public boolean hapus(String sku) {
        if (head == null) {
            return false;
        }
        if (head.data.getSku().equalsIgnoreCase(sku)) {
            head = head.next;
            return true;
        }
        Node prev = head;
        Node curr = head.next;
        while (curr != null) {
            if (curr.data.getSku().equalsIgnoreCase(sku)) {
                prev.next = curr.next;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public Product cari(String sku) {
        Node curr = head;
        while (curr != null) {
            if (curr.data.getSku().equalsIgnoreCase(sku)) {
                return curr.data;
            }
            curr = curr.next;
        }
        return null;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("Katalog produk kosong.");
            return;
        }
        Node curr = head;
        int idx = 1;
        while (curr != null) {
            System.out.println(idx + ". " + curr.data);
            curr = curr.next;
            idx++;
        }
    }

    // P09 Rekursi #1: menjumlahkan stok produk berdasarkan kategori
    public int hitungTotalStokKategori(String kategori) {
        return hitungStokRekursif(head, kategori);
    }

    private int hitungStokRekursif(Node curr, String kategori) {
        if (curr == null) {
            return 0; // base case
        }
        int stokSaatIni = curr.data.getKategori().equalsIgnoreCase(kategori) ? curr.data.getStok() : 0;
        return stokSaatIni + hitungStokRekursif(curr.next, kategori);
    }
}
