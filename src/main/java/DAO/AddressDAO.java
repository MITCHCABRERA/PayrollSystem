// In DAO/RoleDAO.java
package DAO;

import Components.Address_dto;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AddressDAO {

  
    public List<Address_dto> getAddress() throws SQLException {
        List<Address_dto> addresses = new ArrayList<>();
        String query = "SELECT address_id, employee_id, street, city, province, postal_code, country, description FROM address";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Address_dto address = new Address_dto();
                address.setAddressId(rs.getInt("address_id"));
                address.setEmployeeId(rs.getInt("employee_id"));
                address.setStreet(rs.getString("street"));
                address.setCity(rs.getString("city"));
                address.setProvince(rs.getString("province"));
                address.setPostalCode(rs.getString("postal_code"));
                address.setCountry(rs.getString("country"));
                addresses.add(address);
            }
        }
        return addresses;
    }

    
    public Address_dto getEmployeeId(String employeeId) throws SQLException {
        Address_dto address = null;
        String query = "SELECT address_id, employee_id, description FROM address WHERE employee = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    address = new Address_dto();
                    address.setAddressId(rs.getInt("address_id"));
                    address.setEmployeeId(rs.getInt("employee_id"));
                    
                }
            }
        }
        return address;
    }
    
    public int addAddress(Address_dto address) throws SQLException {
        String query = "INSERT INTO address (employee_id, street, city, province, postal_code, country, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
        int generatedId = -1; // Default to -1 to indicate failure

        try (Connection con = DBConnect.getConnection();
             // Pass Statement.RETURN_GENERATED_KEYS to get the auto-generated ID
            PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, address.getEmployeeId());
            pst.setString(2, address.getStreet());
            pst.setString(3, address.getCity());
            pst.setString(4, address.getProvince());
            pst.setString(5, address.getPostalCode());
            pst.setString(6, address.getCountry());
            

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1); // Retrieve the first (and usually only) generated key
                    }
                }
            }
        }
        return generatedId;
    }

    public boolean updateAddress(Address_dto address) throws SQLException {
        // IMPORTANT: Ensure these column names EXACTLY match your database table.
        // The WHERE clause is crucial for identifying the correct record to update.
        String query = "UPDATE address SET " +
                       "employee_id = ?, street = ?, city = ?, province = ?, postal_code = ?, country = ? " +
                       "WHERE address_id = ?"; // Crucial: identify by primary key

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            int i = 1; // Parameter index

            pst.setInt(i++, address.getEmployeeId());
            pst.setString(i++, address.getStreet());
            pst.setString(i++, address.getCity());
            pst.setString(i++, address.getProvince());
            pst.setString(i++, address.getPostalCode());
            pst.setString(i++, address.getCountry());

            // WHERE clause parameter: address_id
            pst.setInt(i++, address.getAddressId()); // This MUST be the last parameter

            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0; // Returns true if at least one row was updated
        }
    }
    public boolean deleteAddress(int addressId) throws SQLException {
        String query = "DELETE FROM address WHERE address_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, addressId);
            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;
        }
    }
    
    public Address_dto getAddressByEmployeeId(int employeeId) throws SQLException { // Changed return type and parameter type/name
    Address_dto address = null;
    // Make sure 'employee_id' matches your database column name
    String query = "SELECT address_id, employee_id, street, city, province, postal_code, country, description FROM address WHERE employee_id = ?"; // Corrected column name and added all columns

    try (Connection con = DBConnect.getConnection();
         PreparedStatement pst = con.prepareStatement(query)) {

        pst.setInt(1, employeeId); // Set int parameter

        try (ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                address = new Address_dto();
                address.setAddressId(rs.getInt("address_id"));
                address.setEmployeeId(rs.getInt("employee_id"));
                address.setStreet(rs.getString("street"));
                address.setCity(rs.getString("city"));
                address.setProvince(rs.getString("province"));
                address.setPostalCode(rs.getString("postal_code"));
                address.setCountry(rs.getString("country"));
                // If 'description' is in your database table and you want it in Address_dto
                // You might need to add a 'description' field and setter to Address_dto
                // address.setDescription(rs.getString("description"));
            }
        }
    }
    return address;
}
    
}