/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class OrderQueue {
    private Order[] data;
    private int front;
    private int rear;
    private int size;
    private int kapasitas;

    public OrderQueue(int kapasitas) {
        this.kapasitas = kapasitas;
        this.data = new Order[kapasitas];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == kapasitas;
    }

    public boolean enqueue(Order order) {
        if (isFull()) {
            return false;
        }
        rear = (rear + 1) % kapasitas;
        data[rear] = order;
        size++;
        return true;
    }

    public Order dequeue() {
        if (isEmpty()) {
            return null;
        }
        Order keluar = data[front];
        data[front] = null;
        front = (front + 1) % kapasitas;
        size--;
        return keluar;
    }

    public void clear() {
        for (int i = 0; i < kapasitas; i++) {
            data[i] = null;
        }
        front = 0;
        rear = -1;
        size = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Antrean pesanan kosong.");
            return;
        }
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % kapasitas;
            System.out.println((i + 1) + ". " + data[idx]);
        }
    }

    // P09 Rekursi #2: menjumlahkan total nilai seluruh pesanan dalam antrean
    public double hitungTotalNilaiRekursif() {
        return totalNilaiHelper(0);
    }

    private double totalNilaiHelper(int offset) {
        if (offset >= size) {
            return 0.0; // base case
        }
        int idx = (front + offset) % kapasitas;
        return data[idx].getTotalHarga() + totalNilaiHelper(offset + 1);
    }
}
