package com.example.clinicbookingsystem;
import com.example.clinicbookingsystem.model.AdditionalPatientInfoForm;
import com.example.clinicbookingsystem.model.Patient;
import com.example.clinicbookingsystem.model.Person;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.time.LocalDate;


public class PatientRegistration extends Registration {
    //UI fields the patient's info is read from
    private final TextField fullNameField;
    private final PasswordField passwordField;
    private final DatePicker dobPicker;
    private final TextField phoneField;
    private final TextField streetField;
    private final TextField cityField;
    private final TextField postalCodeField;
    private final TextField emailField;
    private final TextField doctorField;
    private final TextField insuranceField;

    //constructor
    public PatientRegistration(UserRepository repository, TextField fullNameField, PasswordField passwordField,
                               DatePicker dobPicker, TextField phoneField, TextField streetField, TextField cityField,
                               TextField postalCodeField, TextField emailField, TextField doctorField,
                               TextField insuranceField){
        super(repository);
        this.fullNameField = fullNameField;
        this.passwordField = passwordField;
        this.dobPicker = dobPicker;
        this.phoneField = phoneField;
        this.streetField = streetField;
        this.cityField = cityField;
        this.postalCodeField = postalCodeField;
        this.emailField = emailField;
        this.doctorField = doctorField;
        this.insuranceField = insuranceField;
    }

    @Override
    public Patient register() throws SQLException{
        /* getting values from the UI's text fields */
        String fullName = textOf(fullNameField);
        String password = passwordField.getText() == null ? "" : passwordField.getText();
        LocalDate dateOfBirth = dobPicker.getValue();
        String phoneNumber = textOf(phoneField);

        String street = textOf(streetField);
        String city = textOf(cityField);
        String postalCode = textOf(postalCodeField);
        String email = textOf(emailField);
        String familyDoctor = textOf(doctorField);
        String insuranceRaw = textOf(insuranceField);

        //Street, city, postal code and email are NOT NULL in the Patient table
        if(fullName.isEmpty() || password.isEmpty() || dateOfBirth == null || phoneNumber.isEmpty()
                || street.isEmpty() || city.isEmpty() || postalCode.isEmpty() || email.isEmpty()){
            throw new IllegalArgumentException("Please fill in all required fields.");
        }

        int healthInsurance = 0;
        if(!insuranceRaw.isEmpty()){
            try{
                healthInsurance = Integer.parseInt(insuranceRaw);
            }catch(NumberFormatException e){
                throw new IllegalArgumentException("Health Insurance must be a valid number.");
            }
        }

        /* Making the Patient object. The id is a placeholder: the database assigns the real Pid */
        Address address = new Address(street, city, postalCode);
        AdditionalPatientInfoForm info = new AdditionalPatientInfoForm(address, familyDoctor, healthInsurance, email);
        Patient patient = new Patient(fullName, dateOfBirth, phoneNumber, 0, password, info);

        /* Validate that this patient is not already registered */
        PatientRegistrationValidator validator = new PatientRegistrationValidator(this);
        if(!validator.validateRegistration(patient)){
            throw new IllegalArgumentException("A patient with this name and date of birth is already registered.");
        }

        /* Create the patient in the database */
        if(repository.storePerson(patient) != 1){
            throw new SQLException("Could not save the patient to the database.");
        }

        /* Select the new record so we get the Pid the database assigned */
        Person stored = repository.selectPersonBeforeValidation(fullName, dateOfBirth);
        if(!(stored instanceof Patient storedPatient)){
            throw new SQLException("Patient was saved but could not be read back from the database.");
        }
        return storedPatient;
    }
}
