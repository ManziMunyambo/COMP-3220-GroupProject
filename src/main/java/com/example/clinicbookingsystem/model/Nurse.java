package com.example.clinicbookingsystem.model;
import java.time.LocalDate;

public class Nurse extends StaffMember{

    //Constructor for Nurse
    public Nurse(String fullName, int id, String password, LocalDate dateOfBirth, String phoneNumber, String systemUsername){
        super(fullName, dateOfBirth, phoneNumber, id, password, systemUsername);
    }

    //Confirm the patient's identity by comparing their current and latest information
    public boolean confirmPatientIdentity(PatientVerification verify, AdditionalPatientInfoForm currentForm, AdditionalPatientInfoForm newForm){
        return verify.verifyPatientIdentity(currentForm, newForm);
    }
}
