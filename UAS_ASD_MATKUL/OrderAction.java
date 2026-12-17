/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class OrderAction {
    private String jenisAksi; // "ENQUEUE_ORDER" atau "ASSIGN_COURIER"
    private Order orderSnapshot;
    private String statusSebelumnya;
    private String kurirSebelumnya;

    public OrderAction(String jenisAksi, Order orderSnapshot, String statusSebelumnya, String kurirSebelumnya) {
        this.jenisAksi = jenisAksi;
        this.orderSnapshot = orderSnapshot;
        this.statusSebelumnya = statusSebelumnya;
        this.kurirSebelumnya = kurirSebelumnya;
    }

    public String getJenisAksi() {
        return jenisAksi;
    }

    public Order getOrderSnapshot() {
        return orderSnapshot;
    }

    public String getStatusSebelumnya() {
        return statusSebelumnya;
    }

    public String getKurirSebelumnya() {
        return kurirSebelumnya;
    }

    @Override
    public String toString() {
        return jenisAksi + " pada Order " + orderSnapshot.getIdPesanan()
                + " (status sebelumnya: " + statusSebelumnya + ", kurir: " + kurirSebelumnya + ")";
    }
}
