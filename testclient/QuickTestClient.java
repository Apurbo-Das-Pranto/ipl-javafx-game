import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class QuickTestClient {
    public static void main(String[] args) throws Exception {
        String host = "127.0.0.1";
        int port = 44444;
        Socket s = new Socket(host, port);
        ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(s.getInputStream());

        String club = "Mumbai Indians";
        String pass = "12351";

        System.out.println("Sending CLUBLOGIN for: " + club);
        oos.writeObject("CLUBLOGIN" + "," + club + "," + pass);
        Object resp = ois.readObject();
        if (resp == null) {
            System.out.println("Server returned null (login failed or already logged in)");
            oos.close();
            ois.close();
            s.close();
            return;
        }

        System.out.println("Login successful; received: " + resp.getClass().getName());

        // Wait a little then send an ADD_Player command
        Thread.sleep(300);
        String addCmd = "ADD_Player,Test Player,Testland,30,Batsman,1.80,Test Club,99,1000";
        System.out.println("Sending: " + addCmd);
        oos.writeObject(addCmd);

        // Read broadcast updates (server will send TransferDatabase objects)
        for (int i = 0; i < 3; i++) {
            Object update = ois.readObject();
            if (update == null) {
                System.out.println("Received null update");
                break;
            }
            System.out.println("Received update: " + update.getClass().getName());
            // if it's TransferDatabase, print collection sizes if accessible
            if (update instanceof com.example.ipl.TransferDatabase) {
                com.example.ipl.TransferDatabase t = (com.example.ipl.TransferDatabase) update;
                System.out.println("Collection size: "
                        + (t.CollectionPlayerList == null ? 0 : t.CollectionPlayerList.size()) +
                        ", Market size: " + (t.PlayerMarketPlayerList == null ? 0 : t.PlayerMarketPlayerList.size()));
            }
            Thread.sleep(200);
        }

        // Logout
        System.out.println("Logging out");
        oos.writeObject("LOGOUT," + club);
        oos.close();
        ois.close();
        s.close();
        System.out.println("Client finished");
    }
}
