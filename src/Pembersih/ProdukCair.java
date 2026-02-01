
package Pembersih;

//sub class dari Super class produk
public class ProdukCair extends Produk {
    private Produk.Kemasan kemasan;

    public ProdukCair(String kode, String nama, Integer stok, Double harga, Produk.Kemasan kemasan) {
        super(kode, nama, stok, harga); // Panggil constructor parent
        this.kemasan = kemasan;
    }

    @Override
    public void cetakInfo() {
        System.out.println("[CAIR] " + getKode() + " | " + getNama() + 
                           " | Rp" + getHarga() +
                           " | Stok: " + getStok() + 
                           " | Pack: " + kemasan.getDeskripsi());
    }
}