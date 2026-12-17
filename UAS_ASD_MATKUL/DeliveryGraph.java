/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UAS_ASD_MATKUL;

/**
 *
 * @author mhide
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
public class DeliveryGraph {
    private static class Edge {
        String tujuan;
        double jarakKm;

        Edge(String tujuan, double jarakKm) {
            this.tujuan = tujuan;
            this.jarakKm = jarakKm;
        }
    }

    private Map<String, List<Edge>> adjList = new HashMap<>();

    public void tambahSimpul(String namaLokasi) {
        adjList.putIfAbsent(namaLokasi, new ArrayList<>());
    }

    public void tambahSisi(String asal, String tujuan, double jarakKm) {
        tambahSimpul(asal);
        tambahSimpul(tujuan);
        adjList.get(asal).add(new Edge(tujuan, jarakKm));
        adjList.get(tujuan).add(new Edge(asal, jarakKm));
    }

    public boolean adaSimpul(String lokasi) {
        return adjList.containsKey(lokasi);
    }

    public void tampilLokasi() {
        List<String> lokasi = new ArrayList<>(adjList.keySet());
        Collections.sort(lokasi);
        System.out.println("Daftar Simpul Lokasi (" + lokasi.size() + " simpul): " + String.join(", ", lokasi));
    }

    public List<String> bfsTraversal(String mulai) {
        List<String> urutan = new ArrayList<>();
        if (!adjList.containsKey(mulai)) {
            return urutan;
        }
        java.util.Set<String> dikunjungi = new java.util.HashSet<>();
        java.util.Queue<String> antrean = new LinkedList<>();
        dikunjungi.add(mulai);
        antrean.add(mulai);

        while (!antrean.isEmpty()) {
            String kini = antrean.poll();
            urutan.add(kini);
            for (Edge e : adjList.get(kini)) {
                if (!dikunjungi.contains(e.tujuan)) {
                    dikunjungi.add(e.tujuan);
                    antrean.add(e.tujuan);
                }
            }
        }
        return urutan;
    }

    // Fitur Pengayaan: deteksi apakah seluruh simpul graf terhubung
    public boolean isConnected() {
        if (adjList.isEmpty()) {
            return true;
        }
        String simpulAwal = adjList.keySet().iterator().next();
        return bfsTraversal(simpulAwal).size() == adjList.size();
    }

    public void cariRuteTerpendekDijkstra(String asal, String tujuan) {
        if (!adjList.containsKey(asal) || !adjList.containsKey(tujuan)) {
            System.out.println("Lokasi asal atau tujuan tidak ditemukan di peta rute.");
            return;
        }

        Map<String, Double> jarak = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        for (String node : adjList.keySet()) {
            jarak.put(node, Double.POSITIVE_INFINITY);
        }
        jarak.put(asal, 0.0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(jarak::get));
        pq.add(asal);

        while (!pq.isEmpty()) {
            String kini = pq.poll();
            if (kini.equals(tujuan)) {
                break;
            }
            for (Edge e : adjList.get(kini)) {
                double jarakBaru = jarak.get(kini) + e.jarakKm;
                if (jarakBaru < jarak.get(e.tujuan)) {
                    jarak.put(e.tujuan, jarakBaru);
                    parent.put(e.tujuan, kini);
                    pq.remove(e.tujuan);
                    pq.add(e.tujuan);
                }
            }
        }

        double totalJarak = jarak.get(tujuan);
        if (Double.isInfinite(totalJarak)) {
            System.out.println("Tidak ada jalur terhubung dari " + asal + " ke " + tujuan + " (graf tak terhubung pada segmen ini).");
            return;
        }

        List<String> jalur = new ArrayList<>();
        String curr = tujuan;
        while (curr != null) {
            jalur.add(curr);
            curr = parent.get(curr);
        }
        Collections.reverse(jalur);

        System.out.printf("Rute terpendek (%s -> %s): %s | Total Jarak: %.1f km%n",
                asal, tujuan, String.join(" -> ", jalur), totalJarak);
    }

    public int jumlahSimpul() {
        return adjList.size();
    }

    public int jumlahSisi() {
        int total = 0;
        for (List<Edge> edges : adjList.values()) {
            total += edges.size();
        }
        return total / 2; // graf tak berarah direpresentasikan dua arah
    }

    public void muatDataDefault() {
        List<String> simpul = Arrays.asList(
                "GudangPusat", "BanjarmasinTengah", "BanjarmasinUtara", "BanjarmasinSelatan",
                "BanjarmasinTimur", "BanjarmasinBarat", "Banjarbaru", "Martapura"
        );
        for (String s : simpul) {
            tambahSimpul(s);
        }

        // 12 sisi rute jalan berbobot jarak (km)
        tambahSisi("GudangPusat", "BanjarmasinTengah", 2.4);
        tambahSisi("GudangPusat", "BanjarmasinTimur", 3.1);
        tambahSisi("GudangPusat", "Banjarbaru", 18.5);
        tambahSisi("BanjarmasinTengah", "BanjarmasinUtara", 4.2);
        tambahSisi("BanjarmasinTengah", "BanjarmasinSelatan", 3.8);
        tambahSisi("BanjarmasinTengah", "BanjarmasinBarat", 3.5);
        tambahSisi("BanjarmasinUtara", "BanjarmasinBarat", 4.9);
        tambahSisi("BanjarmasinSelatan", "BanjarmasinTimur", 4.4);
        tambahSisi("BanjarmasinTimur", "Banjarbaru", 16.2);
        tambahSisi("BanjarmasinSelatan", "Banjarbaru", 21.0);
        tambahSisi("Banjarbaru", "Martapura", 6.5);
        tambahSisi("BanjarmasinTimur", "Martapura", 22.4);
    }
}
