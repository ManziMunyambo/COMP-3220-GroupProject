package com.example.clinicbookingsystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Patient-specific data. Contact/address details live in the patient's AdditionalPatientInfoForm. */
public class Patient extends Person {
    //attributes
    private List<String> medicalRecords = new ArrayList<>();
    private List<Note> notes = new ArrayList<>();
    private AdditionalPatientInfoForm personalInfo;

    //Constructor
    public Patient(String fullName, LocalDate dateOfBirth, String phoneNumber, int id, String password, AdditionalPatientInfoForm personalInfo){
        super(fullName, dateOfBirth, phoneNumber, id, password);
        this.personalInfo = personalInfo;
    }

    //getters
    public List<String> getMedicalRecords(){
        return medicalRecords;
    }

    public List<Note> getNotesList(){
        return notes;
    }

    public AdditionalPatientInfoForm getPersonalInfo(){
        return personalInfo;
    }

    //add a medical record
    public void addMedicalRecord(String record){
        medicalRecords.add(record);
    }

    //add a note to the notes list
    public void addNote(Note note){
        notes.add(note);
    }

    //remove a note from the notes list
    public void removeNote(Note note){
        notes.remove(note);
    }

    //replace the patient's additional info form with an updated one
    public void updateAdditionalInfoForm(AdditionalPatientInfoForm form){
        this.personalInfo = form;
    }
}
