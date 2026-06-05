package com.example.ipl;//package pkg_1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Collection implements Serializable {
    public static final String INPUT_FILE_NAME = Server.DataFiles.PLAYERS_FILE.getPath();
    public static List<Player> players = new ArrayList<>();

    public static void addPlayer(Player player) {
        players.add(player);
    }

    public static Player searchPlayerByName(String s) {
        String player = s.toLowerCase();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getName().equalsIgnoreCase(player)) {
                return players.get(i);
            }
        }
        return null;
    }

    //
    public static List<Player> searchPlayerByClubAndCountry(String country, String club) {
        club = club.toLowerCase();
        country = country.toLowerCase();
        List<Player> p = new ArrayList<>();
        boolean found = false;
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getCountry().toLowerCase().equals(country)
                    && (club.equals("any") || players.get(i).getClub().toLowerCase().equals(club))) {
                found = true;
                p.add(players.get(i));
            }

        }
        // System.out.println(p.isEmpty());
        if (!found)
            return null;
        else
            return p;
    }

    //
    public static List<Player> searchPlayerByPosition(String position) {
        position = position.toLowerCase();
        boolean found = false;
        List<Player> p = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPosition().toLowerCase().equals(position)) {
                found = true;
                p.add(players.get(i));
            }
        }
        if (!found)
            return null;
        else
            return p;
    }

    //
    public static List<Player> searchPlayerBySalary(BigDecimal from, BigDecimal to) {
        boolean found = false;
        List<Player> p = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getSalary().compareTo(from) >= 0 && players.get(i).getSalary().compareTo(to) <= 0) {
                found = true;
                p.add(players.get(i));
            }
        }
        if (!found)
            return null;
        else
            return p;
    }

    //
    public static List<Country> countryWisePlayerCount() {
        boolean[] array = new boolean[players.size()];
        List<Country> countries = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            int count = 0;
            if (!array[i]) {
                count++;
                for (int j = i + 1; j < players.size(); j++) {
                    if (players.get(j).getCountry().toLowerCase().equals(players.get(i).getCountry().toLowerCase())) {
                        array[j] = true;
                        count++;
                    }
                }
                countries.add(new Country(players.get(i).getCountry(), count));
            }
        }
        if (!countries.isEmpty())
            return countries;
        else
            return null;
    }

    public static List<Player> maxSalaryHolder(String club) {
        BigDecimal mx = BigDecimal.ZERO;
        boolean found = false;
        List<Player> p = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().toLowerCase().equals(club.toLowerCase())
                    && players.get(i).getSalary().compareTo(mx) >= 0) {
                mx = players.get(i).getSalary();
            }
        }
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().toLowerCase().equals(club.toLowerCase())
                    && players.get(i).getSalary().compareTo(mx) == 0) {
                found = true;
                p.add(players.get(i));
            }
        }
        if (!found)
            return null;
        else
            return p;
    }

    public static List<Player> maxAgedPlayer(String age) {
        int mx = 0;
        boolean found = false;
        List<Player> p = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().toLowerCase().equals(age.toLowerCase()) && players.get(i).getAge() >= mx) {
                mx = players.get(i).getAge();
            }
        }
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().toLowerCase().equals(age.toLowerCase()) && players.get(i).getAge() == mx) {
                found = true;
                p.add(players.get(i));
            }
        }
        if (!found)
            return null;
        else
            return p;
    }

    //
    public static List<Player> maxHeightHolder(String height) {
        double mx = 0;
        boolean found = false;
        List<Player> p = new ArrayList<>();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().toLowerCase().equals(height.toLowerCase())
                    && players.get(i).getHeight() >= mx) {
                mx = players.get(i).getHeight();
            }
        }
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().toLowerCase().equals(height.toLowerCase())
                    && players.get(i).getHeight() == mx) {
                found = true;
                p.add(players.get(i));
            }
        }
        if (!found)
            return null;
        else
            return p;
    }

    public static BigDecimal totalSalary(String clubName) {
        BigDecimal total = BigDecimal.ZERO;
        boolean found = false;
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getClub().equalsIgnoreCase(clubName)) {
                found = true;
                total = total.add(players.get(i).getSalary());
            }
        }

        if (!found) {
            return new BigDecimal(-1); // Return -1 if no players found for the given club
        }

        // Multiply total salary by 52.143
        total = total.multiply(new BigDecimal("52.143"));
        return total;
    }

    public static void removePlayerByPlayerObject(Player player) {
        players.remove(player);
    }

    public static void writeFullPlayerList() {
        try {
            BufferedWriter br = new BufferedWriter(new FileWriter(INPUT_FILE_NAME));
            int i = 1;
            for (Player p : players) {
                br.write(p.getName() + "," + p.getCountry() + "," + p.getAge() + "," + p.getHeight() + "," + p.getClub()
                        + "," + p.getPosition() + "," + p.getNumber() + "," + p.getSalary());
                br.newLine();
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
