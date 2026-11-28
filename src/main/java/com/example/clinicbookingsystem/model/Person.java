package com.example.clinicbookingsystem.model;
import java.time.LocalDate;
import java.time.Period;

// this is the Shared account and profile data - Patient and StaffMember are types of Person.
public abstract class Person {
    private final String fullName;
    private final LocalDate dateOfBirth;
    private final String phoneNumber;
    private final int id;
    private final String password;

    protected Person(String fullName, LocalDate dateOfBirth, String phoneNumber, int id, String password) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    // Calculate age from the birth date so it does not become stale over time.
    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
