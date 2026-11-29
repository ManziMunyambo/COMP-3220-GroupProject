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

public class ReceptionistRepository extends UserRepository{
    //Define constructor
    public ReceptionistRepository(DatabaseConnection connection){
        super(connection);
    }

    //selectPerson returns the receptionist entry based on the name and password provided
    public Person selectPerson(int RID, String password){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //Define SQL query for receptionist
            String receptionistSelect = """   
                SELECT * 
                FROM Receptionist R
                WHERE R.Rid = ?
                And R.Password = ?
                    """;
            //Add arguments into dynamic SQL statement
            pstmt = conn.prepareStatement(receptionistSelect);
            pstmt.setInt(1, RID);
            pstmt.setString(2, password);
            //Execute the command and store the result
            ResultSet rs = connection.executeQuery(pstmt);
            //If a row is selected, return it as a Receptionist object
            if(rs.next()){
                String full_Name_Returned = rs.getString("Full_Name");
                LocalDate birth_Date_Returned = LocalDate.parse(rs.getString("Date_Of_Birth"));
                String phone_Number_Returned = rs.getString("Phone_Number");
                String system_Username_Returned = rs.getString("System_Username");
                int desk_Returned = rs.getInt("Desk_ID");
                System.out.println("Receptionist found");
                Receptionist CreatedReceptionist = new Receptionist(full_Name_Returned, RID, password, birth_Date_Returned, phone_Number_Returned, system_Username_Returned, desk_Returned);
                return CreatedReceptionist;
            //If no row is selected, return null
            }else{
                System.out.println("No receptionists found with that id and password");
                return null;
            }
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
        //Return null if an error occurs
        return null;
    }


    //selectPersonBeforeValidation returns the receptionist entry based on the name and date of birth provided - used to validate new receptionists
    public Person selectPersonBeforeValidation(String fullName, LocalDate dateOfBirth){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //Define SQL query for receptionist
            String receptionistSelect = """   
                SELECT * 
                FROM Receptionist R
                WHERE R.Full_Name = ?
                And R.dateOfBirth = ?
                    """;
            //Add arguments into dynamic SQL statement
            pstmt = conn.prepareStatement(receptionistSelect);
            pstmt.setString(1, fullName);
            String passed_DOB = dateOfBirth.toString();
            pstmt.setString(2, passed_DOB);
            //Execute the command and store the result
            ResultSet rs = connection.executeQuery(pstmt);
            //If a row is selected, return it as a Receptionist object
            if(rs.next()){
                String full_Name_Returned = rs.getString("Full_Name");
                int RID = rs.getInt("Rid");
                String password = rs.getString("Password");
                LocalDate birth_Date_Returned = LocalDate.parse(rs.getString("Date_Of_Birth"));
                String phone_Number_Returned = rs.getString("Phone_Number");
                String system_Username_Returned = rs.getString("System_Username");
                int desk_Returned = rs.getInt("Desk_ID");
                System.out.println("Receptionist found");
                Receptionist CreatedReceptionist = new Receptionist(full_Name_Returned, RID, password, birth_Date_Returned, phone_Number_Returned, system_Username_Returned, desk_Returned);
                return CreatedReceptionist;
            //If no row is selected, return null
            }else{
                System.out.println("No receptionists found with that id and password");
                return null;
            }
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
        //Return null if an error occurs
        return null;
    }

    //createPerson adds a row to the Patient table with the provided information
    public int storePerson(Person r) throws SQLException{
        if(r instanceof Receptionist){
            Receptionist R = (Receptionist) r;
            Connection conn = null;
        PreparedStatement pstmt = null;
        try{
            //Connect to database
            conn = DriverManager.getConnection(connection.getConnectionString());
            //SQL query to add patient
            String addReceptionist = """
                    INSERT INTO Receptionist (Full_Name, Rid, Password, Date_Of_Birth, Phone_Number, System_Username, Desk_ID)
                    Values (?, ?, ?, ?, ?, ?, ?)
                    """;
            //Add arguments to dynamic SQL
            pstmt = conn.prepareStatement(addReceptionist);
            pstmt.setString(1, R.getFullName());
            //Generate a unique id to create for the receptionist
            pstmt.setInt(2, generateUniqueID("Receptionist"));
            pstmt.setString(3, R.getPassword());
            String passed_DOB = R.getDateOfBirth().toString();
            pstmt.setString(4, passed_DOB);
            pstmt.setString(5, R.getPhoneNumber());
            pstmt.setString(6, R.getSystemUsername());
            pstmt.setInt(7, R.getDeskId());
            //Execute SQL query and store the number of rows impacted
            connection.executeUpdate(pstmt);
        }catch(SQLException e){
            System.out.println("SQL Exception occurred:\n"+e);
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
        //Return -1 if an error occurred or the user is not a receptionist
        return -1;
    }
}
