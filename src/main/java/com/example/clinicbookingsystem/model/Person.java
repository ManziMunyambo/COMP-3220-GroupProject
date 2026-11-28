package com.example.clinicbookingsystem.model;
import java.time.LocalDate;
import com.example.clinicbookingsystem.*;

// this is the Shared account and profile data - Patient and Receptionist are types of Person.
public abstract class Person {
    protected final String fullName;
    protected LocalDate dateOfBirth;
    protected final int id;
    protected final String password;

    protected Person(String fullName, LocalDate dateOfBirth, int id, String password) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.id = id;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public int getID() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }

    // Calculate age from the birth date so it does not become stale over time.
    public int getAge() {
        return Period.between(getDateOfBirth(), LocalDate.now()).getYears();
    }
}