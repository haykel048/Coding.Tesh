public class Transaction {

    String idTransaksi;
    Member member;
    Book book;
    String tanggalPinjam;
    String tanggalKembali;
    int durasiHari;
    boolean sudahDikembalikan;
    double denda;

    static final double DENDA_PER_HARI = 2000.0;

    // Constructor untuk transaksi peminjaman
    public Transaction(String idTransaksi, Member member, Book book, String tanggalPinjam, int durasiHari) {
        this.idTransaksi = idTransaksi;
        this.member = member;
        this.book = book;
        this.tanggalPinjam = tanggalPinjam;
        this.durasiHari = durasiHari;
        this.tanggalKembali = null;
        this.sudahDikembalikan = false;
        this.denda = 0.0;

        // Proses peminjaman
        prosesPeminjaman();
    }

    // Constructor dengan auto-generate ID
    public Transaction(Member member, Book book, String tanggalPinjam, int durasiHari) {
        this.idTransaksi = "TRX" + System.currentTimeMillis();
        this.member = member;
        this.book = book;
        this.tanggalPinjam = tanggalPinjam;
        this.durasiHari = durasiHari;
        this.tanggalKembali = null;
        this.sudahDikembalikan = false;
        this.denda = 0.0;

        // Proses peminjaman
        prosesPeminjaman();
    }

    // Method untuk proses peminjaman
    void prosesPeminjaman() {
        if (book.stok > 0 && book.tersedia) {
            if (member.bisaMeminjam()) {
                book.stok--;
                if (book.stok == 0) {
                    book.tersedia = false;
                }
                member.jumlahPinjaman++;
                System.out.println("✓ Peminjaman berhasil!");
                System.out.println("  " + member.nama + " meminjam '" + book.judul + "'");
            } else {
                System.out.println("✗ Member sudah mencapai batas pinjaman maksimal!");
            }
        } else {
            System.out.println("✗ Buku tidak tersedia untuk dipinjam!");
        }
    }

    // Method untuk proses pengembalian
    void prosesPengembalian(String tanggalKembali, int hariTerlambat) {
        if (!sudahDikembalikan) {
            this.tanggalKembali = tanggalKembali;
            this.sudahDikembalikan = true;

            // Kembalikan stok buku
            book.stok++;
            book.tersedia = true;

            // Kurangi jumlah pinjaman member
            member.jumlahPinjaman--;

            // Hitung denda jika terlambat
            if (hariTerlambat > 0) {
                double dendaKotor = hariTerlambat * DENDA_PER_HARI;
                double diskon = member.getDiskonDenda();
                this.denda = dendaKotor * (1 - diskon);

                System.out.println("✓ Buku dikembalikan (Terlambat " + hariTerlambat + " hari)");
                System.out.printf("  Denda: Rp %.0f (setelah diskon %.0f%%)\n",
                        this.denda, diskon * 100);
            } else {
                System.out.println("✓ Buku dikembalikan tepat waktu!");
                this.denda = 0.0;
            }
        } else {
            System.out.println("✗ Buku sudah dikembalikan sebelumnya!");
        }
    }

    // Method untuk menampilkan info transaksi
    void tampilkanInfo() {
        System.out.println("─────────────────────────────────────────");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Member       : " + member.nama + " (" + member.idMember + ")");
        System.out.println("Buku         : '" + book.judul + "' oleh " + book.penulis);
        System.out.println("Tgl Pinjam   : " + tanggalPinjam);
        System.out.println("Durasi       : " + durasiHari + " hari");

        if (sudahDikembalikan) {
            System.out.println("Tgl Kembali  : " + tanggalKembali);
            System.out.println("Status       : SELESAI");
            if (denda > 0) {
                System.out.printf("Denda        : Rp %.0f\n", denda);
            } else {
                System.out.println("Denda        : Rp 0 (Tepat waktu)");
            }
        } else {
            System.out.println("Status       : AKTIF (Belum dikembalikan)");
        }
    }

    // Method untuk cek status transaksi
    String getStatus() {
        return sudahDikembalikan ? "SELESAI" : "AKTIF";
    }
}