package com.example.clinicbookingsystem;

import com.example.clinicbookingsystem.model.Person;
import java.sql.SQLException;

/** Checks whether a person can be registered, using the database of the registration session it belongs to. */
public abstract class RegistrationValidator {
    //attributes
    protected final Registration registrationSession;

    //constructor
    protected RegistrationValidator(Registration registrationSession){
        this.registrationSession = registrationSession;
    }

    //methods
    public abstract boolean validateRegistration(Person person) throws SQLException;
}
