package com.example.stivent;

public class SessionManager {

    private static boolean adminLoggedIn = false;

    private SessionManager() {
    }

    public static boolean isAdminLoggedIn() {
        return adminLoggedIn;
    }

    public static void loginAdmin() {
        adminLoggedIn = true;
    }

    public static void logoutAdmin() {
        adminLoggedIn = false;
    }
}

//tanggalin moto pre, inadd kolang para ma push ule