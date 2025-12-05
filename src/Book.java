public class Book {

    String judul;
    String penulis;
    int tahunTerbit;
    int stok;
    boolean tersedia;

    public Book(String judul, String penulis, int tahunTerbit, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.stok = stok;
        this.tersedia = true;
    }

    public Book(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.stok = 1;
        this.tersedia = true;
    }

    public Book(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = 2025;
        this.stok = 1;
        this.tersedia = true;
    }

    public Book() {
        this.judul = "unknown";
        this.penulis = "unknown";
        this.tahunTerbit = 2025;
        this.stok = 0;
        this.tersedia = false;
    }

    void tampilkanInfo() {
        System.out.println("'" + judul + "' oleh " + penulis +
                " (" + tahunTerbit + ") - Stok: " + stok);
    }

}