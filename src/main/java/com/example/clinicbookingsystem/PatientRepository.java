package com.example.clinicbookingsystem;

//Import JDBC packages
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

//Import date time
import java.time.LocalDate;
import com.example.clinicbookingsystem.model.Patient;
import com.example.clinicbookingsystem.model.Person;
import com.example.clinicbookingsystem.model.Receptionist;
import com.example.clinicbookingsystem.Address;
import com.example.clinicbookingsystem.model.Note;
import com.example.clinicbookingsystem.model.AdditionalPatientInfoForm;

//Import lists
import java.util.List;
import java.util.ArrayList;

public class PatientRepository extends UserRepository{
    //Define constructor
    public PatientRepository(DatabaseConnection connection){
        super(connection);
    }

    //createPerson adds a row to the Patient table with the provided information
    public int storePerson(Person p){
        //Check that the person passed is a patient
        if(p instanceof Patient){
            Patient P = (Patient) p;
            Connection conn = null;
            PreparedStatement pstmt = null;
            try{
                //Connect to database
                conn = DriverManager.getConnection(connection.getConnectionString());
                //SQL query to add patient
                String addPatient = """
                        INSERT INTO Patient (Full_Name, Pid, Password, Date_Of_Birth, Phone_Number, Street_Address, City, Postal_Code, Email, Family_Doctor, Health_Insurance)
                        Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                        """;
                //Add arguments to dynamic SQL
                pstmt = conn.prepareStatement(addPatient);
                pstmt.setString(1, P.getFullName());
                //Generate a unique integer ID for the patient
                int pid = generateUniqueID("Patient");
                pstmt.setInt(2, pid);
                pstmt.setString(3, P.getPassword());
                String birthDate = P.getDateOfBirth().toString();
                pstmt.setString(4, birthDate);
                pstmt.setString(5, P.getPhoneNumber());
                pstmt.setString(8, P.getPersonalInfo().getAddress().getStreetAddress());
                pstmt.setString(9, P.getPersonalInfo().getAddress().getCity());
                pstmt.setString(10, P.getPersonalInfo().getAddress().getPostalCode());
                pstmt.setString(11, P.getPersonalInfo().getEmail());
                pstmt.setString(12, P.getPersonalInfo().getFamilyDoctor());
                pstmt.setInt(13, P.getPersonalInfo().getHealthInsurance());
                //Execute SQL query and store the number of rows impacted
                connection.executeUpdate(pstmt);
                //Add medical notes to the MedicalRecord table
                createMedicalRecord(P.getMedicalRecords(), pid);
                //Add the notes to the PatientNote table
                createPatientNote(P.getNotesList(), pid);
            }catch(SQLException e){
                System.out.println("SQL Exception occurred: \n"+e);
            }finally{
                //Close statement and connection 
                if(pstmt != null){
                    try{
                        pstmt.close();
                    }catch(SQLException e){
                        System.out.println("Could not close statement:\n"+e);
                    }
                }
                if(conn != null){
                    try{
                        conn.close();
                    }catch(SQLException e){
                        System.out.println("Could not close connection:\n"+e);
                    }
                }
            }
        }
        //Return -1 if an error occurred or the person was not a Patient
        return -1;
    }
    
    //createMedicalRecord creates a table row in MedicalRecord for each note passed - should only be used once per medical note
    public int createMedicalRecord(List<String> medicalRecords, int pid) throws SQLException{
        Connection conn = null;
        PreparedStatement pstmt = null;
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //Define the SQL command
            String addMedicalRecord = """
                    INSERT INTO MedicalRecords(Pid, Record_ID, Note)
                    Values (?, ?, ?)
                    """;
            pstmt = conn.prepareStatement(addMedicalRecord);
            //Generate a unique id and then reference it rather than making lots of queries
            int nextRecordID = generateUniqueID("MedicalRecords");
            //Iterate through the medical records
            for(String medicalRecord : medicalRecords){
                //Set the parameters for the SQL statement
                pstmt.setInt(1, pid);
                pstmt.setInt(2, nextRecordID);
                pstmt.setString(3, medicalRecord);
                //Execute the query
                connection.executeUpdate(pstmt);
                //Increment nextRecordID
                nextRecordID = nextRecordID +1;
            }
            //Return 0 if successful
            return 0;
        }catch (SQLException e){
            System.out.println("Could not add all medical records: "+e);
        }finally{
            //Close statement and connection 
            if(pstmt != null){
                try{
                    pstmt.close();
                }catch(SQLException e){
                    System.out.println("Could not close statement:\n"+e);
                }
            }
            if(conn != null){
                try{
                    conn.close();
                }catch(SQLException e){
                    System.out.println("Could not close connection:\n"+e);
                }
            }
        }
        //Return -1 if an error occurred
        return -1;
    } 
    
    //getMedicalRecords returns all medical nots stored for a particular patient
    public List<String> getMedicalRecords(int pid) throws SQLException{
        Connection conn = null;
        PreparedStatement pstmt = null;
        //Define list 
        List<String> medicalRecords = new ArrayList<String>();
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //Define SQL statement
            String findRecords = """
                    SELECT * FROM MedicalRecords WHERE Pid = ?
                    """; 
            pstmt = conn.prepareStatement(findRecords);
            pstmt.setInt(1, pid);
            //Loop through returned values and add them to the list
            ResultSet rs = connection.executeQuery(pstmt);
            while(rs.next()){
                String medicalNote = rs.getString("Note");
                medicalRecords.add(medicalNote);
            }
            //Return the medicalRecords 
            return medicalRecords;
        }catch (SQLException e){
            System.out.println("Could not access all medical records: "+e);
        }finally{
            //Close statement and connection 
            if(pstmt != null){
                try{
                    pstmt.close();
                }catch(SQLException e){
                    System.out.println("Could not close statement:\n"+e);
                }
            }
            if(conn != null){
                try{
                    conn.close();
                }catch(SQLException e){
                    System.out.println("Could not close connection:\n"+e);
                }
            }
        }
        //Return null if an error occurred
        return null;
    }

//createPatientNote creates a table row in PatientNote for each note passed - should only be used once per note
public int createPatientNote(List<Note> Notes, int pid) throws SQLException{
    Connection conn = null;
    PreparedStatement pstmt = null;
    try{
        //Connect to database
        conn = DriverManager.getConnection(connection.getConnectionString());
        //Define the SQL command
        String addMedicalRecord = """
                INSERT INTO PatientNotes(Pid, Note_ID, Note)
                Values (?, ?, ?)
                """;
        pstmt = conn.prepareStatement(addMedicalRecord);
        //Generate a unique id and then reference it rather than making lots of queries
        int nextRecordID = generateUniqueID("PatientNote");
        //Iterate through the notes
        for(Note Note : Notes){
            //Set the parameters for the SQL statement
            pstmt.setInt(1, pid);
            pstmt.setInt(2, nextRecordID);
            pstmt.setString(3, Note.getContent());
            //Execute the query
            connection.executeUpdate(pstmt);
            //Increment nextRecordID
            nextRecordID = nextRecordID +1;
        }
        //Return 0 if successful
        return 0;
    }catch (SQLException e){
        System.out.println("Could not add all notes: "+e);
    }finally{
        //Close statement and connection 
        if(pstmt != null){
            try{
                pstmt.close();
            }catch(SQLException e){
                System.out.println("Could not close statement:\n"+e);
            }
        }
        if(conn != null){
            try{
                conn.close();
            }catch(SQLException e){
                System.out.println("Could not close connection:\n"+e);
            }
        }
    }
    //Return -1 if an error occurred
    return -1;
} 

//getPatientNotes returns all notes stored for a particular patient
public List<Note> getPatientNotes(int pid) throws SQLException{
    Connection conn = null;
    PreparedStatement pstmt = null;
    //Define list 
    List<Note> patientNotes = new ArrayList<Note>();
    try{
        //Connect to database
        conn = DriverManager.getConnection(connection.getConnectionString());
        //Define SQL statement
        String findRecords = """
                SELECT * FROM PatientNote WHERE Pid = ?
                """; 
        pstmt = conn.prepareStatement(findRecords);
        pstmt.setInt(1, pid);
        //Loop through returned values and add them to the list
        ResultSet rs = connection.executeQuery(pstmt);
        while(rs.next()){
            String noteContent = rs.getString("Note");
            Note newNote = new Note(noteContent);
            patientNotes.add(newNote);
        }
        //Return the medicalRecords 
        return patientNotes;
    }catch (SQLException e){
        System.out.println("Could not access all notes: "+e);
    }finally{
        //Close statement and connection 
        if(pstmt != null){
            try{
                pstmt.close();
            }catch(SQLException e){
                System.out.println("Could not close statement:\n"+e);
            }
        }
        if(conn != null){
            try{
                conn.close();
            }catch(SQLException e){
                System.out.println("Could not close connection:\n"+e);
            }
        }
    }
    //Return null if an error occurred
    return null;
}

   //selectPerson returns the patient entry based on the name and password provided
   public Person selectPerson(int id, String password){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //Define SQL query for receptionist
            String patientSelect = """   
                SELECT * 
                FROM Patient P
                WHERE P.Pid = ?
                AND P.Password = ?
                    """;
            //Add arguments into dynamic SQL statement
            pstmt = conn.prepareStatement(patientSelect);
            pstmt.setInt(1, id);
            pstmt.setString(2, password);
            //Execute the command and store the result
            ResultSet rs = connection.executeQuery(pstmt);
            //If a row is selected, return it as a Receptionist object
            if(rs.next()){
                String full_Name_Returned = rs.getString("Full_Name");
                LocalDate birth_Date_Returned = LocalDate.parse(rs.getString("Date_Of_Birth"));
                String street_Address_Returned = rs.getString("Street_Address");
                String city_Returned = rs.getString("City");
                String postal_Code_Returned = rs.getString("Postal_Code");
                Address address_Returned = new Address(street_Address_Returned, city_Returned, postal_Code_Returned);
                String phone_Number_Returned = rs.getString("Phone_Number");
                String email_Returned = rs.getString("Email");
                String family_Doctor_Returned = rs.getString("Family_Doctor");
                int health_Insurance_Returned = rs.getInt("Health_Insurance");
                //Access the medical records
                List <String> medical_Records_Returned = getMedicalRecords(id);
                //Access the patient notes
                List<Note> patient_Notes_Returned = getPatientNotes(id);
                //Create the PatientInfoForm
                AdditionalPatientInfoForm info_Form_Returned = new AdditionalPatientInfoForm(address_Returned, family_Doctor_Returned, health_Insurance_Returned, email_Returned);
                System.out.println("Patient found");
                Patient CreatedPatient = new Patient(full_Name_Returned, birth_Date_Returned, phone_Number_Returned, id, password, info_Form_Returned);
                //Add the medical records to the Patient
                for(String medicalRecord: medical_Records_Returned){
                    CreatedPatient.addMedicalRecord(medicalRecord);
                }
                //Add the notes to the Patient
                for(Note note: patient_Notes_Returned){
                    CreatedPatient.addNote(note);
                }
                return CreatedPatient;
            //If no row is selected, return null
            }else{
                System.out.println("No patients found with that id and password");
                return null;
            }
        }catch(SQLException e){
            System.out.println("SQL error occured: "+e);
        }finally{
            //Close statement and connection 
            if(pstmt != null){
                try{
                    pstmt.close();
                }catch(SQLException e){
                    System.out.println("Could not close statement:\n"+e);
                }
            }
            if(conn != null){
                try{
                    conn.close();
                }catch(SQLException e){
                    System.out.println("Could not close connection:\n"+e);
                }
            }
        }
        //Return null if an error occurs
        return null;
    }

    //selectPatientValidate returns the patient entry based on the name, address, and date of birth provided, used for validation because the pid has not been assigned
    public Person selectPersonBeforeValidation(String fullName, LocalDate dateOfBirth){
    Connection conn = null;
    PreparedStatement pstmt = null;
    try{
        //Connect to database
        conn = DriverManager.getConnection(connection.getConnectionString());
        //Define SQL query for receptionist
        String patientSelect = """   
            SELECT * 
            FROM Patient P
            WHERE P.Full_Name = ?
            AND P.Date_Of_Birth = ?
                """;
        //Add arguments into dynamic SQL statement
        pstmt = conn.prepareStatement(patientSelect);
        pstmt.setString(1, fullName);
        String passed_DOB = dateOfBirth.toString();
        pstmt.setString(2, passed_DOB);
        //Execute the command and store the result
        ResultSet rs = connection.executeQuery(pstmt);
        //If a row is selected, return it as a Receptionist object
        if(rs.next()){
            String full_Name_Returned = rs.getString("Full_Name");
            int id = rs.getInt("Pid");
            LocalDate birth_Date_Returned = LocalDate.parse(rs.getString("Date_Of_Birth"));
            String password = rs.getString("Password");
            String street_Address_Returned = rs.getString("Street_Address");
            String city_Returned = rs.getString("City");
            String postal_Code_Returned = rs.getString("Postal_Code");
            Address address_Returned = new Address(street_Address_Returned, city_Returned, postal_Code_Returned);
            String phone_Number_Returned = rs.getString("Phone_Number");
            String email_Returned = rs.getString("Email");
            String family_Doctor_Returned = rs.getString("Family_Doctor");
            int health_Insurance_Returned = rs.getInt("Health_Insurance");
            //Access the medical records
            List <String> medical_Records_Returned = getMedicalRecords(id);
            //Access the patient notes
            List<Note> patient_Notes_Returned = getPatientNotes(id);
            //Create the PatientInfoForm
            AdditionalPatientInfoForm info_Form_Returned = new AdditionalPatientInfoForm(address_Returned, family_Doctor_Returned, health_Insurance_Returned, email_Returned);
            System.out.println("Patient found");
            Patient CreatedPatient = new Patient(full_Name_Returned, birth_Date_Returned, phone_Number_Returned, id, password, info_Form_Returned);            
            //Add medical records for the patient
            for(String medicalRecord: medical_Records_Returned){
                CreatedPatient.addMedicalRecord(medicalRecord);
            }
            //Add the notes to the Patient
            for(Note note: patient_Notes_Returned){
                CreatedPatient.addNote(note);
            }
            return CreatedPatient;
        //If no row is selected, return null
        }else{
            System.out.println("No patients found with that id and password");
            return null;
        }
    }catch(SQLException e){
        System.out.println("SQL error occured: "+e);
    }finally{
        //Close statement and connection 
        if(pstmt != null){
            try{
                pstmt.close();
            }catch(SQLException e){
                System.out.println("Could not close statement:\n"+e);
            }
        }
        if(conn != null){
            try{
                conn.close();
            }catch(SQLException e){
                System.out.println("Could not close connection:\n"+e);
            }
        }
    }
    //Return null if an error occurs
    return null;
    }
}
