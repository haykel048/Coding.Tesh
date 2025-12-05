public class Main {
    public static void main(String[] args) {

        System.out.println("═══════════════════════════════════════════════");
        System.out.println("      SISTEM MANAJEMEN PERPUSTAKAAN");
        System.out.println("═══════════════════════════════════════════════\n");

        // ========== 1. MEMBUAT MEMBER ==========
        System.out.println("========== REGISTRASI MEMBER ==========");

        Member member1 = new Member("M001", "Alice Johnson", "alice@email.com", "081234567890", "Platinum");
        member1.tampilkanInfo();

        Member member2 = new Member("M002", "Bob Smith", "bob@email.com", "081298765432", "Gold");
        member2.tampilkanInfo();

        Member member3 = new Member("M003", "Charlie Brown", "charlie@email.com", "081223456789", "Silver");
        member3.tampilkanInfo();

        Member member4 = new Member("Diana Prince", "diana@email.com");
        member4.tampilkanInfo();

        System.out.println();

        // ========== 2. MEMBUAT BUKU ==========
        System.out.println("========== REGISTRASI BUKU ==========");

        Book book1 = new Book("Clean Code", "Robert C. Martin", 2008, 5);
        book1.tampilkanInfo();

        Book book2 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925, 3);
        book2.tampilkanInfo();

        Book book3 = new Book("Sapiens", "Yuval Noah Harari", 2011, 4);
        book3.tampilkanInfo();

        Book book4 = new Book("1984", "George Orwell", 1949, 2);
        book4.tampilkanInfo();

        Book book5 = new Book("Atomic Habits", "James Clear", 2018, 6);
        book5.tampilkanInfo();

        Book book6 = new Book("Python Programming", "John Doe");
        book6.tampilkanInfo();

        System.out.println();

        // ========== 3. TRANSAKSI PEMINJAMAN ==========
        System.out.println("========== TRANSAKSI PEMINJAMAN ==========");

        Transaction trx1 = new Transaction("TRX001", member1, book1, "01-12-2025", 14);
        System.out.println();

        Transaction trx2 = new Transaction("TRX002", member2, book2, "05-12-2025", 14);
        System.out.println();

        Transaction trx3 = new Transaction("TRX003", member3, book3, "10-11-2025", 14);
        System.out.println();

        Transaction trx4 = new Transaction("TRX004", member4, book4, "20-11-2025", 14);
        System.out.println();

        Transaction trx5 = new Transaction("TRX005", member1, book5, "15-11-2025", 14);
        System.out.println();

        // ========== 4. PROSES PENGEMBALIAN ==========
        System.out.println("========== PENGEMBALIAN BUKU ==========");

        // Pengembalian terlambat 10 hari
        trx3.prosesPengembalian("04-12-2025", 10);
        System.out.println();

        // Pengembalian tepat waktu
        trx4.prosesPengembalian("03-12-2025", 0);
        System.out.println();

        // Pengembalian terlambat 6 hari
        trx5.prosesPengembalian("05-12-2025", 6);
        System.out.println();

        // ========== 5. TEST UPGRADE MEMBERSHIP ==========
        System.out.println("========== TEST UPGRADE MEMBERSHIP ==========");
        System.out.println("Member: " + member3.nama + " - " + member3.tipeMembership);
        member3.upgradeMembership("Gold");
        System.out.println("Setelah upgrade: " + member3.tipeMembership);
        System.out.println("Batas pinjam baru: " + member3.getBatasPinjaman() + " buku");
        System.out.println();

        // ========== 6. INFO MEMBER SETELAH TRANSAKSI ==========
        System.out.println("========== INFO MEMBER SETELAH TRANSAKSI ==========");
        member1.tampilkanInfo();
        member2.tampilkanInfo();
        member3.tampilkanInfo();
        member4.tampilkanInfo();
        System.out.println();

        // ========== 7. INFO BUKU SETELAH TRANSAKSI ==========
        System.out.println("========== STOK BUKU SETELAH TRANSAKSI ==========");
        book1.tampilkanInfo();
        book2.tampilkanInfo();
        book3.tampilkanInfo();
        book4.tampilkanInfo();
        book5.tampilkanInfo();
        System.out.println();

        // ========== 8. DETAIL TRANSAKSI ==========
        System.out.println("========== DETAIL SEMUA TRANSAKSI ==========");
        trx1.tampilkanInfo();
        trx2.tampilkanInfo();
        trx3.tampilkanInfo();
        trx4.tampilkanInfo();
        trx5.tampilkanInfo();
        System.out.println("─────────────────────────────────────────");
        System.out.println();

        // ========== 9. STATISTIK SISTEM ==========
        System.out.println("========== STATISTIK SISTEM ==========");

        int transaksiAktif = 0;
        int transaksiSelesai = 0;
        double totalDenda = 0.0;

        Transaction[] semuaTransaksi = {trx1, trx2, trx3, trx4, trx5};

        for (Transaction t : semuaTransaksi) {
            if (t.getStatus().equals("AKTIF")) {
                transaksiAktif++;
            } else {
                transaksiSelesai++;
            }
            totalDenda += t.denda;
        }

        System.out.println("Total Transaksi Aktif   : " + transaksiAktif);
        System.out.println("Total Transaksi Selesai : " + transaksiSelesai);
        System.out.printf("Total Denda Terkumpul   : Rp %.0f\n", totalDenda);
        System.out.println();

        // ========== 10. TEST VALIDASI ==========
        System.out.println("========== TEST VALIDASI ==========");

        // Test batas pinjaman
        System.out.println("\n• Test batas pinjaman:");
        System.out.println("Member Silver batas: " + member3.getBatasPinjaman() + " buku");
        System.out.println("Member Gold batas: " + member2.getBatasPinjaman() + " buku");
        System.out.println("Member Platinum batas: " + member1.getBatasPinjaman() + " buku");

        // Test diskon denda
        System.out.println("\n• Test diskon denda:");
        System.out.println("Member Silver diskon: " + (member3.getDiskonDenda() * 100) + "%");
        System.out.println("Member Gold diskon: " + (member2.getDiskonDenda() * 100) + "%");
        System.out.println("Member Platinum diskon: " + (member1.getDiskonDenda() * 100) + "%");

        // Test peminjaman buku yang stoknya habis
        System.out.println("\n• Test peminjaman buku dengan stok 0:");
        book6.stok = 0;
        book6.tersedia = false;
        Transaction trxGagal = new Transaction("TRX006", member1, book6, "06-12-2025", 14);

        System.out.println();
        System.out.println("═══════════════════════════════════════════════");
        System.out.println("         PROGRAM SELESAI");
        System.out.println("═══════════════════════════════════════════════");
    }
}