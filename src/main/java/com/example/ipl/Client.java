package com.example.ipl;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import util.SocketWrapper;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Client extends Application {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;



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

    private void connectToServer() {
       try {
           String serverAddress = "127.0.0.1";
           int serverPort = 44444;
           // socketWrapper = new SocketWrapper(serverAddress, serverPort);
           socket = new Socket(serverAddress, serverPort);
           //System.out.println("connetToServer");
       }catch (Exception e){
           e.printStackTrace();
       }
    }
    @Override
    public void start(Stage stage) throws IOException {
        Parent root=FXMLLoader.load(getClass().getResource("Login.fxml"));
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        stage.setTitle("My Term Project");
        stage.setScene(scene);
        stage.show();
    }

    public static void makeClubWisePlayerList(List<Player>players) {
        ClubAndPlayerList.clubPlayersMap=new HashMap<>();
        for(Player p:players) {
            ClubAndPlayerList.addPlayer(p.getClub(),p);
        }
    }


    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();
        this.clubname = username;

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter both username and password.");
            return;
        }

        connectToServer();
        try {
            oos = new ObjectOutputStream(socket.getOutputStream());
            ois = new ObjectInputStream(socket.getInputStream());
            oos.writeObject("CLUBLOGIN" + "," + username + "," + password);
            Object obj = ois.readObject();
            TransferDatabase TDB = (TransferDatabase) obj;
            if (TDB != null) {
                statusLabel.setText("Login successful!");
                statusLabel.setStyle("-fx-text-fill: green;");
                Collection.players = new ArrayList<>(TDB.CollectionPlayerList);
                PlayerMarket.players = new ArrayList<>(TDB.PlayerMarketPlayerList);
                makeClubWisePlayerList(Collection.players);
                new ReadThreadClient(socket, ois);
                new MainMenuApplication(event);
            } else {
                statusLabel.setText("Invalid username or password or the club has already been logged in.");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void handleReset(ActionEvent event) {
        usernameField.clear();
        passwordField.clear();
        statusLabel.setText("");
    }

    public static void main(String args[])throws Exception {
        launch();
    }

    public void handleExit(ActionEvent event) {
        Platform.exit();
    }
}
