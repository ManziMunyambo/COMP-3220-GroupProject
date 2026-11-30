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

public class StaffRegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private DatePicker dobPicker;
    @FXML private TextField phoneField;
    @FXML private TextField deskIdField;
    @FXML private Label statusLabel;

    private final UserRepository repository = new ReceptionistRepository(new DatabaseConnection("database/clinic.db"));

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        ReceptionistRegistration registration = new ReceptionistRegistration(
                repository, fullNameField, usernameField, passwordField, dobPicker, phoneField, deskIdField);

        try {
            // register() validates the info, creates the receptionist in the database,
            // then selects it back so we can show the Rid the database assigned
            Receptionist newReceptionist = registration.register();
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Registered! Your Staff ID (RID) is: " + newReceptionist.getId());
        } catch (IllegalArgumentException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText(e.getMessage());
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