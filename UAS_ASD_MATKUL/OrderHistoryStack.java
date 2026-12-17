/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class OrderHistoryStack {
    private OrderAction[] data;
    private int top;
    private int kapasitas;

    public OrderHistoryStack(int kapasitas) {
        this.kapasitas = kapasitas;
        this.data = new OrderAction[kapasitas];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == kapasitas - 1;
    }

    public boolean push(OrderAction action) {
        if (isFull()) {
            return false;
        }
        data[++top] = action;
        return true;
    }

    public OrderAction pop() {
        if (isEmpty()) {
            return null;
        }
        OrderAction popped = data[top];
        data[top--] = null;
        return popped;
    }

    public OrderAction peek() {
        if (isEmpty()) {
            return null;
        }
        return data[top];
    }

    public void clear() {
        for (int i = 0; i <= top; i++) {
            data[i] = null;
        }
        top = -1;
    }

    public void tampilRiwayat() {
        if (isEmpty()) {
            System.out.println("Riwayat aksi kosong.");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println((top - i + 1) + ". " + data[i]);
        }
    }
}
