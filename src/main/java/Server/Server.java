package Server;

import com.example.ipl.*;
import util.SocketWrapper;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Server {
    TransferDatabase TDB;
    List<Player> CollectionPlayerList;
    List<Player> PlayerMarketPlayerList;
    Collection obj = new Collection();
    private ServerSocket serverSocket;
    public HashMap<String, ObjectOutputStream> clientMap; // HashMap of client's name and socket information
    private static final String INPUT_FILE_NAME = DataFiles.PLAYERS_FILE.getPath();

    Server() {
        clientMap = new HashMap();
        try {
            serverSocket = new ServerSocket(44444);
            loadPlayerData();
            loadPasswordData();
            loadPlayerMarketData();
            while (true) {
                Socket clientSocket = serverSocket.accept();
                ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream());
                ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream());
                String s = (String) ois.readObject();
                String[] tokens = s.split(",");
                if (tokens.length >= 1 && "CLUBLOGIN".equals(tokens[0])) {
                    // Expect CLUBLOGIN,clubName,password
                    if (tokens.length < 3) {
                        // malformed login
                        oos.writeObject(null);
                        continue;
                    }
                    boolean isValid = true;
                    String clubKey = tokens[1].trim().toLowerCase();
                    System.out.println("Login attempt: clubKey='" + clubKey + "', password='" + tokens[2] + "'");
                    for (Map.Entry<String, ObjectOutputStream> ob : clientMap.entrySet()) {
                        if (ob.getKey().equals(clubKey)) {
                            isValid = false;
                            break;
                        }
                    }
                    System.out.println("Already logged in? " + !isValid);
                    if (!isValid) {
                        oos.writeObject(null);
                        continue;
                    }
                    isValid = ClubAndPassword.checkPassword(clubKey, tokens[2]);
                    System.out.println("Password check result for '" + clubKey + "' = " + isValid);
                    if (isValid) {
                        CollectionPlayerList = new ArrayList<>(Collection.players);
                        PlayerMarketPlayerList = new ArrayList<>(PlayerMarket.players);
                        TDB = new TransferDatabase();
                        TDB.CollectionPlayerList = CollectionPlayerList;
                        TDB.PlayerMarketPlayerList = PlayerMarketPlayerList;
                        oos.writeObject(TDB);
                        clientMap.put(clubKey, oos);
                        serve(ois, oos);
                    } else
                        oos.writeObject(null);
                }
            }

        } catch (Exception e) {
            System.out.println("Server starts:");
            e.printStackTrace();
        }
    }

    public void serve(ObjectInputStream ois, ObjectOutputStream oos) throws Exception {
        new ReadThreadServer(clientMap, obj, ois, oos);
    }

    void loadPlayerData() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(INPUT_FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                Player player = new Player(line);
                Collection.addPlayer(player);
            }
        }
    }

    void loadPlayerMarketData() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(DataFiles.PLAYER_MARKET_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                Player player = new Player(line);
                PlayerMarket.addPlayer(player);
            }
        }
    }

    public static void loadPasswordData() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(DataFiles.PASSWORD_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split(",");
                if (tokens.length >= 2)
                    ClubAndPassword.store(tokens[0], tokens[1]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Password file not found");
        }
    }

    public static void main(String args[]) {
        new Server();
    }
}
