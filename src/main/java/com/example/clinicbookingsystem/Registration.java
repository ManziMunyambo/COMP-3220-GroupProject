package com.example.clinicbookingsystem;
import java.sql.SQLException;
import javafx.scene.control.TextInputControl;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

import com.example.clinicbookingsystem.model.Person;

public abstract class Registration {
    //attributes
    protected UserRepository repository;
    protected static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM-dd-uuuu").withResolverStyle(ResolverStyle.STRICT);

    //constructor
    protected Registration(UserRepository repository){
        this.repository = repository;
    }

    //getters
    public UserRepository getRepository(){return repository;}
    public DateTimeFormatter getDateFormatter(){return DATE_FORMATTER;}

    //methods
    /*
     * Reads the person's info from the UI, validates it, stores it in the database,
     * and returns the stored person with the id the database assigned to it.
     * Throws IllegalArgumentException with a user-facing message if the info is invalid or a duplicate.
     */
    public abstract Person register() throws SQLException;

    //helper method that returns the trimmed text of a field, or an empty string if it is null
    protected static String textOf(TextInputControl field){
        String text = field.getText();
        return text == null ? "" : text.trim();
    }
}
