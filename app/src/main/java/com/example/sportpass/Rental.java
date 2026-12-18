package com.example.sportpass;

public class Rental {
    private static final long HOUR = 60L * 60L * 1000L;

    private final String username;
    private final Equipment equipment;
    private final long startMillis;
    private long endMillis;
    private int cost;

    public Rental(String username, Equipment equipment, long startMillis) {
        this.username = username;
        this.equipment = equipment;
        this.startMillis = startMillis;
    }

    public static int billedHours(long durationMillis) {
        long hours = (durationMillis + HOUR - 1) / HOUR;
        return (int) Math.max(1, hours);
    }

    public int costIfReturnedAt(long now) {
        return billedHours(now - startMillis) * equipment.getPricePerHour();
    }

    void finish(long now) {
        cost = costIfReturnedAt(now);
        endMillis = now;
    }

    public boolean isActive() { return endMillis == 0; }
    public String getUsername() { return username; }
    public Equipment getEquipment() { return equipment; }
    public long getStartMillis() { return startMillis; }
    public long getEndMillis() { return endMillis; }
    public int getCost() { return cost; }
}
