public class Soal2 {

    // Attribute dibuat private agar tidak bisa diakses langsung
    private String productName;
    private int stock;

    // Constructor
    public Soal2(String productName, int stock) {
        this.productName = productName;
        this.stock = stock;
    }

    // Getter
    public String getProductName() {
        return productName;
    }

    public int getStock() {
        return stock;
    }

    // Setter
    public void setStock(int stock) {
        this.stock = stock;
    }

    // Method pembelian barang
    public void buyProduct(int qty) {

        // Selection menggunakan if-else
        if (qty <= stock) {

            stock -= qty;

            System.out.println("Pembelian berhasil");
            System.out.println("Barang: " + productName);
            System.out.println("Jumlah beli: " + qty);
            System.out.println("Sisa stok: " + stock);

        } else {

            System.out.println("Pembelian gagal");
            System.out.println("Stok tidak mencukupi");
        }
    }

    public static void main(String[] args) {

        Soal2 product = new Soal2("Keyboard Gaming", 10);

        // Repetition menggunakan perulangan for
        for (int i = 1; i <= 3; i++) {

            System.out.println("=== Transaksi ke-" + i + " ===");

            product.buyProduct(3);

            System.out.println("------------------------");
        }
    }
}