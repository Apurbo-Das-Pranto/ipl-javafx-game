package com.example.ipl;//package pkg_1;

import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClubAndPlayerList {
    public static HashMap<String, List<Player>> clubPlayersMap=new HashMap<>();

    public static void addPlayer(String clubName, Player player) {
        clubPlayersMap.putIfAbsent(clubName, new ArrayList<>());
        // Add the player to the club's list
        clubPlayersMap.get(clubName).add(player);
    }

    // Method to get the list of players for a club
    public static List<Player> getPlayers(String clubName) {
        return clubPlayersMap.getOrDefault(clubName, new ArrayList<>());
    }

    public static Boolean isInClub(String clubName, String playerName) {
        Boolean result=false;
        List<Player> players=clubPlayersMap.get(clubName);
        for(Player p:players) {
            if(p.getName().equals(playerName)) {
                result=true;
                break;
            }
        }
        return result;
    }
}