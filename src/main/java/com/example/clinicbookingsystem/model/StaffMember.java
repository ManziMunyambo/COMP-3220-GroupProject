package com.example.clinicbookingsystem.model;
import java.time.LocalDate;

public class StaffMember extends Person{
    //attributes
    private String systemUsername;

    //constructor
    public StaffMember(String fullName, LocalDate dateOfBirth, String phoneNumber, int id, String password, String systemUsername){
        super(fullName, dateOfBirth, phoneNumber, id, password);
        this.systemUsername = systemUsername;
    }

    //getters
    public String getSystemUsername(){return systemUsername;}
}
