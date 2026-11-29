package com.example.clinicbookingsystem;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import java.sql.SQLException;

public class HelloController {
    private UserRepository repository;

    @FXML
    private RadioButton patientRadio;

    @FXML
    private RadioButton staffRadio;

    @FXML
    private TextField idField;

    @FXML
    private TextField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    protected void handleLogin() throws SQLException{
        try{
            String enteredId = idField.getText().trim();
            String enteredPassword = passwordField.getText().trim();

            if (enteredId.isEmpty()) {
                messageLabel.setText("Please enter an ID to log in.");
                return;
            }
            if (patientRadio.isSelected()) {
                repository = new PatientRepository(repository.getConnection());
                int id = Integer.parseInt(enteredId);
                if(repository.selectPerson(id, enteredPassword) != null){
                    messageLabel.setText("Navigating to Patient Dashboard for ID: " + id);

                }else{
                    messageLabel.setText("Could not find the patient with specified ID and password");
                }
            } else if (staffRadio.isSelected()) {
                repository = new ReceptionistRepository(repository.getConnection());
                int id = Integer.parseInt(enteredId);
                if(repository.selectPerson(id, enteredPassword) != null){
                    messageLabel.setText("Navigating to Receptionist Dashboard for ID: " + id);
                }else{
                    messageLabel.setText("Could not find the receptionist with specified ID and password");
                }        
            } else {
                messageLabel.setText("Please select a role.");
            }
        }catch(SQLException e){
            System.out.println("An error occurred while querying the database: "+e);
        }
        
    }
}
