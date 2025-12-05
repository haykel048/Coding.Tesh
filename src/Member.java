public class Member {

    String idMember;
    String nama;
    String email;
    String noTelepon;
    String tipeMembership; // Silver, Gold, Platinum
    int jumlahPinjaman;

    // Constructor dengan semua parameter
    public Member(String idMember, String nama, String email, String noTelepon, String tipeMembership) {
        this.idMember = idMember;
        this.nama = nama;
        this.email = email;
        this.noTelepon = noTelepon;
        this.tipeMembership = tipeMembership;
        this.jumlahPinjaman = 0;
    }

    // Constructor tanpa id (auto-generate)
    public Member(String nama, String email, String noTelepon, String tipeMembership) {
        this.idMember = "M" + System.currentTimeMillis(); // Generate ID sederhana
        this.nama = nama;
        this.email = email;
        this.noTelepon = noTelepon;
        this.tipeMembership = tipeMembership;
        this.jumlahPinjaman = 0;
    }

    // Constructor minimal
    public Member(String nama, String email) {
        this.idMember = "M" + System.currentTimeMillis();
        this.nama = nama;
        this.email = email;
        this.noTelepon = "000-0000-0000";
        this.tipeMembership = "Silver";
        this.jumlahPinjaman = 0;
    }

    // Default constructor
    public Member() {
        this.idMember = "M000";
        this.nama = "Guest";
        this.email = "guest@library.com";
        this.noTelepon = "000-0000-0000";
        this.tipeMembership = "Silver";
        this.jumlahPinjaman = 0;
    }

    // Method untuk menampilkan info member
    void tampilkanInfo() {
        System.out.println("ID: " + idMember + " | Nama: " + nama +
                " | Email: " + email + " | Tipe: " + tipeMembership +
                " | Pinjaman Aktif: " + jumlahPinjaman);
    }

    // Method untuk mendapatkan batas pinjaman berdasarkan membership
    int getBatasPinjaman() {
        if (tipeMembership.equals("Platinum")) {
            return 10;
        } else if (tipeMembership.equals("Gold")) {
            return 7;
        } else {
            return 5; // Silver
        }
    }

    // Method untuk cek apakah bisa meminjam
    boolean bisaMeminjam() {
        return jumlahPinjaman < getBatasPinjaman();
    }

    // Method untuk upgrade membership
    void upgradeMembership(String tipeBaru) {
        if ((tipeMembership.equals("Silver") && tipeBaru.equals("Gold")) ||
                (tipeMembership.equals("Silver") && tipeBaru.equals("Platinum")) ||
                (tipeMembership.equals("Gold") && tipeBaru.equals("Platinum"))) {
            this.tipeMembership = tipeBaru;
            System.out.println("✓ Membership " + nama + " berhasil diupgrade ke " + tipeBaru);
        } else {
            System.out.println("✗ Upgrade membership tidak valid!");
        }
    }

    // Method untuk mendapatkan diskon denda
    double getDiskonDenda() {
        if (tipeMembership.equals("Platinum")) {
            return 0.50; // 50%
        } else if (tipeMembership.equals("Gold")) {
            return 0.30; // 30%
        } else {
            return 0.10; // 10% untuk Silver
        }
    }
}