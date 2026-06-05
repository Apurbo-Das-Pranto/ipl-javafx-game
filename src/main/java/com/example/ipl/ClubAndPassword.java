package com.example.ipl;//package pkg_1;

import java.util.HashMap;

public class ClubAndPassword {
    public static HashMap<String, String> clubAndPassword = new HashMap<>();

    public static void store(String club, String pass) {
        if (club == null)
            return;
        clubAndPassword.put(club.trim().toLowerCase(), pass);
    }

    public static boolean checkPassword(String club, String pass) {
        Boolean b = false;
        System.out.println("before");
        if (club == null)
            return false;
        Object obj = clubAndPassword.get(club.trim().toLowerCase());
        if (obj != null && obj.equals(pass))
            b = true;
        return b;
    }
}
