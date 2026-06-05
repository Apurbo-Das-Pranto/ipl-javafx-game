package com.example.ipl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


public class ShowPlayerController implements Initializable {

    @FXML
    TableView<TempPlayer>table=new TableView<>();
    @FXML
    private TableColumn<TempPlayer, String> name = new TableColumn<> ();
    @FXML
    private TableColumn<TempPlayer, String> country = new TableColumn<> ();
    @FXML
    private TableColumn<TempPlayer, String> club = new TableColumn<> ();
    @FXML
    private TableColumn<TempPlayer, String> position = new TableColumn<> ();
    @FXML
    Stage stage;
    @FXML
    Scene scene;
    @FXML
    private TableColumn<TempPlayer, Integer> age = new TableColumn<>();
    @FXML
    private TableColumn<TempPlayer, String> number = new TableColumn<>();
    @FXML
    private TableColumn<TempPlayer, Double> salary = new TableColumn<>();
    @FXML
    private TableColumn<TempPlayer, Double> height = new TableColumn<>();
    @FXML
    ObservableList<TempPlayer> list = FXCollections.observableArrayList(MainController.PlayerList);
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        country.setCellValueFactory(new PropertyValueFactory<>("country"));
        club.setCellValueFactory(new PropertyValueFactory<>("club"));
        position.setCellValueFactory(new PropertyValueFactory<>("position"));
        age.setCellValueFactory(new PropertyValueFactory<>("age"));
        number.setCellValueFactory(new PropertyValueFactory<>("number"));
        salary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        height.setCellValueFactory(new PropertyValueFactory<>("height"));
        table.setItems(list);
    }
    public void Back (ActionEvent e)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("PlayerSearch.fxml"));
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void Back1 (ActionEvent e)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("ClubSearch.fxml"));
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void BackToMainMenu(ActionEvent e)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("MainMenu.fxml"));
        stage = (Stage) ((Node) (e.getSource())).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
