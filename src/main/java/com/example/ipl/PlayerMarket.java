package com.example.ipl;//package pkg_1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerMarket implements Serializable {
    public static final String INPUT_FILE_NAME = Server.DataFiles.PLAYER_MARKET_FILE.getPath();
    public static List<Player> players = new ArrayList<>();
    public List<Player> tempList = new ArrayList<>();

    public static void addPlayer(Player player) {
        players.add(player);
    }

    public static void removePlayer(Player player) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(player.getName().toLowerCase())) {
                players.remove(p);
                break;
            }
        }
    }

    public static Boolean isInMarket(String name) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public static void writeFullPlayerMarket() {
        try {
            BufferedWriter br = new BufferedWriter(new FileWriter(INPUT_FILE_NAME));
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
