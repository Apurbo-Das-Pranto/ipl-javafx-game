package com.example.ipl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


public class ShowPlayerControllerForMyPlayers implements Initializable {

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
    private TableColumn<TempPlayer, Void> details = new TableColumn<>();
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
        // Setting up the "Details" column
        details.setCellFactory(param -> new TableCell<>() {
            private final Button detailsButton = new Button("Details");

            {
                detailsButton.setOnAction(event -> {
                    TempPlayer player = getTableView().getItems().get(getIndex());
                    showDetailsWindow(player); // Method to display details
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(detailsButton);
                }
            }
        });

        table.setItems(list);
    }
    public void BackToMainMenu(ActionEvent e)throws Exception {
        new MainMenuApplication(e);
    }

    private void showDetailsWindow(TempPlayer player) {
        try {
            // Load the FXML file for the details window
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
}
