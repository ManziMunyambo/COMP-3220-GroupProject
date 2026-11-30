package com.example.clinicbookingsystem;
import com.example.clinicbookingsystem.model.Person;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import com.example.clinicbookingsystem.model.Patient;

import java.io.IOException;
import java.sql.SQLException;

public class PatientLoginController {

    @FXML
    private Label patientIdLabel;

    @FXML
    private final UserRepository repository = new PatientRepository(new DatabaseConnection("database/clinic.db"));

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    private String currentPatientId;

    public void initData(String patientId) {
        this.currentPatientId = patientId;
        if (patientIdLabel != null) {
            patientIdLabel.setText("Patient ID: " + patientId);
        }
    }

    @FXML
    private void onSignInButtonClick(ActionEvent event) {
        String password = passwordField.getText();

        if (password == null || password.trim().isEmpty()) {
            statusLabel.setText("Please enter your password.");
            return;
        }

        statusLabel.setText("");
        System.out.println("Authenticating Patient ID: " + currentPatientId);

        try {
            int pid = Integer.parseInt(currentPatientId);
            Person patient = repository.selectPerson(pid, password);
            if (patient != null) {
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Welcome, " + patient.getFullName() + "!");
                // Navigate to Patient Dashboard and pass `patient`
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Invalid Patient ID or Password.");
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Patient ID must be numeric.");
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