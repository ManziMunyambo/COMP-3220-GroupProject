package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Patient;
import com.example.clinicbookingsystem.model.Person;

public class PatientRegistrationValidator extends RegistrationValidator {
    //constructor
    public PatientRegistrationValidator(Registration registrationSession){
        super(registrationSession);
    }

    @Override
    public boolean validateRegistration(Person person){
        //Confirm a patient with an info form was passed
        if(person instanceof Patient patient && patient.getPersonalInfo() != null){
            //Check if patient already exists in database based on name, address, and date of birth
            Patient returnedResult = registrationSession.getDatabase().selectPatientValidate(
                    patient.getFullName(), patient.getPersonalInfo().getAddress(), patient.getDateOfBirth());
            //If no patient was returned, validation is complete; otherwise it fails
            return returnedResult == null;
        }
        //If person is not a patient, return false
        return false;
    }
}
