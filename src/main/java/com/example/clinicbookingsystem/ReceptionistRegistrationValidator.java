package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Person;
import com.example.clinicbookingsystem.model.Receptionist;
import com.example.clinicbookingsystem.ReceptionistRegistration;
import java.sql.SQLException;

public class ReceptionistRegistrationValidator extends RegistrationValidator {
    //constructor
    public ReceptionistRegistrationValidator(Registration registrationSession){
        super(registrationSession);
    }

    @Override
    public boolean validateRegistration(Person person) throws SQLException{
        try{
            //Check whether the receptionist already exists in the system based on name and birth date
            if(person instanceof Receptionist receptionist){
                //Use polymorphism on the registration session
                StaffRegistration registration = (StaffRegistration) registrationSession;
                Person returnedResult = registration.getRepository().selectPersonBeforeValidation(
                        receptionist.getFullName(), receptionist.getDateOfBirth());
                //If no receptionist was returned, validation is complete; otherwise it fails
                return returnedResult == null;
            }
            //For now, if the staff member is not a receptionist, return false - will change as system is extended
            return false;
        }catch(SQLException e){
            System.out.println("An error occurred while querying the database: "+e);
            return false;
        }
    }
}
