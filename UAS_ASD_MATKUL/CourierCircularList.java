/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class CourierCircularList {
    private static class Node {
        String namaKurir;
        int jumlahTugas;
        Node next;

        Node(String namaKurir) {
            this.namaKurir = namaKurir;
            this.jumlahTugas = 0;
        }
    }

    private Node tail;
    private Node current;
    private int size;

    public void insert(String namaKurir) {
        Node baru = new Node(namaKurir);
        if (tail == null) {
            tail = baru;
            tail.next = tail;
            current = tail;
        } else {
            baru.next = tail.next;
            tail.next = baru;
            tail = baru;
        }
        size++;
    }

    public boolean hapus(String namaKurir) {
        if (tail == null) {
            return false;
        }
        Node prev = tail;
        Node curr = tail.next;
        for (int i = 0; i < size; i++) {
            if (curr.namaKurir.equalsIgnoreCase(namaKurir)) {
                if (size == 1) {
                    tail = null;
                    current = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) {
                        tail = prev;
                    }
                    if (curr == current) {
                        current = curr.next;
                    }
                }
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public String putarKeBerikutnya() {
        if (current == null) {
            return null;
        }
        String terpilih = current.namaKurir;
        current.jumlahTugas++;
        current = current.next;
        return terpilih;
    }

    public String lihatGiliranSaatIni() {
        return current != null ? current.namaKurir : null;
    }

    public void tampilSemuaKurir() {
        if (tail == null) {
            System.out.println("Belum ada kurir terdaftar.");
            return;
        }
        Node curr = tail.next;
        for (int i = 0; i < size; i++) {
            String penanda = (curr == current) ? " <-- GILIRAN BERIKUTNYA" : "";
            System.out.printf("%d. %s (Tugas: %d)%s%n", i + 1, curr.namaKurir, curr.jumlahTugas, penanda);
            curr = curr.next;
        }
    }

    public int getSize() {
        return size;
    }
}
