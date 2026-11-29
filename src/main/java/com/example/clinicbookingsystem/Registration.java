package com.example.clinicbookingsystem;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

import com.example.clinicbookingsystem.model.Person;

public abstract class Registration {
    //attributes
    protected UserRepository repository;
    protected static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM-dd-uuuu").withResolverStyle(ResolverStyle.STRICT);

    //getters
    public UserRepository getRepository(){return repository;}
    public DateTimeFormatter getDateFormatter(){return DATE_FORMATTER;}

    //methods
    public abstract Person register();
}
