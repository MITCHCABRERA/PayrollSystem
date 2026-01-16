package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException; 
import javax.swing.JOptionPane; 

public class DBConnect {

    
    private static final String DB_URL = "jdbc:mysql://localhost:3306/aoop_payrollsystem_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Password@123";

   
    private DBConnect() {
        // Prevent instantiation
    }

    
    public static Connection getConnection() throws SQLException {
        try {
           
            Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            System.out.println("Database connection established successfully.");
            return connection;

        } catch (SQLException e) {
            
            JOptionPane.showMessageDialog(
                null,
                "Failed to connect to the database.\n" +
                "Please check your database server and connection details.\n" +
                "Error: " + e.getMessage(),
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE
            );
            
            throw e; 
        }
    }

   
    public static void main(String[] args) {
        
        try (Connection con = DBConnect.getConnection()) {
            if (con != null) {
                JOptionPane.showMessageDialog(null, "Welcome to Motor PH! Database connected.");
                
            }
        } catch (SQLException e) {
            
            System.err.println("An SQL error occurred during main execution: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}