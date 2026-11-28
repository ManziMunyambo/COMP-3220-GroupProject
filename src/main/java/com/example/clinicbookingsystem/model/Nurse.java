package com.example.clinicbookingsystem.model;
import java.time.LocalDate;

public class Nurse extends StaffMember{

    //Constructor for Nurse
    public Nurse(String fullName, int id, String password, LocalDate dateOfBirth, String systemUsername){
        super(fullName, dateOfBirth, id, password, systemUsername);
    }

    //Confirm the patient's identity by comparing their current and latest information
    public boolean confirmIdent(PatientVerification verify){
        verify.verifyPatientIdentity(currentForm, newForm);
    }

    //Escort the patient to their assigned room
    public void escortPatient(Patient p, int roomNumber){
        System.out.println("Escorting " + p.getFullName() + " to room " + roomNumber);
    }
}
