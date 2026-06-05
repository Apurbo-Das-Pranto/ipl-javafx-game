package com.example.ipl;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.EventObject;
import java.util.List;
import java.util.Optional;

import javafx.scene.image.ImageView;
import javafx.scene.image.Image;



public class MainController {
    private Stage stage;
    private Scene scene;
    public static ArrayList<Country> countries1 = new ArrayList<>();
    public static final String iplLogoSource= "C:/Users/NextGen Laptop/IdeaProjects/IPL/src/main/java/images/iplLogo.png";
    @FXML
    private ListView<Player> listview;
    @FXML
    private ListView<TempPlayer> listview1;
    @FXML
    private ListView<Country> listviewcountry = new ListView<>();
    @FXML
    private Label welcomeText;
    @FXML
    private Label totalSalary;
    @FXML
    TextField name;
    @FXML
    TextField club;
    @FXML
    TextField clubName;
    @FXML
    TextField countryName;
    @FXML
    TextField positionName, minimumSalary;
    @FXML
    TextField maximumSalary;
    @FXML
    TextField maxAge;
    @FXML
    private ImageView clubImage;
    @FXML
    private ImageView iplLogo;
    @FXML
    private ImageView tempClubImage;
    @FXML
    private Label clubNameLabel,positionNameLabel;
    public static ArrayList<TempPlayer> PlayerList = new ArrayList<>();

    public MainController()
    {

    }
    public MainController(ActionEvent event) {
        try {
           FXMLLoader  loader = new FXMLLoader(getClass().getResource("MainMenu.fxml"));
            Parent root = loader.load();
            setClientImage();
            Stage stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public void setClientImage() {
        try {
            String clubName = Client.clubname;
            String imgSource = "C:/Users/NextGen Laptop/IdeaProjects/IPL/src/main/java/images/" + clubName.toLowerCase().replace(" ", "_") + ".png";

            // Use FileInputStream to load the image from the local file system
            FileInputStream fileInputStream1 = new FileInputStream(iplLogoSource);
            Image image1 = new Image(fileInputStream1);
            clubImage.setImage(image1);
            FileInputStream fileInputStream2 = new FileInputStream(imgSource);
            Image image2 = new Image(fileInputStream2);
            iplLogo.setImage(image2);

            // Adjust the dimensions while preserving the ratio
            double maxDimension = 300.0; // Example: max size for height or width
            if (image1.getHeight() > image1.getWidth()) {
                clubImage.setFitHeight(maxDimension);
                clubImage.setFitWidth(0); // Automatically calculate based on ratio
            } else {
                clubImage.setFitWidth(maxDimension);
                clubImage.setFitHeight(0); // Automatically calculate based on ratio
            }
        } catch (Exception e) {
            System.err.println("Error loading image for club: " + e.getMessage());
        }
    }



    public void playerSearch(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PlayerSearch.fxml"));
        Parent root = loader.load();
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }

        // Set up the stage and scene
        Stage stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void byPlayerName(ActionEvent e) throws IOException {
        System.out.println("Inside ByPlayerName");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ByPlayerName.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }

        // Set up the stage and scene
        Stage stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    //after byPlayerNameMethod
    public void showPlayerByName(ActionEvent e) throws IOException {
        String playerName = name.getText();
        Player p = Collection.searchPlayerByName(playerName);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Player Not Found With The Name!");
            alert.setContentText("Try another name");
            Optional<ButtonType> result = alert.showAndWait();
        }
        else {
            String s;
            if (p.getNumber() == -1) s = "Not Provided";
            else s = Integer.toString(p.getNumber());
            TempPlayer t = new TempPlayer(p.getName(), p.getCountry(), p.getAge(), p.getPosition(), p.getHeight(), p.getClub(), s, p.getSalary());
            showDetailsWindow(t);
        }
    }

    public void byClubAndCountry(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ByClubAndCountry.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }

        // Set up the stage and scene
        Stage stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void showPlayerByCountryAndClub(ActionEvent event) throws Exception {
        String countryNameString = countryName.getText();
        String clubNameString = clubName.getText();
        List<Player> p = Collection.searchPlayerByClubAndCountry(countryNameString, clubNameString);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Player Not Found With The Country and Club!");
            alert.setContentText("Try another name");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
            }
            PlayerList = tempPlayerlist;
            Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
            stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }

    public void byPosition(ActionEvent e) throws IOException {
        // Load the FXML file
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ByPosition.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }

        // Set up the stage and scene
        Stage stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    public void showPlayerByPosition(ActionEvent event) throws Exception {
        String positionNameString = positionName.getText();
        List<Player> p = Collection.searchPlayerByPosition(positionNameString);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Player Not Found With The Position!");
            alert.setContentText("Try another position");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
            }
            PlayerList = tempPlayerlist;
            Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
            stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }

    public void bySalaryRange(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("BySalaryRange.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void showPlayerBySalary(ActionEvent event) throws Exception {
        BigDecimal from = new BigDecimal(minimumSalary.getText());
        BigDecimal to = new BigDecimal(maximumSalary.getText());

        List<Player> p = Collection.searchPlayerBySalary(from, to);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Player Not Found in The Salary Range!");
            alert.setContentText("Try another range");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
            }
            PlayerList = tempPlayerlist;
            Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
            stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }
    }

    public void countrywisePlayerCount(ActionEvent e) throws IOException {

        List<Country> countries = Collection.countryWisePlayerCount();
        if (countries == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Found Null!");
            alert.setContentText("Try another name");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            for (int i = 0; i < countries.size(); i++) countries1.add(countries.get(i));

            Parent root = FXMLLoader.load(getClass().getResource("CountryAndCountTable.fxml"));
            EventObject event;
            stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }

    public void clubSearch(ActionEvent e) throws IOException {
        //Parent root = FXMLLoader.load(getClass().getResource("ClubSearch.fxml"));
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ClubSearch.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void byMaximumSalary(ActionEvent e) throws IOException {
        //Parent root = FXMLLoader.load(getClass().getResource("ByMaximumSalary.fxml"));
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ByMaximumSalary.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void showPlayerByMaximumSalary(ActionEvent e) throws IOException {
        String clubNameString = clubName.getText();
        List<Player> p = Collection.maxSalaryHolder(clubNameString);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Clubname or No Player Found!");
            alert.setContentText("Try again");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
            }
            PlayerList = tempPlayerlist;
            Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
            stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }

    public void byMaximumAge(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ByMaximumAge.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void showPlayerByMaximumAge(ActionEvent e) throws IOException {

        String clubNameString = clubName.getText();
        List<Player> p = Collection.maxAgedPlayer(clubNameString);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Clubname or No Player Found!");
            alert.setContentText("Try again");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
            }
            PlayerList = tempPlayerlist;
            Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
            stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }

    public void byMaximumHeight(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ByMaximumHeight.fxml"));
        Parent root = loader.load();
        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void showPlayerByMaximumHeight(ActionEvent e) throws IOException {
        String clubNameString = clubName.getText();
        List<Player> p = Collection.maxHeightHolder(clubNameString);
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Clubname or No Player Found!");
            alert.setContentText("Try again");
            Optional<ButtonType> result = alert.showAndWait();
        } else {
            ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
            }
            PlayerList = tempPlayerlist;
            Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
            stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        }

    }

    public void byTotalYearlySalary(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("TotalYearlySalary.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void showTotalYearlySalary(ActionEvent e) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ShowTotalYearlySalary.fxml"));
            Parent root = loader.load();

            // Set the club name directly after loading the FXML
            clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
            if (clubNameLabel != null) {
                clubNameLabel.setText(Client.clubname); // Dynamically set the club name
            }
            stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
            scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
            BigDecimal total = Collection.totalSalary(Client.clubname);
            if(total.equals(new BigDecimal(-1))) throw new Exception();
            Label totalSalary = (Label) root.lookup("#totalSalary");
            if (totalSalary != null) {
                totalSalary.setText("Total Yearly Salary "+"of "+clubName.getText()+": " + total);
            }
        } catch (Exception ex) {
            System.out.println(ex);
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid!");
            alert.setContentText("Try again");
            Optional<ButtonType> result = alert.showAndWait();
        }
    }

    public void playerAdd(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("AddPlayer.fxml"));
        Parent root = loader.load();

        // Set the club name directly after loading the FXML
        clubNameLabel = (Label) root.lookup("#clubNameLabel"); // Ensure fx:id is "clubNameLabel"
        if (clubNameLabel != null) {
            clubNameLabel.setText(Client.clubname); // Dynamically set the club name
        }
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void ExitProgram(ActionEvent event) throws Exception {
        Platform.exit();
    }

    @FXML
    void showPlayerListOfClub(ActionEvent event) throws Exception {
        List<Player> p = ClubAndPlayerList.getPlayers(Client.clubname);
        ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
        for (int i = 0; i < p.size(); i++) {
            tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
        }
        PlayerList = tempPlayerlist;
        Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
        stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }

    public void BuyPlayerList(ActionEvent event) throws Exception {
        List<Player> p = PlayerMarket.players;    //   ClubAndPlayerList.getPlayers( Client.clubname);
        ArrayList<TempPlayer> tempPlayerlist = new ArrayList<>();
        for (int i = 0; i < p.size(); i++) {
            tempPlayerlist.add(new TempPlayer(p.get(i).getName(), p.get(i).getCountry(), p.get(i).getAge(), p.get(i).getPosition(), p.get(i).getHeight(), p.get(i).getClub(), Integer.toString(p.get(i).getNumber()), p.get(i).getSalary()));
        }
        PlayerList = tempPlayerlist;
        Parent root = FXMLLoader.load(getClass().getResource("showPlayerTableForMyPlayers.fxml"));
        stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    private void showDetailsWindow(TempPlayer player) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PlayerDetails.fxml"));
            Parent root = loader.load();

            // Pass the player data to the details controller
            PlayerDetailsController controller = loader.getController();
            controller.setPlayerDetails(player);

            // Create and show the details stage
            Stage detailsStage = new Stage();
            detailsStage.setTitle(player.getName() + " - Details");
            detailsStage.setScene(new Scene(root));
            detailsStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void changePassword(ActionEvent event)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("ChangePassword.fxml"));
        stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void back(ActionEvent event) throws IOException
    {
        new MainMenuApplication(event);
    }

    public void logout(ActionEvent event) {
        try {
            //System.out.println("inside logout");
            Client.oos.writeObject("LOGOUT"+","+Client.clubname);
            Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
            stage = (Stage) ((Node) (event.getSource())).getScene().getWindow();
            scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        }catch (Exception e) {
            System.out.println("inside Logout :"+e.getMessage());
        }
    }
}