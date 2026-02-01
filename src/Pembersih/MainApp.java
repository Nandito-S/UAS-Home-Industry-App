
package Pembersih;

import java.util.Scanner;

public class MainApp {
    static Gudang gudang = new Gudang();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        gudang.muatData();
        int menu = 0;
        while (menu != 6) {
            System.out.println("\n=== CLEANHOME ==="); 
            System.out.println("1. Tambah Produk");
            System.out.println("2. Lihat Gudang");
            System.out.println("3. Cari");
            System.out.println("4. Transaksi");
            System.out.println("5. Cek Warning");
            System.out.println("6. Save & Exit");
            System.out.print(">> ");
            try {
                menu = Integer.parseInt(scanner.nextLine());
                switch (menu) {
                    case 1 -> inputProduk();
                    case 2 -> gudang.tampilkanSemua();
                    case 3 -> cari();
                    case 4 -> transaksi();
                    case 5 -> gudang.cekStokMenipis();
                    case 6 -> { gudang.simpanData(); System.out.println("Saved."); }
                }
            } catch (Exception e) { System.out.println("Input error."); }//error handling supaya program tidak berhenti salah input
        }
    }

    static void inputProduk() {
        System.out.print("Kode: "); String k = scanner.nextLine();
        System.out.print("Nama: "); String n = scanner.nextLine();
        System.out.print("Harga: "); Double h = Double.parseDouble(scanner.nextLine());
        System.out.print("Stok Awal: "); int s = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Tipe (1. Cair, 2. Padat): ");
        if (Integer.parseInt(scanner.nextLine()) == 1) 
            gudang.tambahBarang(new ProdukCair(k, n, s, h, Produk.Kemasan.BOTOL));
        else 
            gudang.tambahBarang(new ProdukPadat(k, n, s, h, 500));
        System.out.println("Masuk!");
    }

    static void cari() {
        System.out.print("Kode: ");
        Produk p = gudang.cariBarang(scanner.nextLine());
        if (p != null) p.cetakInfo(); else System.out.println("Tidak ditemukan");
    }

    static void transaksi() {
        System.out.print("Kode: ");
        Produk p = gudang.cariBarang(scanner.nextLine());
        if (p != null) {
            System.out.print("1. Masuk / 2. Keluar: ");
            int aksi = Integer.parseInt(scanner.nextLine());
            System.out.print("Jumlah: ");
            int j = Integer.parseInt(scanner.nextLine());
            if (aksi == 1) p.tambahStok(j); else p.kurangiStok(j);
            System.out.println("Sisa Stok: " + p.getStok());
        }
    }
}