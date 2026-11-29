package com.example.clinicbookingsystem.model;

import com.example.clinicbookingsystem.Address;

/** Holds the patient's additional personal details collected at registration. */
public class AdditionalPatientInfoForm {
    //attributes
    private Address address;
    private String familyDoctor;
    private int healthInsurance;
    private String email;

    //constructor
    public AdditionalPatientInfoForm(Address address, String familyDoctor, int healthInsurance, String email){
        this.address = address;
        this.familyDoctor = familyDoctor;
        this.healthInsurance = healthInsurance;
        this.email = email;
    }

    //getters
    public Address getAddress(){return address;}
    public String getFamilyDoctor(){return familyDoctor;}
    public int getHealthInsurance(){return healthInsurance;}
    public String getEmail(){return email;}
}
