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
import java.time.LocalDate;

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

    private final Database db = new Database("database/clinic.db");

    @FXML
    private void onRegisterButtonClick(ActionEvent event) {
        String fullName = fullNameField.getText().trim();
        String password = passwordField.getText();
        LocalDate dob = dobPicker.getValue();
        String phone = phoneField.getText().trim();
        boolean isSharedLine = sharedLineCheckBox.isSelected();
        boolean allowVoicemail = voicemailCheckBox.isSelected();
        String street = streetField.getText().trim();
        String city = cityField.getText().trim();
        String postalCode = postalCodeField.getText().trim();
        String email = emailField.getText().trim();
        String familyDoctor = doctorField.getText().trim();
        String insuranceRaw = insuranceField.getText().trim();

        if (fullName.isEmpty() || password.isEmpty() || dob == null || phone.isEmpty() ||
                street.isEmpty() || city.isEmpty() || postalCode.isEmpty() || email.isEmpty()) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Please fill in all required fields.");
            return;
        }

        int healthInsurance = 0;
        if (!insuranceRaw.isEmpty()) {
            try {
                healthInsurance = Integer.parseInt(insuranceRaw);
            } catch (NumberFormatException e) {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Health Insurance must be a valid number.");
                return;
            }
        }

        try {
            int assignedPid = db.generateUniqueID("Patient");
            Address address = new Address(street, city, postalCode);
            ContactPreference contactInfo = new ContactPreference(phone, isSharedLine, allowVoicemail);

            Patient newPatient = new Patient(
                    fullName,
                    dob,
                    contactInfo,
                    assignedPid,
                    password,
                    address,
                    email,
                    familyDoctor,
                    healthInsurance
            );

            int result = db.createPatient(newPatient);
            if (result == 1) {
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Registered! Your Patient ID (PID) is: " + assignedPid);
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Could not register patient.");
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