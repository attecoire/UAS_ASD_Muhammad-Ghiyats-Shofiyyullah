/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class Order {
    private String idPesanan;
    private String namaPelanggan;
    private String tujuanLokasi;
    private String skuProduk;
    private int jumlah;
    private double totalHarga;
    private String status;
    private String kurirDitugaskan;

    public Order(String idPesanan, String namaPelanggan, String tujuanLokasi,
                 String skuProduk, int jumlah, double totalHarga) {
        this.idPesanan = idPesanan;
        this.namaPelanggan = namaPelanggan;
        this.tujuanLokasi = tujuanLokasi;
        this.skuProduk = skuProduk;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.status = "MENUNGGU";
        this.kurirDitugaskan = "-";
    }

    public String getIdPesanan() {
        return idPesanan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getTujuanLokasi() {
        return tujuanLokasi;
    }

    public String getSkuProduk() {
        return skuProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKurirDitugaskan() {
        return kurirDitugaskan;
    }

    public void setKurirDitugaskan(String kurirDitugaskan) {
        this.kurirDitugaskan = kurirDitugaskan;
    }

    @Override
    public String toString() {
        return String.format("Order %s | %s -> %s | %s (x%d) | Total: Rp%.0f | Status: %s | Kurir: %s",
                idPesanan, namaPelanggan, tujuanLokasi, skuProduk, jumlah, totalHarga, status, kurirDitugaskan);
    }
}
