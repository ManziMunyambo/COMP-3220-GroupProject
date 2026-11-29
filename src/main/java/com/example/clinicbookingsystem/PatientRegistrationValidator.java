package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Patient;
import com.example.clinicbookingsystem.model.Person;
import java.sql.SQLException;

public class PatientRegistrationValidator extends RegistrationValidator {
    //constructor
    public PatientRegistrationValidator(Registration registrationSession){
        super(registrationSession);
    }

    @Override
    public boolean validateRegistration(Person person) throws SQLException{
        try{
            //Confirm a patient with an info form was passed
            if(person instanceof Patient patient && patient.getPersonalInfo() != null){
                //Use polymorphism on the registration session
                PatientRegistration registration = (PatientRegistration) registrationSession;
                //Check if patient already exists in database based on name, address, and date of birth
                Person returnedResult = registration.getRepository().selectPersonBeforeValidation(
                        patient.getFullName(), patient.getDateOfBirth());
                //If no patient was returned, validation is complete; otherwise it fails
                return returnedResult == null;
            }
            //If person is not a patient, return false
            return false;
        }catch(SQLException e){
            System.out.println("An error occurred while querying the database: "+e);
            return false;
        }
    }
}
