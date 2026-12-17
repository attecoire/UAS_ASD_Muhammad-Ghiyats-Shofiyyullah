/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class Product {
    private String sku;
    private String nama;
    private String kategori;
    private double harga;
    private int stok;

    public Product(String sku, String nama, String kategori, double harga, int stok) {
        this.sku = sku;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    public String getSku() {
        return sku;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Kategori: %s | Harga: Rp%.0f | Stok: %d",
                sku, nama, kategori, harga, stok);
    }
}

