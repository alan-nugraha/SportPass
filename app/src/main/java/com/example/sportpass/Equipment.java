package com.example.sportpass;

public class Equipment {
    private final String name;
    private final String category;
    private final int iconRes;
    private final int pricePerHour;
    private int total;
    private int available;

    public Equipment(String name, String category, int iconRes, int pricePerHour, int total) {
        this.name = name;
        this.category = category;
        this.iconRes = iconRes;
        this.pricePerHour = pricePerHour;
        this.total = total;
        this.available = total;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getIconRes() { return iconRes; }
    public int getPricePerHour() { return pricePerHour; }
    public int getTotal() { return total; }
    public int getAvailable() { return available; }

    boolean takeOne() {
        if (available == 0) return false;
        available--;
        return true;
    }

    void putBack() {
        if (available < total) available++;
    }

    public void addStock() {
        total++;
        available++;
    }

    public boolean removeStock() {
        if (available == 0) return false;
        total--;
        available--;
        return true;
    }
}
