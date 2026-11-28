package com.example.clinicbookingsystem.model;
import com.example.clinicbookingsystem.*;
import java.time.LocalDate;

public class StaffMember extends Person{
    //attributes
    protected String systemUsername;

    //constructor
    public StaffMember(String fullName, LocalDate dateOfBirth, int id, String password, String systemUsername){
        super(fullName, dateOfBirth, id, password);
        this.systemUsername = systemUsername;
    }

    //getters
    public String getSystemUsername(){return systemUsername;}
}
