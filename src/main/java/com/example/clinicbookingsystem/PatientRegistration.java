package com.example.clinicbookingsystem;
import com.example.clinicbookingsystem.model.AdditionalPatientInfoForm;
import com.example.clinicbookingsystem.model.Patient;
import resources.com.example.clinicbookingsystem.*;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;


public class PatientRegistration extends Registration {
    private static final AtomicInteger NEXT_PATIENT_ID = new AtomicInteger(1);
    
    //constructor
    public PatientRegistration(){}

    @Override
    public Patient register(){
        /* getting values from the UI's text fields */
        String fullName = fullNameField.getText().trim();
        String password = passwordField.getText();
        LocalDate dateOfBirth = dobPicker.getValue();
        String phoneNumber = phoneField.getText().trim();

        String street = streetField.getText().trim();
        String city = cityField.getText().trim();
        String postalCode = postalCodeField.getText().trim();
        String email = emailField.getText().trim();
        String familyDoctor = doctorField.getText().trim();
        int healthInsurance = Integer.parsInt(insuranceField.getText().trim());

        int id = generatePatientID();

        /* Making and returning the Patient object */
        Address address = new Address(street, city, postalCode);
        AdditionalPatientInfoForm info = new AdditionalPatientInfoForm(address, familyDoctor, healthInsurance, email);
        Patient patient = new Patient(fullName, null, phoneNumber, id, password, info);
        
        return patient;
    }

    //helper method that generates a unique ID
    private int generatePatientID(){
        return NEXT_PATIENT_ID.getAndIncrement();
        //patientID will start at 1 and increase for every new patient.
    }
}