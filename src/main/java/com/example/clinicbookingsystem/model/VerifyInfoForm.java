package com.example.clinicbookingsystem.model;

/** Checks that an AdditionalPatientInfoForm has every required field filled in. */
public class VerifyInfoForm {
    private final VerifyAddress addressVerifier = new VerifyAddress();

    //Address and email are required (NOT NULL in the Patient table); family doctor and health insurance are optional
    public boolean formIsComplete(AdditionalPatientInfoForm form){
        return form != null
                && addressVerifier.addressIsComplete(form.getAddress())
                && form.getEmail() != null
                && !form.getEmail().isBlank();
    }
}
