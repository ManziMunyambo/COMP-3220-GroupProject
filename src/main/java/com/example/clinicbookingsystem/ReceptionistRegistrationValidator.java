package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Person;
import com.example.clinicbookingsystem.model.Receptionist;

public class ReceptionistRegistrationValidator extends RegistrationValidator {
    //constructor
    public ReceptionistRegistrationValidator(Registration registrationSession){
        super(registrationSession);
    }

    @Override
    public boolean validateRegistration(Person person){
        //Check whether the receptionist already exists in the system based on name and birth date
        if(person instanceof Receptionist receptionist){
            Receptionist returnedResult = registrationSession.getDatabase().selectReceptionistValidate(
                    receptionist.getFullName(), receptionist.getDateOfBirth());
            //If no receptionist was returned, validation is complete; otherwise it fails
            return returnedResult == null;
        }
        //For now, if the staff member is not a receptionist, return false - will change as system is extended
        return false;
    }
}
