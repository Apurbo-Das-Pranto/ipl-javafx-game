package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;

public class ChangePasswordController {

    @FXML
    private PasswordField oldPasswordField;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private PasswordField confirmPasswordField;
    volatile public static boolean isValidPass=false;
    @FXML
    private void handleChangePassword(ActionEvent event) {
        try {
            String oldPassword = oldPasswordField.getText();
            String newPassword = newPasswordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            // Validation logic
            if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "All fields are required.");
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                showAlert(Alert.AlertType.ERROR, "Error", "New password and confirm password do not match.");
                return;
            }

            // Simulate checking old password and updating new password
            Client.oos.writeObject("CHANGE_PASSWORD" + ","+Client.clubname+"," + oldPassword + "," + newPassword);
            try {
                new MainMenuApplication(event);
            }catch (Exception e) {
                System.out.println("Error: "+e.getMessage());
            }
        }catch (Exception e) {
            System.out.println("in ChangePasswordController: "+e.getMessage());
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        try {
            new MainMenuApplication(event);
        }catch (Exception e) {
            System.out.println("Error: "+e.getMessage());
        }

    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
