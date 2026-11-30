package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Patient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class PatientRegisterController {

    @FXML private TextField fullNameField;
    @FXML private PasswordField passwordField;
    @FXML private DatePicker dobPicker;
    @FXML private TextField phoneField;
    @FXML private CheckBox sharedLineCheckBox;
    @FXML private CheckBox voicemailCheckBox;
    @FXML private TextField streetField;
    @FXML private TextField cityField;
    @FXML private TextField postalCodeField;
    @FXML private TextField emailField;
    @FXML private TextField doctorField;
    @FXML private TextField insuranceField;
    @FXML private Label statusLabel;

    private final UserRepository repository = new PatientRepository(new DatabaseConnection("database/clinic.db"));

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        PatientRegistration registration = new PatientRegistration(
                repository, fullNameField, passwordField, dobPicker, phoneField,
                streetField, cityField, postalCodeField, emailField, doctorField, insuranceField);

        try {
            // register() validates the info, creates the patient in the database,
            // then selects it back so we can show the Pid the database assigned
            Patient newPatient = registration.register();
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Registered! Your Patient ID (PID) is: " + newPatient.getId());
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