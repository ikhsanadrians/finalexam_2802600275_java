package Soal3.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Customer extends User {
    private String nik;
    private boolean isVerified;
    private Map<String, String> familyList; // Nama pendamping terverifikasi -> NIK
    private List<Ticket> ticketHistory;     // Menyimpan semua purchased tickets

    public Customer(String username, String password, String fullName) {
        super(username, password, fullName, "CUSTOMER");
        this.isVerified = false;
        this.familyList = new HashMap<>();
        this.ticketHistory = new ArrayList<>();
    }

    // Getters and Setters
    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }
    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }
    public Map<String, String> getFamilyList() { return familyList; }
    public List<Ticket> getTicketHistory() { return ticketHistory; }

    @Override
    public void displayDashboard() {
        System.out.println("\n=================================================");
        System.out.println("   DASHBOARD CUSTOMER  |  Halo, " + getFullName());
        System.out.println("   Status Akun: " + (isVerified ? "✦ TERVERIFIKASI (Dukcapil) ✦" : " BELUM VERIFIKASI NIK"));
        System.out.println("=================================================");
        System.out.println("[1] Verifikasi NIK Diri Sendiri");
        System.out.println("[2] Kelola Daftar Nama (Keluarga / Teman)");
        System.out.println("[3] Katalog Konser & Detail Harga Kursi");
        System.out.println("[4] Pembelian Tiket Konser");
        System.out.println("[5] Lihat Tiket Aktif (Belum Lewat Tanggal)");
        System.out.println("[6] Lihat Semua Histori Transaksi");
        System.out.println("[7] Keluar dari Sistem (Logout)");
        System.out.print("Pilih menu customer: ");
    }

    public void addFamilyMember(String name, String nik) {
        this.familyList.put(name, nik);
    }
}
