
package Pembersih;

//sub class dari super class produk
public class ProdukPadat extends Produk {
    private double berat;

    public ProdukPadat(String kode, String nama, Integer stok, Double harga, double berat) {
        super(kode, nama, stok, harga);
        this.berat = berat;
    }

    @Override
    public void cetakInfo() {
        System.out.println("[PADAT] " + getKode() + " | " + getNama() + 
                           " | Rp" + getHarga() +
                           " | Stok: " + getStok() + 
                           " | Berat: " + berat + "g");
    }
}