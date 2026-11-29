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
import com.example.clinicbookingsystem.model.Receptionist;
import com.example.clinicbookingsystem.Address;

//Import lists
import java.util.List;
import java.util.ArrayList;

public class DatabaseConnection {
    //Constants for connection to SQLite
    private static String connectionString;
    //INCLUDE database name
    private static String databaseLocation; 

    //Constructor to pass connection strings to the Database
    public DatabaseConnection(String dbLocation){
        this.databaseLocation = dbLocation;
        this.connectionString = "jdbc:sqlite:"+databaseLocation;
    }

    //Getter methods for connectionString and databaseLocation
    public String getConnectionString(){
        return connectionString;
    }

    public String getDatabaseLocation(){
        return databaseLocation;
    }

    //initializeDatabase creates the database and tables if they do not already exist
    public static void initializeDatabase(){
        Connection conn = null;
        Statement stmt = null;
        try{
            //Connect to the database, or create it if it doesn't already exist
            conn = DriverManager.getConnection(connectionString);
            //Define SQL command for creating tables
            String tableCreation = """
                CREATE TABLE IF NOT EXISTS Patient(
                    Full_Name TEXT NOT NULL,
                    Pid INTEGER NOT NULL PRIMARY KEY,
                    Password TEXT NOT NULL,
                    Date_Of_Birth TEXT NOT NULL,
                    Phone_Number TEXT NOT NULL,
                    Street_Address TEXT,
                    City TEXT,
                    Postal_Code TEXT,
                    Email TEXT,
                    Family_Doctor TEXT,
                    Health_Insurance INTEGER
                );
                CREATE TABLE IF NOT EXISTS MedicalRecords(
                    Pid INTEGER NOT NULL,
                    Record_ID INTEGER NOT NULL PRIMARY KEY,
                    Note TEXT,
                    FOREIGN KEY (Pid) REFERENCES Patient(Pid)
                );

                CREATE TABLE IF NOT EXISTS PatientNote(
                    Pid INTEGER NOT NULL,
                    Note_ID INTEGER NOT NULL PRIMARY KEY,
                    Note TEXT,
                    FOREIGN KEY (Pid) REFERENCES Patient(Pid)
                );

                CREATE TABLE IF NOT EXISTS Receptionist(
                    Full_Name TEXT NOT NULL,
                    Rid INTEGER PRIMARY KEY,
                    Password TEXT NOT NULL,
                    Date_Of_Birth TEXT NOT NULL,
                    Phone_Number TEXT NOT NULL,
                    System_Username TEXT NOT NULL,
                    Desk_ID INTEGER
                    
                );
                CREATE TABLE IF NOT EXISTS Nurse(
                    Full_Name TEXT NOT NULL,
                    Nid INTEGER PRIMARY KEY,
                    Date_Of_Birth TEXT NOT NULL,
                    Phone_Number TEXT NOT NULL,
                    Password TEXT NOT NULL,
                    System_Username TEXT NOT NULL
                );
                CREATE TABLE IF NOT EXISTS Doctor(
                    Did INTEGER PRIMARY KEY,
                    Full_Name TEXT NOT NULL,
                    Password TEXT NOT NULL,
                    Specialty TEXT,
                    Days_Available TEXT,
                    Medical_License INTEGER NOT NULL,
                    Phone_Number INTEGER NOT NULL,
                    Date_Of_Birth TEXT NOT NULL,
                    System_Username TEXT NOT NULL
                );
                CREATE TABLE IF NOT EXISTS Appointment(
                    Start_Time TEXT NOT NULL,
                    End_Time TEXT NOT NULL,
                    Did INTEGER NOT NULL,
                    Pid INTEGER NOT NULL,
                    Status TEXT,
                    PRIMARY KEY(Start_Time, End_Time, Did),
                    FOREIGN KEY (Did) REFERENCES Doctor(Did),
                    FOREIGN KEY (Pid) REFERENCES Patient(Pid)
                );
                CREATE TABLE IF NOT EXISTS RoomAssignment(
                    Room_Number INTEGER NOT NULL,
                    Start_Time TEXT NOT NULL,
                    End_Time TEXT NOT NULL,
                    DID INTEGER NOT NULL,
                    PRIMARY KEY (Room_Number, Start_Time, End_Time, DID),
                    FOREIGN KEY (DID) REFERENCES Doctor(Did)
                );
                    """;
            //Execute SQL query and store the exit code
            stmt = conn.createStatement();
            int createTableCode = stmt.executeUpdate(tableCreation);
            if(createTableCode == 0){
                System.out.println("Tables successfully created");
            }else{
                System.out.println("Tables could not be created");
            }
        }catch(SQLException e){
            System.out.println("Could not create tables:\n"+e);
        }finally{
            //Close statement and connection 
            if(stmt != null){
                try{
                    stmt.close();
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

    //executeQuery method takes a prepared statement, executes it on the database, and returns the Result set
    public ResultSet executeQuery(PreparedStatement pstmt){
        try{        
            ResultSet rs = pstmt.executeQuery();
            return rs;
        }catch(SQLException e){
            System.out.println("Could not perform query: "+e);
            return null;
        }

    }

    //executeUpdate method takes a prepare statement and executes it on the database
    public void executeUpdate(PreparedStatement pstmt){
        try{        
            pstmt.executeUpdate();
        }catch(SQLException e){
            System.out.println("Could not perform update: "+e);
        }
    }
}
