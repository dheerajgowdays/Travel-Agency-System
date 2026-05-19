package com.travelagency.desktop.api;

public class Session {
    private static String token;
    private static String userId;
    private static String name;
    private static String role;

    public static String token() { return token; }
    public static String userId() { return userId; }
    public static String name() { return name; }
    public static String role() { return role; }
    public static boolean isAdmin() { return "ADMIN".equalsIgnoreCase(role); }

    public static void set(String token, String userId, String name, String role) {
        Session.token = token;
        Session.userId = userId;
        Session.name = name;
        Session.role = role;
    }

    public static void clear() {
        token = null;
        userId = null;
        name = null;
        role = null;
    }
}
