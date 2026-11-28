package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Receptionist;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

public class StaffRegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private DatePicker dobPicker;
    @FXML private TextField phoneField;
    @FXML private TextField deskIdField;
    @FXML private Label statusLabel;

    private final Database db = new Database("database/clinic.db");

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        String fullName = fullNameField.getText().trim();
        String systemUsername = usernameField.getText().trim();
        String password = passwordField.getText();
        LocalDate dob = dobPicker.getValue();
        String phone = phoneField.getText().trim();
        String deskIdRaw = deskIdField.getText().trim();

        if (fullName.isEmpty() || systemUsername.isEmpty() || password.isEmpty() ||
                dob == null || phone.isEmpty() || deskIdRaw.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Please fill in all fields.");
            return;
        }

        int deskId;
        try {
            deskId = Integer.parseInt(deskIdRaw);
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Desk ID must be a valid number.");
            return;
        }

        try {
            int assignedRid = db.generateUniqueID("Receptionist");
            ContactPreference contactInfo = new ContactPreference(phone);

            Receptionist newReceptionist = new Receptionist(
                    fullName,
                    assignedRid,
                    password,
                    dob,
                    contactInfo,
                    systemUsername,
                    deskId
            );

            int rowsAdded = db.createReceptionist(newReceptionist);
            if (rowsAdded == 1) {
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Registered! Your Staff ID (RID) is: " + assignedRid);
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Could not register staff member.");
            }
        } catch (SQLException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Database error: " + e.getMessage());
        }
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