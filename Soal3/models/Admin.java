package Soal3.models;

public class Admin extends User {
    
    public Admin(String username, String password, String fullName) {
        super(username, password, fullName, "ADMIN");
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n=================================================");
        System.out.println("   DASHBOARD ADMIN  |  Pengelola: " + getFullName());
        System.out.println("=================================================");
        System.out.println("[1] Tambah Jadwal & Kuota Kursi Konser Baru");
        System.out.println("[2] Lihat Seluruh Inventori Konser");
        System.out.println("[3] Keluar dari Sistem (Logout)");
        System.out.print("Pilih menu admin: ");
    }
}
