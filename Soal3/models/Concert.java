package Soal3.models;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Concert {
    private String id;
    private String name;
    private LocalDate date;
    private Map<String, Double> prices; // Ticket category -> harga
    private Map<String, Integer> stocks; // Ticket category -> sisa kuota

    public Concert(String id, String name, LocalDate date) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.prices = new HashMap<>();
        this.stocks = new HashMap<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDate getDate() { return date; }

    public void setTicketDetail(String category, double price, int stock) {
        prices.put(category.toUpperCase(), price);
        stocks.put(category.toUpperCase(), stock);
    }

    public double getPrice(String category) {
        return prices.getOrDefault(category.toUpperCase(), 0.0);
    }

    public int getStock(String category) {
        return stocks.getOrDefault(category.toUpperCase(), 0);
    }

    public void reduceStock(String category) {
        String cat = category.toUpperCase();
        if (stocks.containsKey(cat)) {
            stocks.put(cat, stocks.get(cat) - 1);
        }
    }
}
