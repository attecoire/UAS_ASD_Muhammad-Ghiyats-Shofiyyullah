/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
public class ProductBST {
    private static class Node {
        Product data;
        Node left;
        Node right;

        Node(Product data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(Product p) {
        root = insertRec(root, p);
    }

    private Node insertRec(Node curr, Product p) {
        if (curr == null) {
            return new Node(p);
        }
        int cmp = p.getSku().compareToIgnoreCase(curr.data.getSku());
        if (cmp < 0) {
            curr.left = insertRec(curr.left, p);
        } else if (cmp > 0) {
            curr.right = insertRec(curr.right, p);
        } else {
            curr.data = p;
        }
        return curr;
    }

    public Product search(String sku) {
        return searchRec(root, sku);
    }

    private Product searchRec(Node curr, String sku) {
        if (curr == null) {
            return null;
        }
        int cmp = sku.compareToIgnoreCase(curr.data.getSku());
        if (cmp == 0) {
            return curr.data;
        }
        return cmp < 0 ? searchRec(curr.left, sku) : searchRec(curr.right, sku);
    }

    public void inorder() {
        if (root == null) {
            System.out.println("BST kosong.");
            return;
        }
        inorderRec(root);
    }

    private void inorderRec(Node curr) {
        if (curr == null) {
            return;
        }
        inorderRec(curr.left);
        System.out.println("  " + curr.data);
        inorderRec(curr.right);
    }

    public void preorder() {
        if (root == null) {
            System.out.println("BST kosong.");
            return;
        }
        preorderRec(root);
    }

    private void preorderRec(Node curr) {
        if (curr == null) {
            return;
        }
        System.out.println("  " + curr.data);
        preorderRec(curr.left);
        preorderRec(curr.right);
    }

    public void postorder() {
        if (root == null) {
            System.out.println("BST kosong.");
            return;
        }
        postorderRec(root);
    }

    private void postorderRec(Node curr) {
        if (curr == null) {
            return;
        }
        postorderRec(curr.left);
        postorderRec(curr.right);
        System.out.println("  " + curr.data);
    }

    public Product min() {
        if (root == null) {
            return null;
        }
        Node curr = root;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.data;
    }

    public Product max() {
        if (root == null) {
            return null;
        }
        Node curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.data;
    }

    // Fitur Pengayaan: hapus simpul BST (termasuk kasus 2 anak menggunakan successor inorder)
    public boolean delete(String sku) {
        if (search(sku) == null) {
            return false;
        }
        root = deleteRec(root, sku);
        return true;
    }

    private Node deleteRec(Node curr, String sku) {
        if (curr == null) {
            return null;
        }
        int cmp = sku.compareToIgnoreCase(curr.data.getSku());
        if (cmp < 0) {
            curr.left = deleteRec(curr.left, sku);
        } else if (cmp > 0) {
            curr.right = deleteRec(curr.right, sku);
        } else {
            if (curr.left == null) {
                return curr.right;
            }
            if (curr.right == null) {
                return curr.left;
            }
            Node successor = minNode(curr.right);
            curr.data = successor.data;
            curr.right = deleteRec(curr.right, successor.data.getSku());
        }
        return curr;
    }

    private Node minNode(Node curr) {
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr;
    }
}
