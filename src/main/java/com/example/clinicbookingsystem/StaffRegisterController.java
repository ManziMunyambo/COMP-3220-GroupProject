package com.example.clinicbookingsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class StaffRegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField ridField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private DatePicker dobPicker;
    @FXML private TextField phoneField;
    @FXML private TextField deskIdField;
    @FXML private Label statusLabel;

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        String fullName = fullNameField.getText().trim();
        String ridRaw = ridField.getText().trim();
        String systemUsername = usernameField.getText().trim();
        String password = passwordField.getText();
        LocalDate dob = dobPicker.getValue();
        String phone = phoneField.getText().trim();
        String deskIdRaw = deskIdField.getText().trim();

        if (fullName.isEmpty() || ridRaw.isEmpty() || systemUsername.isEmpty() ||
                password.isEmpty() || dob == null || phone.isEmpty() || deskIdRaw.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Please fill in all fields.");
            return;
        }

        int rid;
        int deskId;
        try {
            rid = Integer.parseInt(ridRaw);
            deskId = Integer.parseInt(deskIdRaw);
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Staff ID (RID) and Desk ID must be valid numbers.");
            return;
        }

        statusLabel.setStyle("-fx-text-fill: green;");
        statusLabel.setText("Validated registration for Staff RID: " + rid);
        // Ready to pass into your teammate's Database.java / ReceptionistRegistration insert method
    }

    @FXML
    private void onBackButtonClick(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Clinic Booking System - Login");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            statusLabel.setText("Failed to return to main login.");
        }
    }
}