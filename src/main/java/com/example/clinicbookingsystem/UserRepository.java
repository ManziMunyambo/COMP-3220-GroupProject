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

public abstract class UserRepository{
    //Store the connection to the db
    protected DatabaseConnection connection;

    //Constructor
    public UserRepository(DatabaseConnection connection){
        this.connection = connection;
    }

    //Getter method for the database connection
    public DatabaseConnection getConnection(){
        return connection;
    }

    //SelectUser finds the user from the particular table matching login credentials
    public abstract Person selectPerson(int id, String password) throws SQLException;
    //selectUserBeforeValidation checks whether a user exists in the database before an account is created for them
    public abstract Person selectPersonBeforeValidation(String fullName, LocalDate DateOfBirth) throws SQLException;
    //storePerson creates a new record for that person in the database
    public abstract int storePerson(Person person) throws SQLException;

    //generateUniqueID takes the table and particular id type for the object, checks the corresponding table for the largest id created, then returns the next integer
    public int generateUniqueID(String table) throws SQLException{
        Connection conn = null;
        PreparedStatement pstmt = null;
        int highestID;
        String findMax = "";
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //Define SQL statement based on the table passed
            if(table.equals("Receptionist")){
                findMax = """
                    SELECT MAX(Rid) FROM Receptionist
                    """; 
            }else if(table.equals("Patient")){
                findMax = """
                    SELECT MAX(Pid) FROM Patient
                    """; 
            }else if(table.equals("MedicalRecords")){
                findMax = """
                    SELECT MAX(Record_ID) FROM MedicalRecords
                    """; 
            }else if(table.equals("PatientNotes")){
                findMax = """
                    SELECT MAX(Record_ID) FROM PatientNotes
                    """; 
            }else if(table.equals("Nurse")){
                findMax = """
                    SELECT MAX(Nid) FROM Nurse
                    """; 
            }else if(table.equals("Doctor")){
                findMax = """
                    SELECT MAX(DID) FROM Doctor
                    """; 
            //If table is invalid, return -1 and print a message
            }else{
                System.out.println("Invalid table type chosen");
                return -1;
            }
            pstmt = conn.prepareStatement(findMax);
            //Execute query
            ResultSet rs = connection.executeQuery(pstmt);
            //Access the highest ID
            if(rs.next()){
                highestID = rs.getInt(1);
            //Set highestID to 0 if the table is empty
            }else{
                highestID = 0;
            }
            //Increment the highest id and return it
            highestID += 1;
            return highestID;
        }catch (SQLException e){
            System.out.println("Could not access the max id: "+e);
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

}
