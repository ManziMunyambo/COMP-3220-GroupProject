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

public class PatientRegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField pidField;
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

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        String fullName = fullNameField.getText().trim();
        String pid = pidField.getText().trim();
        String password = passwordField.getText();
        LocalDate dob = dobPicker.getValue();
        String phone = phoneField.getText().trim();
        String isSharedLine = sharedLineCheckBox.isSelected() ? "Yes" : "No";
        String allowVoicemail = voicemailCheckBox.isSelected() ? "Yes" : "No";
        String street = streetField.getText().trim();
        String city = cityField.getText().trim();
        String postalCode = postalCodeField.getText().trim();
        String email = emailField.getText().trim();
        String familyDoctor = doctorField.getText().trim();
        String insuranceRaw = insuranceField.getText().trim();

        if (fullName.isEmpty() || pid.isEmpty() || password.isEmpty() || dob == null || phone.isEmpty() || insuranceRaw.isEmpty()) {
            statusLabel.setText("Please fill in all required fields.");
            return;
        }

        int healthInsurance;
        try {
            healthInsurance = Integer.parseInt(insuranceRaw);
        } catch (NumberFormatException e) {
            statusLabel.setText("Health Insurance must be a valid number.");
            return;
        }

        statusLabel.setStyle("-fx-text-fill: green;");
        statusLabel.setText("Validated registration for PID: " + pid);
        // Ready to pass into your teammate's Database.java insert method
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