package com.example.sportpass;

public final class Accounts {
    public static final String ADMIN = "Admin";
    public static final String USER = "User";

    private static final String[][] DATA = {
            {"admin", "admin123", ADMIN, "Alan Nugraha"},
            {"user", "user123", USER, "Dimas Saputra"},
    };

    private Accounts() {
    }

    public static String login(String username, String password, String status) {
        for (String[] a : DATA) {
            if (a[0].equals(username) && a[1].equals(password) && a[2].equals(status)) {
                return a[3];
            }
        }
        return null;
    }

    static String initials(String name) {
        StringBuilder sb = new StringBuilder();
        for (String word : name.trim().split("\\s+")) {
            if (!word.isEmpty() && sb.length() < 2) sb.append(Character.toUpperCase(word.charAt(0)));
        }
        return sb.toString();
    }
}
