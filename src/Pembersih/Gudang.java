
package Pembersih;

import java.io.*;
import java.util.ArrayList;

public class Gudang {
    private ArrayList<Produk> daftarProduk = new ArrayList<>();
    private final String FILE_NAME = "data_stok.txt";

    public void tambahBarang(Produk p) { daftarProduk.add(p); }

    public Produk cariBarang(String kode) {
        for (Produk p : daftarProduk) {
            if (p.getKode().equalsIgnoreCase(kode)) return p;
        }
        return null;
    }

    public void tampilkanSemua() {
        if (daftarProduk.isEmpty()) System.out.println("Tidak ada stok");
        else daftarProduk.forEach(Produk::cetakInfo);
    }
    
    
    public void cekStokMenipis() {
        System.out.println("--- STATUS STOK ---");
        boolean semuaAman = true;

        for (Produk p : daftarProduk) {
            if (!p.isStokAman()) { // jika stok nya sedikit
                System.out.println("⚠️ WARNING: " + p.getNama() + " kritis! Sisa: " + p.getStok());
                semuaAman = false; 
            }
        }

        // jika stok aman
        if (semuaAman) {
            System.out.println("✅ Semua stok aman");
        }
    }
    
    // File Handling, Method untuk simpan data
    public void simpanData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Produk p : daftarProduk) {
                bw.write(p.getKode() + "," + p.getNama() + "," + p.getStok() + "," + p.getHarga());
                bw.newLine();
            }
        } catch (IOException e) {}
    }
    
    //File Handling, Method untuk Baca Data
    public void muatData() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length >= 4) {
                    Produk p = new ProdukCair(d[0], d[1], Integer.parseInt(d[2]), 
                               Double.parseDouble(d[3]), Produk.Kemasan.BOTOL);
                    daftarProduk.add(p);
                }
            }
        } catch (IOException e) {}
    }
}