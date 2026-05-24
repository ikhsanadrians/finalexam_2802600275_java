package Soal3.main;

import Soal3.interfaces.Payable;
import Soal3.interfaces.Verifiable;
import Soal3.models.*;

import java.time.LocalDate;
import java.util.*;

public class GetConcertTicketApp implements Verifiable, Payable {
    private static final List<User> users = new ArrayList<>();
    private static final List<Concert> concerts = new ArrayList<>();
    private static User loggedInUser = null;
    private static final Scanner scanner = new Scanner(System.in);

    // ==========================================
    // INTERFACE IMPLEMENTATION (Polymorphism)
    // ==========================================
    @Override
    public boolean verifyIdentity(String nik, String name) {
        // Simulasi Dukcapil: valid NIK harus berisi tepat 16 digit
        return nik != null && nik.matches("\\d{16}");
    }

    @Override
    public boolean processPayment(double amount, String method) {
        // Simulasi payment gateway: transaksi dianggap selalu sukses
        System.out.println("\n[GATEWAY] Menghubungkan ke server sistem pembayaran...");
        System.out.println("[GATEWAY] Memproses transaksi Rp " + amount + " via " + method);
        System.out.println("[GATEWAY] Otorisasi Berhasil! Dana berhasil dipindahkan.");
        return true;
    }

    // ==========================================
    // MAIN RUNNER
    // ==========================================
    public static void main(String[] args) {
        GetConcertTicketApp app = new GetConcertTicketApp();
        app.seedInitialData();

        System.out.println("=================================================");
        System.out.println("    SISTEM GETCONCERTTICKET (GTC) v2.0 READY     ");
        System.out.println("=================================================");

        while (true) {
            if (loggedInUser == null) {
                app.showAuthMenu();
            } else {
                if (loggedInUser instanceof Admin) {
                    app.handleAdminMenu();
                } else if (loggedInUser instanceof Customer) {
                    app.handleCustomerMenu();
                }
            }
        }
    }

    private void seedInitialData() {
        // Seed akun default untuk testing
        users.add(new Admin("admin", "admin123", "Budi Head Operations"));
        users.add(new Customer("user", "user123", "Andi Pratama"));

        // Seed data konser awal
        Concert c1 = new Concert("C01", "Java Jazz Festival 2026", LocalDate.of(2026, 8, 15));
        c1.setTicketDetail("TRIBUN", 500000, 50);
        c1.setTicketDetail("FESTIVAL", 850000, 100);
        c1.setTicketDetail("VIP", 2000000, 15);
        concerts.add(c1);
    }

    private void showAuthMenu() {
        System.out.println("\n[1] Masuk ke Akun (Login)");
        System.out.println("[2] Tutup Aplikasi");
        System.out.print("Masukkan pilihan: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Masukkan Username: ");
            String username = scanner.nextLine();
            System.out.print("Masukkan Password: ");
            String password = scanner.nextLine();

            for (User u : users) {
                if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                    loggedInUser = u;
                    System.out.println("✓ Login Berhasil! Selamat datang, " + u.getFullName());
                    return;
                }
            }
            System.out.println("Login Gagal: Kombinasi username/password salah.");
        } else if (choice.equals("2")) {
            System.out.println("Sistem dinonaktifkan. Sampai jumpa!");
            System.exit(0);
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    // ==========================================
    // CUSTOMER FLOW (Pembeli)
    // ==========================================
    private void handleCustomerMenu() {
        Customer cust = (Customer) loggedInUser;
        cust.displayDashboard();
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> {
                System.out.print("Masukkan NIK Anda (16 digit): ");
                String nik = scanner.nextLine();
                if (verifyIdentity(nik, cust.getFullName())) {
                    cust.setNik(nik);
                    cust.setVerified(true);
                    System.out.println("Verifikasi Sukses! NIK terikat dengan data kependudukan.");
                } else {
                    System.out.println("Verifikasi Gagal! Format NIK wajib berisi 16 digit.");
                }
            }
            case "2" -> {
                System.out.println("\n--- MANAJEMEN DAFTAR NAMA KERABAT ---");
                System.out.println("Daftar terdaftar saat ini: " + cust.getFamilyList().keySet());
                System.out.print("Nama Lengkap Sesuai KTP: ");
                String name = scanner.nextLine();
                System.out.print("NIK KTP (16 digit): ");
                String fNik = scanner.nextLine();
                if (verifyIdentity(fNik, name)) {
                    cust.addFamilyMember(name, fNik);
                    System.out.println("✓ Nama berhasil diverifikasi dan disimpan ke daftar pendamping.");
                } else {
                    System.out.println("Gagal: NIK keluarga/teman tidak valid saat divalidasi.");
                }
            }
            case "3" -> displayConcertCatalog();
            case "4" -> {
                if (!cust.isVerified()) {
                    System.out.println("Akses Ditolak: Anda wajib melakukan verifikasi NIK akun Anda pada opsi [1] terlebih dahulu untuk mencegah aktivitas calo otomatis!");
                    return;
                }
                displayConcertCatalog();
                System.out.print("Ketik ID Konser yang ingin dibeli: ");
                String id = scanner.nextLine();
                Concert selectedConcert = null;
                for (Concert c : concerts) {
                    if (c.getId().equalsIgnoreCase(id)) { selectedConcert = c; break; }
                }
                if (selectedConcert == null) { System.out.println("ID Konser tidak ditemukan."); return; }

                System.out.print("Ketik Kategori Kursi (TRIBUN/FESTIVAL/VIP): ");
                String cat = scanner.nextLine().toUpperCase();
                double currentPrice = selectedConcert.getPrice(cat);
                int currentStock = selectedConcert.getStock(cat);

                if (currentPrice == 0.0 || currentStock <= 0) {
                    System.out.println("Kategori tidak valid atau tiket sisa sektor ini telah habis.");
                    return;
                }

                System.out.println("\nTarget Kepemilikan Tiket:");
                System.out.println("[1] Untuk Diri Sendiri (" + cust.getFullName() + ")");
                System.out.println("[2] Untuk Orang Lain (Dari Daftar Nama)");
                System.out.print("Pilih opsi: ");
                String targetChoice = scanner.nextLine();

                String finalHolderName;
                String finalHolderNik;

                if (targetChoice.equals("1")) {
                    finalHolderName = cust.getFullName();
                    finalHolderNik = cust.getNik();
                } else if (targetChoice.equals("2")) {
                    if (cust.getFamilyList().isEmpty()) {
                        System.out.println("Daftar nama pendamping kosong. Daftarkan dulu di menu [2].");
                        return;
                    }
                    System.out.println("Pilih Nama: " + cust.getFamilyList().keySet());
                    System.out.print("Ketik Nama Persis: ");
                    finalHolderName = scanner.nextLine();
                    if (!cust.getFamilyList().containsKey(finalHolderName)) {
                        System.out.println("Nama tidak sesuai dengan daftar terverifikasi Anda.");
                        return;
                    }
                    finalHolderNik = cust.getFamilyList().get(finalHolderName);
                } else {
                    System.out.println("Pilihan dibatalkan.");
                    return;
                }

                System.out.println("\n--- RINGKASAN PEMBAYARAN ---");
                System.out.println("Total Tagihan: Rp " + currentPrice);
                System.out.print("Pilih Kanal (Virtual Account/E-Wallet/Credit Card): ");
                String payMethod = scanner.nextLine();

                if (processPayment(currentPrice, payMethod)) {
                    Ticket ticket = new Ticket(selectedConcert, cat, finalHolderName, finalHolderNik);
                    cust.getTicketHistory().add(ticket);
                    selectedConcert.reduceStock(cat);
                    System.out.println("Sukses! Tiket resmi diterbitkan atas nama pemilik KTP terpilih.");
                }
            }
            case "5" -> {
                System.out.println("\n--- DAFTAR TIKET AKTIF ANDA ---");
                long activeCount = cust.getTicketHistory().stream()
                        .filter(Ticket::isActive)
                        .peek(System.out::println)
                        .count();
                if (activeCount == 0) System.out.println("Tidak ada tiket aktif.");
            }
            case "6" -> {
                System.out.println("\n--- SEMUA HISTORI PEMBELIAN TIKET ---");
                if (cust.getTicketHistory().isEmpty()) {
                    System.out.println("Belum ada riwayat transaksi.");
                } else {
                    cust.getTicketHistory().forEach(System.out::println);
                }
            }
            case "7" -> { loggedInUser = null; System.out.println("Berhasil keluar dari akun."); }
            default -> System.out.println("Menu tidak tersedia.");
        }
    }

    // ==========================================
    // ADMIN FLOW (Manajemen operasional)
    // ==========================================
    private void handleAdminMenu() {
        Admin admin = (Admin) loggedInUser;
        admin.displayDashboard();
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            try {
                System.out.print("Input ID Konser Baru (Contoh: C02): ");
                String id = scanner.nextLine();
                System.out.print("Input Nama Event/Konser: ");
                String name = scanner.nextLine();
                System.out.print("Input Tanggal Pelaksanaan (Format: YYYY-MM-DD): ");
                LocalDate date = LocalDate.parse(scanner.nextLine());

                Concert newConcert = new Concert(id, name, date);

                System.out.print("Harga Tiket TRIBUN: ");
                double pTrib = Double.parseDouble(scanner.nextLine());
                System.out.print("Kuota Kursi TRIBUN: ");
                int sTrib = Integer.parseInt(scanner.nextLine());

                System.out.print("Harga Tiket FESTIVAL: ");
                double pFest = Double.parseDouble(scanner.nextLine());
                System.out.print("Kuota Kursi FESTIVAL: ");
                int sFest = Integer.parseInt(scanner.nextLine());

                System.out.print("Harga Tiket VIP: ");
                double pVip = Double.parseDouble(scanner.nextLine());
                System.out.print("Kuota Kursi VIP: ");
                int sVip = Integer.parseInt(scanner.nextLine());

                newConcert.setTicketDetail("TRIBUN", pTrib, sTrib);
                newConcert.setTicketDetail("FESTIVAL", pFest, sFest);
                newConcert.setTicketDetail("VIP", pVip, sVip);

                concerts.add(newConcert);
                System.out.println("Sukses: Data konser baru berhasil disimpan ke sistem!");
            } catch (Exception e) {
                System.out.println("Gagal menyimpan data: Format input salah!");
            }
        } else if (choice.equals("2")) {
            displayConcertCatalog();
        } else if (choice.equals("3")) {
            loggedInUser = null;
            System.out.println("Berhasil keluar dari akun admin.");
        } else {
            System.out.println("Pilihan salah.");
        }
    }

    private static void displayConcertCatalog() {
        System.out.println("\n============= KATALOG JADWAL KONSER GTC =============");
        if (concerts.isEmpty()) {
            System.out.println("Katalog kosong.");
        } else {
            for (Concert c : concerts) {
                System.out.printf("ID: %s | %s [%s]\n", c.getId(), c.getName(), c.getDate());
                System.out.printf("   • TRIBUN   -> Rp %,10.2f (Sisa Sektor: %d)\n", c.getPrice("TRIBUN"), c.getStock("TRIBUN"));
                System.out.printf("   • FESTIVAL -> Rp %,10.2f (Sisa Sektor: %d)\n", c.getPrice("FESTIVAL"), c.getStock("FESTIVAL"));
                System.out.printf("   • VIP      -> Rp %,10.2f (Sisa Sektor: %d)\n", c.getPrice("VIP"), c.getStock("VIP"));
                System.out.println("-----------------------------------------------------");
            }
        }
    }
}
