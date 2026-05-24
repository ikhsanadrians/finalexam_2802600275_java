package Soal3.models;

import java.time.LocalDate;

public class Ticket {
    private static int ticketCounter = 1;

    private final String ticketCode;
    private final Concert concert;
    private final String category;
    private final String holderName;
    private final String holderNik;
    private final LocalDate purchaseDate;

    public Ticket(Concert concert, String category, String holderName, String holderNik) {
        this.ticketCode = String.format("TKT-%04d", ticketCounter++);
        this.concert = concert;
        this.category = category.toUpperCase();
        this.holderName = holderName;
        this.holderNik = holderNik;
        this.purchaseDate = LocalDate.now();
    }

    public boolean isActive() {
        return !concert.getDate().isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return String.format(
                "%s | %s | %s | Pemilik: %s (%s) | Beli: %s | Status: %s",
                ticketCode,
                concert.getName(),
                category,
                holderName,
                holderNik,
                purchaseDate,
                isActive() ? "AKTIF" : "KEDALUWARSA"
        );
    }
}
