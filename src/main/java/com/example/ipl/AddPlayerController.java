package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.math.BigDecimal;
//import java.util.Collection;
import java.util.Optional;

public class AddPlayerController {
    private Stage stage;
    private Scene scene;
    @FXML
    TextField Name;
    @FXML
    TextField Country;
    @FXML
    TextField Position;
    @FXML
    TextField Club;
    @FXML
    TextField Age;
    @FXML
    TextField Height;
    @FXML
    TextField Number;
    @FXML
    TextField Salary;
    public void addPlayers(ActionEvent e) throws Exception {
        try {
            String name = Name.getText();
            int age = Integer.parseInt(Age.getText());
            double height = Double.parseDouble(Height.getText());
            int number = Integer.parseInt(Number.getText());
            BigDecimal salary= new BigDecimal(Salary.getText());
            try {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation!");
                alert.setContentText("Are you sure you want to add this player?");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.get() == ButtonType.OK) {
                    if (Collection.searchPlayerByName(Name.getText()) != null ) {
                        throw new Exception();
                    }
                    Client.oos.writeObject("ADD_Player"+','+Name.getText()+','+Country.getText()+','+Age.getText()+','+Position.getText()+','+Height.getText()+','+Club.getText()+','+Number.getText()+','+Salary.getText());
                    new MainMenuApplication(e);
                }
            }catch (Exception ex)
            {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid!");
                alert.setContentText("Name already exists!");
                Optional<ButtonType> result = alert.showAndWait();
            }
        }catch (Exception ev)
        {
            System.out.println("addPlayer");
            Alert alert1 = new Alert(Alert.AlertType.ERROR);
            alert1.setTitle("Error!");
            alert1.setContentText("Invalid Inputs!");
            alert1.showAndWait();
        }

    }
    public void mainMenu (ActionEvent e) throws Exception {
        new MainMenuApplication(e);
    }

}
