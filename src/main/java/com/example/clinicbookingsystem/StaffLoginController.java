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
import com.example.clinicbookingsystem.model.Receptionist;

import java.io.IOException;
import java.sql.SQLException;

public class StaffLoginController {

    @FXML
    private final UserRepository repository = new ReceptionistRepository(new DatabaseConnection("database/clinic.db"));

    @FXML
    private Label staffIdLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    private String currentStaffId;

    public void initData(String staffId) {
        this.currentStaffId = staffId;
        if (staffIdLabel != null) {
            staffIdLabel.setText("Staff ID: " + staffId);
        }
    }

    @FXML
    private void onSignInButtonClick(ActionEvent event) {
        String password = passwordField.getText();

        if (password == null || password.trim().isEmpty()) {
            statusLabel.setText("Please enter your staff password.");
            return;
        }

        statusLabel.setText("");
        System.out.println("Authenticating Staff ID: " + currentStaffId);

        try {
            int rid = Integer.parseInt(currentStaffId);
            Person receptionist = repository.selectPerson(rid, password);
            if (receptionist != null) {
                statusLabel.setStyle("-fx-text-fill: green;");
                statusLabel.setText("Welcome, " + receptionist.getFullName() + "!");
                // Navigate to Receptionist Dashboard and pass `receptionist`
            } else {
                statusLabel.setStyle("-fx-text-fill: red;");
                statusLabel.setText("Invalid Staff ID or Password.");
            }
        } catch (NumberFormatException e) {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Staff ID must be numeric.");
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
