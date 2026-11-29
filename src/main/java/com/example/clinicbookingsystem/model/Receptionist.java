package com.example.clinicbookingsystem.model;

import java.time.LocalDate;

public class Receptionist extends StaffMember{
    private int deskId;

    //Constructor for Receptionist
    public Receptionist(String fullName, int id, String password, LocalDate dateOfBirth, String phoneNumber, String systemUsername, int deskId){
        super(fullName, dateOfBirth, phoneNumber, id, password, systemUsername);
        this.deskId = deskId;
    }

    public int getDeskId(){
        return deskId;
    }
}
