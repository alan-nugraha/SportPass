package com.example.sportpass;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class SportPassData {
    private static final long MINUTE = 60L * 1000L;

    private static final List<Equipment> EQUIPMENT = new ArrayList<>();
    private static final List<Rental> RENTALS = new ArrayList<>();

    static {
        reset(System.currentTimeMillis());
    }

    private SportPassData() {
    }

    static void reset(long now) {
        EQUIPMENT.clear();
        RENTALS.clear();
        Equipment bike = add("Sepeda Biasa", "Sepeda", R.drawable.ic_directions_bike, 15000, 10);
        add("Sepeda Tandem", "Sepeda", R.drawable.ic_directions_bike, 25000, 4);
        Equipment badminton = add("Raket Badminton + Kok", "Raket", R.drawable.ic_sports_tennis, 10000, 8);
        add("Raket Tenis", "Raket", R.drawable.ic_sports_tennis, 15000, 6);
        add("Bola Sepak", "Bola", R.drawable.ic_sports_soccer, 5000, 6);
        Equipment basket = add("Bola Basket", "Bola", R.drawable.ic_sports_basketball, 5000, 5);
        add("Bola Voli", "Bola", R.drawable.ic_sports_volleyball, 5000, 5);
        Equipment skate = add("Skateboard", "Lainnya", R.drawable.ic_skateboarding, 20000, 2);
        Equipment yoga = add("Matras Yoga", "Lainnya", R.drawable.ic_self_improvement, 5000, 10);

        borrow("budi", bike, now - 75 * MINUTE);
        borrow("budi", skate, now - 40 * MINUTE);
        borrow("sari", badminton, now - 25 * MINUTE);
        borrow("user", basket, now - 50 * MINUTE);
        Rental done = borrow("rina", yoga, now - 150 * MINUTE);
        returnRental(done, now - 30 * MINUTE);
    }

    private static Equipment add(String name, String category, int icon, int price, int total) {
        Equipment e = new Equipment(name, category, icon, price, total);
        EQUIPMENT.add(e);
        return e;
    }

    public static List<Equipment> getEquipment() {
        return EQUIPMENT;
    }

    public static List<Rental> getRentals(String username) {
        List<Rental> result = new ArrayList<>();
        for (Rental r : RENTALS) {
            if (username == null || username.equals(r.getUsername())) result.add(r);
        }
        Collections.sort(result, (a, b) -> {
            if (a.isActive() != b.isActive()) return a.isActive() ? -1 : 1;
            return Long.compare(b.getStartMillis(), a.getStartMillis());
        });
        return result;
    }

    public static Rental borrow(String username, Equipment equipment, long now) {
        if (!equipment.takeOne()) return null;
        Rental rental = new Rental(username, equipment, now);
        RENTALS.add(rental);
        return rental;
    }

    public static void returnRental(Rental rental, long now) {
        if (!rental.isActive()) return;
        rental.finish(now);
        rental.getEquipment().putBack();
    }

    public static int countActive(String username) {
        int n = 0;
        for (Rental r : getRentals(username)) if (r.isActive()) n++;
        return n;
    }

    public static int totalUnits() {
        int n = 0;
        for (Equipment e : EQUIPMENT) n += e.getTotal();
        return n;
    }

    public static int totalAvailable() {
        int n = 0;
        for (Equipment e : EQUIPMENT) n += e.getAvailable();
        return n;
    }

    public static int totalIncome() {
        int n = 0;
        for (Rental r : RENTALS) n += r.getCost();
        return n;
    }

    public static List<Equipment> getLowStock() {
        List<Equipment> result = new ArrayList<>();
        for (Equipment e : EQUIPMENT) if (e.getAvailable() <= 1) result.add(e);
        return result;
    }

    public static Set<String> getVisitors() {
        Set<String> result = new LinkedHashSet<>();
        for (Rental r : RENTALS) result.add(r.getUsername());
        return result;
    }

    public static String formatRupiah(int amount) {
        NumberFormat f = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + f.format(amount);
    }
}
