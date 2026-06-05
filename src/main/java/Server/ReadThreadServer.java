package Server;

import com.example.ipl.*;
import com.example.ipl.Collection;
import util.SocketWrapper;

import java.io.*;
import java.math.BigDecimal;
import java.net.Socket;
import java.util.*;

import static com.example.ipl.ClubAndPassword.clubAndPassword;

public class ReadThreadServer implements Runnable {

    PlayerMarket playerMarket = new PlayerMarket();
    TransferDatabase TDB;
    List<Player> CollectionPlayerList;
    List<Player> PlayerMarketPlayerList;
    private Thread thr;
    private SocketWrapper socketWrapper;
    String name;
    public HashMap<String, ObjectOutputStream> clientMap;
    public Socket clientSocket;
    ObjectOutputStream oos;
    ObjectInputStream ois;
    Collection obj;
    // Use centralized data file locations
    private static final File PASSWORD_FILE = DataFiles.PASSWORD_FILE;

    public ReadThreadServer(HashMap<String, ObjectOutputStream> clientMap, Collection obj, ObjectInputStream ois,
            ObjectOutputStream oos) {
        this.obj = obj;
        this.clientMap = clientMap;
        this.oos = oos;
        this.ois = ois;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                String s = (String) ois.readObject();
                String[] tokens = s.split(",");
                if (tokens[0].equals("BUY")) {
                    // expect: BUY,playerName,newClub
                    if (tokens.length < 3)
                        continue;
                    Player p = Collection.searchPlayerByName(tokens[1]);
                    if (p == null)
                        continue; // nothing to buy
                    Collection.removePlayerByPlayerObject(p);
                    PlayerMarket.removePlayer(p);
                    PlayerMarket.writeFullPlayerMarket();
                    Player player = new Player(p.getName(), p.getCountry(), p.getAge(), p.getPosition(), p.getHeight(),
                            tokens[2], p.getNumber(), p.getSalary());
                    Collection.addPlayer(player);
                    Collection.writeFullPlayerList();
                    Client.makeClubWisePlayerList(Collection.players);
                    CollectionPlayerList = new ArrayList<>(Collection.players);
                    PlayerMarketPlayerList = new ArrayList<>(PlayerMarket.players);
                    TDB = new TransferDatabase();
                    TDB.CollectionPlayerList = CollectionPlayerList;
                    TDB.PlayerMarketPlayerList = PlayerMarketPlayerList;
                    for (Map.Entry<String, ObjectOutputStream> ob : clientMap.entrySet()) {
                        ob.getValue().writeObject(TDB);
                    }
                } else if (tokens[0].equals("SELL")) {
                    // expect: SELL,playerName
                    if (tokens.length < 2)
                        continue;
                    Player p = Collection.searchPlayerByName(tokens[1]);
                    if (p == null)
                        continue;
                    PlayerMarket.addPlayer(p);
                    PlayerMarket.writeFullPlayerMarket();
                    CollectionPlayerList = new ArrayList<>(Collection.players);
                    PlayerMarketPlayerList = new ArrayList<>(PlayerMarket.players);
                    TDB = new TransferDatabase();
                    TDB.CollectionPlayerList = CollectionPlayerList;
                    TDB.PlayerMarketPlayerList = PlayerMarketPlayerList;
                    for (Map.Entry<String, ObjectOutputStream> ob : clientMap.entrySet()) {
                        ob.getValue().writeObject(TDB);
                    }
                } else if (tokens[0].equals("ADD_Player")) {
                    // expect: ADD_Player,name,country,age,position,height,club,number,salary
                    if (tokens.length < 9)
                        continue;
                    Player p = new Player(tokens[1], tokens[2], Integer.parseInt(tokens[3]), tokens[4],
                            Double.parseDouble(tokens[5]), tokens[6], Integer.parseInt(tokens[7]),
                            new BigDecimal(tokens[8]));
                    Collection.addPlayer(p);
                    System.out.println("collection size; " + Collection.players.size());
                    Collection.writeFullPlayerList();
                    Client.makeClubWisePlayerList(Collection.players);
                    CollectionPlayerList = new ArrayList<>(Collection.players);
                    PlayerMarketPlayerList = new ArrayList<>(PlayerMarket.players);
                    TDB = new TransferDatabase();
                    TDB.CollectionPlayerList = CollectionPlayerList;
                    TDB.PlayerMarketPlayerList = PlayerMarketPlayerList;
                    for (Map.Entry<String, ObjectOutputStream> ob : clientMap.entrySet()) {
                        ob.getValue().writeObject(TDB);
                    }
                } else if (tokens[0].equals("CHANGE_PASSWORD")) {
                    // expect: CHANGE_PASSWORD,clubName,oldPass,newPass
                    if (tokens.length < 4)
                        continue;
                    String clubKey = tokens[1].trim().toLowerCase();
                    boolean isValid = ClubAndPassword.checkPassword(clubKey, tokens[2]);
                    String ans = "INVALID";
                    if (isValid) {
                        ans = "VALID";
                        try (BufferedWriter br = new BufferedWriter(new FileWriter(PASSWORD_FILE))) {
                            for (Map.Entry<String, String> ob : ClubAndPassword.clubAndPassword.entrySet()) {
                                if (!ob.getKey().equals(clubKey)) {
                                    br.write(ob.getKey() + "," + ob.getValue());
                                    br.newLine();
                                }
                            }
                            br.write(clubKey + ',' + tokens[3]);
                            br.newLine();
                        } catch (Exception e) {
                            e.printStackTrace();
                            ans = "INVALID";
                        }
                        Server.loadPasswordData();
                    }
                    for (Map.Entry<String, ObjectOutputStream> ob : clientMap.entrySet()) {
                        if (ob.getKey().equals(clubKey)) {
                            try {
                                if (ob.getValue() != null)
                                    ob.getValue().writeObject("CHANGE_PASSWORD" + "," + ans);
                            } catch (Exception ignored) {
                            }
                            break;
                        }
                    }
                } else if (tokens[0].equals("LOGOUT")) {
                    // expect: LOGOUT,clubName
                    if (tokens.length >= 1) {
                        oos.writeObject("LOGOUT");
                    }
                    if (tokens.length >= 2) {
                        clientMap.remove(tokens[1].trim().toLowerCase());
                    }
                    try {
                        if (oos != null)
                            oos.close();
                    } catch (Exception ignored) {
                    }
                    try {
                        if (ois != null)
                            ois.close();
                    } catch (Exception ignored) {
                    }
                    break;
                } else if (tokens[0].equals("CLUBNAME")) {
                    // expect: CLUBNAME,clubName
                    if (tokens.length < 2)
                        continue;
                    try {
                        String ans = null;
                        try (BufferedReader br = new BufferedReader(new FileReader(PASSWORD_FILE))) {
                            String line;
                            while ((line = br.readLine()) != null) {
                                String[] token = line.split(",");
                                if (token.length > 0 && token[0].equalsIgnoreCase(tokens[1])) {
                                    ans = token[0];
                                    break;
                                }
                            }
                        }
                        try {
                            if (oos != null)
                                oos.writeObject("LOGIN" + ',' + ans);
                        } catch (Exception ignored) {
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        // finally {
        // try {
        // //socketWrapper.closeConnection();
        // //oos.close();
        // //ois.close();
        // } catch (IOException e) {
        // e.printStackTrace();
        // }
        // }
    }
}
