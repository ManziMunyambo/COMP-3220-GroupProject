package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Person;
import com.example.clinicbookingsystem.model.Receptionist;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.time.LocalDate;

public class ReceptionistRegistration extends Registration {
    //UI fields the receptionist's info is read from
    private final TextField fullNameField;
    private final TextField usernameField;
    private final PasswordField passwordField;
    private final DatePicker dobPicker;
    private final TextField phoneField;
    private final TextField deskIdField;

    //constructor
    public ReceptionistRegistration(UserRepository repository, TextField fullNameField, TextField usernameField,
                                    PasswordField passwordField, DatePicker dobPicker, TextField phoneField,
                                    TextField deskIdField){
        super(repository);
        this.fullNameField = fullNameField;
        this.usernameField = usernameField;
        this.passwordField = passwordField;
        this.dobPicker = dobPicker;
        this.phoneField = phoneField;
        this.deskIdField = deskIdField;
    }

    @Override
    public Receptionist register() throws SQLException{
        /* getting values from the UI's fields */
        String fullName = textOf(fullNameField);
        String systemUsername = textOf(usernameField);
        String password = passwordField.getText() == null ? "" : passwordField.getText();
        LocalDate dateOfBirth = dobPicker.getValue();
        String phoneNumber = textOf(phoneField);
        String deskIdRaw = textOf(deskIdField);

        if(fullName.isEmpty() || systemUsername.isEmpty() || password.isEmpty()
                || dateOfBirth == null || phoneNumber.isEmpty() || deskIdRaw.isEmpty()){
            throw new IllegalArgumentException("Please fill in all fields.");
        }

        int deskId;
        try{
            deskId = Integer.parseInt(deskIdRaw);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("Desk ID must be a valid number.");
        }

        /* The id is a placeholder: the database assigns the real Rid when the record is stored */
        Receptionist receptionist = new Receptionist(fullName, 0, password, dateOfBirth, phoneNumber, systemUsername, deskId);

        /* Validate that this receptionist is not already registered */
        ReceptionistRegistrationValidator validator = new ReceptionistRegistrationValidator(this);
        if(!validator.validateRegistration(receptionist)){
            throw new IllegalArgumentException("A receptionist with this name and date of birth is already registered.");
        }

        /* Create the receptionist in the database */
        if(repository.storePerson(receptionist) != 1){
            throw new SQLException("Could not save the receptionist to the database.");
        }

        /* Select the new record so we get the Rid the database assigned */
        Person stored = repository.selectPersonBeforeValidation(fullName, dateOfBirth);
        if(!(stored instanceof Receptionist storedReceptionist)){
            throw new SQLException("Receptionist was saved but could not be read back from the database.");
        }
        return storedReceptionist;
    }
}
