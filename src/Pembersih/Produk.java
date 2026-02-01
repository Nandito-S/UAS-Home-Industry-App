package Pembersih;

public abstract class Produk implements Operasi {
    // Enum type
    public enum Kemasan {
        BOTOL("Botol 1L", 101),
        SACHET("Sachet Hemat", 102),
        JERIGEN("Jerigen 5L", 103),
        KARTON("Box Besar", 104);

        private final String deskripsi;
        private final int kodeUnik;

        Kemasan(String d, int k) { this.deskripsi = d; this.kodeUnik = k; }
        public String getDeskripsi() { return deskripsi; }
    }

    private String kode;
    private String nama;
    private Integer stok; // Wrapper Class
    private Double harga; // Wrapper Class 

    // Constructor
    public Produk(String kode, String nama, Integer stok, Double harga) {
        this.kode = kode;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
    }

    // Contructor 2 (Overloading)
    public Produk(String kode, String nama, Double harga) {
        this.kode = kode;
        this.nama = nama;
        this.stok = 0; // Default set ke 0
        this.harga = harga;
    }

    public abstract void cetakInfo();

    // Getter dan Setter 
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public Integer getStok() { return stok; }
    public Double getHarga() { return harga; }

    @Override
    public void tambahStok(int jumlah) { this.stok += jumlah; }

    @Override
    public void kurangiStok(int jumlah) {
        if (jumlah <= this.stok) this.stok -= jumlah;
        else System.out.println("⚠️ Gagal! Stok tersisa " + this.stok);
    }

    // Implementasi Method pada interface
    @Override
    public boolean isStokAman() {
        return this.stok > 10; // Aman kalo di atas 10
    }
}