package com.example.clinicbookingsystem.model;
import com.example.clinicbookingsystem.*;

public class PatientVerification{
    //constructor
    public PatientVerification(){}

    //methods
    public boolean verifyPatientIdentity(AdditionalPatientInfoForm currentForm, AdditionalPatientInfoForm newForm){
        //if one form is empty, then the Patient's identity cannot be verified
        if(currentForm == null || newForm == null){
            return false;
        }

        /* compare the attributes of currentForm and newForm and see if they match. If match, true. If not, false */
        boolean sameHealthInsurance = currentForm.getHealthInsurance() == newForm.getHealthInsurance();
        boolean sameFamilyDoctor = normalizeText(currentForm.getFamilyDoctor()).equals(normalizeText(newForm.getFamilyDoctor()));
        boolean sameEmail = normalizeText(currentForm.getEmail()).equals(normalizeText(newForm.getEmail()));
        boolean sameAddress = isSameAddress(currentForm.getAddress(), newForm.getAddress());

        return sameHealthInsurance && sameFamilyDoctor && sameEmail && sameAddress;
    }

    //helper method that normalizes text for comparing strings
    private String normalizeText(String text){
        if(text == null){
            return "";
        }
        else{
            return text.trim().toLowerCase();
        }
    }

    //helper method to compare Address objects
    private boolean isSameAddress(Address currentAddress, Address newAddress){
        if(currentAddress == null || newAddress == null){
            return false;
        }

        boolean sameStreet = normalizeText(currentAddress.getStreetAddress()).equals(normalizeText(newAddress.getStreetAddress()));
        boolean sameCity = normalizeText(currentAddress.getCity()).equals(normalizeText(newAddress.getCity()));
        boolean samePostalCode = normalizeText(currentAddress.getPostalCode()).equals(normalizeText(newAddress.getPostalCode()));

        return sameStreet && sameCity && samePostalCode;
    }
}
