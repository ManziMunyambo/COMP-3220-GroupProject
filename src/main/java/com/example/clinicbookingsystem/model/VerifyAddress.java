package com.example.clinicbookingsystem.model;

import com.example.clinicbookingsystem.Address;

/** Checks that an Address has every required field filled in. */
public class VerifyAddress {
    public boolean addressIsComplete(Address address){
        return address != null
                && isFilled(address.getStreetAddress())
                && isFilled(address.getCity())
                && isFilled(address.getPostalCode());
    }

    private boolean isFilled(String value){
        return value != null && !value.isBlank();
    }
}
