package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Optional;

public class PlayerDetailsController {
    String playerName=new String();
    String clubName=new String();
    @FXML
    private ImageView playerImageView; // Add ImageView reference
    @FXML
    private ImageView clubImageView;
    @FXML
    private ImageView countryImageView;
    @FXML
    private Label nameLabel;
    @FXML
    private Label countryLabel;
    @FXML
    private Label clubLabel;
    @FXML
    private Label positionLabel;
    @FXML
    private Label ageLabel;
    @FXML
    private Label numberLabel;
    @FXML
    private Label salaryLabel;
    @FXML
    private Label heightLabel;
    @FXML
    private Button actionButton;

    public void setPlayerDetails(TempPlayer player) {
        playerName=player.getName();
        //clubName=player.getClub();
        clubName=Client.clubname;
        nameLabel.setText("Name: " + player.getName());
        countryLabel.setText("Country: " + player.getCountry());
        clubLabel.setText("Club: " + player.getClub());
        positionLabel.setText("Position: " + player.getPosition());
        ageLabel.setText("Age: " + player.getAge());
        numberLabel.setText("Number: " + player.getNumber());
        //salaryLabel.setText("Salary: " +  player.getSalary());
        salaryLabel.setText("Salary: " + player.getSalary().toPlainString());
        heightLabel.setText("Height: " + player.getHeight());
        // Dynamically set the player's image
        setPlayerImage(player.getPlayerImagePath());
        setClubImage(player.getClubImagePath());
        setCountryImage(player.getCountryImagePath());
        if(PlayerMarket.isInMarket(player.getName()))
        {
            actionButton.setText("Buy");
        }else
        {
            actionButton.setText("Sell");
        }
    }

    private void setPlayerImage(String imagePath) {
        try {
            // Load the image using the provided path
            FileInputStream fileInputStream1 = new FileInputStream("C:/Users/NextGen Laptop/IdeaProjects/IPL/src/main/java/images/"+imagePath);
            Image image = new Image(fileInputStream1);
            playerImageView.setImage(image);
            // Adjust the dimensions while preserving the ratio
            double maxDimension = 200.0; // Example: max size for height or width
            if (image.getHeight() > image.getWidth()) {
               playerImageView.setFitHeight(maxDimension);
                playerImageView.setFitWidth(0); // Automatically calculate based on ratio
            } else {
                playerImageView.setFitWidth(maxDimension);
                playerImageView.setFitHeight(0); // Automatically calculate based on ratio
            }
        } catch (Exception e) {
            loadDefaultImage("defaultPlayer.png");
        }

    }

    private void setClubImage(String imagePath) {
        try {
            FileInputStream fileInputStream1 = new FileInputStream("C:/Users/NextGen Laptop/IdeaProjects/IPL/src/main/java/images/"+imagePath);
            Image image = new Image(fileInputStream1);
            clubImageView.setImage(image);
            // Adjust the dimensions while preserving the ratio
            double maxDimension = 200.0; // Example: max size for height or width
            if (image.getHeight() > image.getWidth()) {
                clubImageView.setFitHeight(maxDimension);
                clubImageView.setFitWidth(0); // Automatically calculate based on ratio
            } else {
                clubImageView.setFitWidth(maxDimension);
                clubImageView.setFitHeight(0); // Automatically calculate based on ratio
            }
        } catch (Exception e) {
            loadDefaultImage("defaultClub.png");
        }

    }

    private void setCountryImage(String imagePath) {
        try {
            FileInputStream fileInputStream1 = new FileInputStream("C:/Users/NextGen Laptop/IdeaProjects/IPL/src/main/java/images/"+imagePath);
            Image image = new Image(fileInputStream1);
            countryImageView.setImage(image);
            // Adjust the dimensions while preserving the ratio
            double maxDimension = 200.0; // Example: max size for height or width
            if (image.getHeight() > image.getWidth()) {
                countryImageView.setFitHeight(maxDimension);
                countryImageView.setFitWidth(0); // Automatically calculate based on ratio
            } else {
                countryImageView.setFitWidth(maxDimension);
                countryImageView.setFitHeight(0); // Automatically calculate based on ratio
            }
        } catch (Exception e) {
            loadDefaultImage("defaultCountry.png");
        }

    }

    private void loadDefaultImage(String extension) {
        try {
            // Load the default image
            FileInputStream fileInputStream1 = new FileInputStream("C:/Users/NextGen Laptop/IdeaProjects/IPL/src/main/java/images/"+extension);
            Image image = new Image(fileInputStream1);
            if(extension.equals("defaultPlayer.png")){
                playerImageView.setImage(image);
                double maxDimension = 200.0; // Example: max size for height or width
                if (image.getHeight() > image.getWidth()) {
                    playerImageView.setFitHeight(maxDimension);
                    playerImageView.setFitWidth(0); // Automatically calculate based on ratio
                } else {
                    playerImageView.setFitWidth(maxDimension);
                    playerImageView.setFitHeight(0); // Automatically calculate based on ratio
                }
            }
            else if(extension.equals("defaultClub.png")){
                clubImageView.setImage(image);
                double maxDimension = 200.0;
                if (image.getHeight() > image.getWidth()) {
                    clubImageView.setFitHeight(maxDimension);
                    clubImageView.setFitWidth(0);
                } else {
                    clubImageView.setFitWidth(maxDimension);
                    clubImageView.setFitHeight(0); // Automatically calculate based on ratio
                }
            }
            else {
                countryImageView.setImage(image);
                double maxDimension = 200.0;
                if (image.getHeight() > image.getWidth()) {
                    countryImageView.setFitHeight(maxDimension);
                    countryImageView.setFitWidth(0);
                } else {
                    countryImageView.setFitWidth(maxDimension);
                    countryImageView.setFitHeight(0); // Automatically calculate based on ratio
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading default image,extension: " + e.getMessage());
        }
    }

    public void handleActionButtonClick(ActionEvent event) {
        if(actionButton.getText().equals("Buy"))
        {
            if(!PlayerMarket.isInMarket(playerName))
            {
                Alert alert1 = new Alert(Alert.AlertType.ERROR);
                alert1.setTitle("Error!");
                alert1.setContentText("This player is not available to Buy!");
                Optional<ButtonType> result = alert1.showAndWait();
            }
            else {
                if(ClubAndPlayerList.isInClub(Client.clubname,playerName)==true)
                {
                    Alert alert1 = new Alert(Alert.AlertType.ERROR);
                    alert1.setTitle("Error!");
                    alert1.setContentText("This player is still in your club!");
                    Optional<ButtonType> result = alert1.showAndWait();
                }else{
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation!");
                alert.setContentText("Are you sure you want to Buy the player?");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    //WriteToServer.write("BUY" + "," + playerName+","+clubName);
                    try {
                        Client.oos.writeObject("BUY" + "," + playerName+","+clubName);
                    }catch(IOException e)
                    {
                        System.out.println("in playerDetailsController:"+e);
                    }
                }
                }
            }
        }
        else
        {
            if(ClubAndPlayerList.isInClub(Client.clubname,playerName)==true)
            {
                if(PlayerMarket.isInMarket(playerName))
                {
                    Alert alert1 = new Alert(Alert.AlertType.ERROR);
                    alert1.setTitle("Error!");
                    alert1.setContentText("This player is already in Market!");
                    Optional<ButtonType> result = alert1.showAndWait();
                }
                else {

                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Confirmation!");
                    alert.setContentText("Are you sure you want to sell the player?");
                    Optional<ButtonType> result = alert.showAndWait();
                    if (result.get() == ButtonType.OK) {
                        //WriteToServer.write("SELL" + "," +name);
                        try {
                            Client.oos.writeObject("SELL"+","+playerName);

                        }catch(IOException e)
                        {
                            System.out.println("in playerDetailsController:"+e);
                        }
                    }
                }
            }else{
                Alert alert1 = new Alert(Alert.AlertType.ERROR);
                alert1.setTitle("Error!");
                alert1.setContentText("This player is not from your club!");
                Optional<ButtonType> result = alert1.showAndWait();
                }
        }
        }
    }
