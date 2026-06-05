package com.example.ipl;
import java.io.ObjectInputStream;
import java.net.Socket;
import java.io.IOException;
import java.util.ArrayList;
public class ReadThreadClient implements Runnable {
    TransferDatabase TDB;
    private Thread thr;
    private ObjectInputStream ois;
    public ReadThreadClient(Socket socket,ObjectInputStream ois)throws IOException {
        this.ois = ois;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object obj= ois.readObject();
                if(obj==null) System.out.println("null found");
                else if(obj instanceof TransferDatabase)
                {
                    TDB=(TransferDatabase)obj;
                    Collection.players=new ArrayList<>(TDB.CollectionPlayerList);
                    PlayerMarket.players=new ArrayList<>(TDB.PlayerMarketPlayerList);
                    Client.makeClubWisePlayerList(Collection.players);
                }
                //for finding the real clubname
                else if(obj instanceof String)
                {
                    String str = (String) obj;
                    String []tokens=str.split(",");
                    if(tokens[0].equals("LOGIN"))
                    {
                        Client.clubname=str;
                    }
                    else if(tokens[0].equals("LOGOUT"))
                    {
                        Client.oos.close();
                        ois.close();
                        break;
                    }
                    else if(tokens[0].equals("CHANGE_PASSWORD"))
                    {
                       if(tokens[1].equals("VALID")) ChangePasswordController.isValidPass=true;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("inside readThreadClient: "+e);
        }
    }
}
