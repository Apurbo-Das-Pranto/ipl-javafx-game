package com.example.ipl;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import util.SocketWrapper;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;


public class Client extends Application {

    @FXML
    public TextField CLUBNAME;
    @FXML
    TextField PASSWORD;
    public static String clubname;

    private Stage stage;
    private SocketWrapper socketWrapper;
    public Socket socket;
    public static ObjectOutputStream oos;
    public static ObjectInputStream ois;
    private Thread thr;

    private void connectToServer() throws IOException {
        String serverAddress = "127.0.0.1";
        int serverPort = 44444;
       // socketWrapper = new SocketWrapper(serverAddress, serverPort);
        socket=new Socket(serverAddress, serverPort);
        System.out.println("connetToServer");
//        new ReadThreadClient(socket);

    }
    @Override
    public void start(Stage stage) throws IOException {
        Parent root=FXMLLoader.load(getClass().getResource("ClubLoginPage.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("My Term Project");
        stage.setScene(scene);
        stage.show();
    }

    public static void makeClubWisePlayerList(List<Player>players) {
        ClubAndPlayerList.clubPlayersMap=new HashMap<>();
        System.out.println("inside makeclubwisePlayerList");
        System.out.println("size of clubPlayerMap: "+ClubAndPlayerList.clubPlayersMap.size());
        for(Player p:players) {
            ClubAndPlayerList.addPlayer(p.getClub(),p);
        }
    }

    public void inIt(ActionEvent event){
        try {
            String clubName = CLUBNAME.getText();
            this.clubname = clubName;
            String pass = PASSWORD.getText();
            connectToServer();
            oos = new ObjectOutputStream(socket.getOutputStream());
            ois = new ObjectInputStream(socket.getInputStream());

            System.out.println("CLUBLOGIN"+","+clubName+","+pass);
            oos.writeObject("CLUBLOGIN"+","+clubName+","+pass);
            Object obj= ois.readObject();
            TransferDatabase TDB=(TransferDatabase)obj;
            System.out.println("ois.readObject()");
            if (TDB!=null) {
                Collection.players=new ArrayList<>(TDB.CollectionPlayerList);
                PlayerMarket.players=new ArrayList<>(TDB.PlayerMarketPlayerList);
                makeClubWisePlayerList(Collection.players);
                new ReadThreadClient(socket,ois);
                //new WriteToServer(oos);
                new HelloApplication(event);
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Invalid Password Or Clubname!");
                alert.setContentText("Try Again!");
                Optional<ButtonType> result = alert.showAndWait();
            }
        }catch(Exception e){
            System.out.println(e);
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input!");
            alert.setContentText("Try Again!");
            Optional<ButtonType> result = alert.showAndWait();
        }
    }

    public static void main(String args[])throws Exception {
        System.out.println("main");
        launch();
    }
}
