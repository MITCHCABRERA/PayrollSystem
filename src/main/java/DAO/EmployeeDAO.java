// Package: DAO
package DAO;

import Components.Employee_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date; // For java.sql.Date conversions
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    
    

    public int getTotalEmployees() throws SQLException {
        int total = 0;
        // Assuming your main employee table is named 'Employee'
        String query = "SELECT COUNT(*) FROM Employee"; // Consistent with your SQL schema

        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                total = rs.getInt(1); // Get the count from the first column
            }
        }
        return total;
    }

   public int addEmployee(Employee_dto employee) throws SQLException {
        String query = "INSERT INTO Employee (" +
                       "last_name, first_name, birthdate, gender, civil_status, " +
                       "phone_number, email, philhealth, pag_ibig, " +
                       "tin, sss, password, " +
                       "role_id, address_id, employee_status_id" +
                       ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  ?, ?, ?, ?)";

        int generatedId = -1;

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            int i = 1;

            pst.setString(i++, employee.getLastName());
            pst.setString(i++, employee.getFirstName());
            //pst.setString(i++, employee.getMiddleName());

            if (employee.getBirthdate() != null) {
                pst.setDate(i++, Date.valueOf(employee.getBirthdate()));
            } else {
                pst.setNull(i++, java.sql.Types.DATE);
            }

            pst.setString(i++, employee.getGender());
            pst.setString(i++, employee.getCivilStatus());
            pst.setString(i++, employee.getPhoneNumber());
            pst.setString(i++, employee.getEmail());
            //pst.setString(i++, employee.getEmployeeCode());
            pst.setString(i++, employee.getUniquePhilhealth());
            pst.setString(i++, employee.getUniquePagibig());
            pst.setString(i++, employee.getUniqueTin());
            pst.setString(i++, employee.getUniqueSss());

            pst.setString(i++, employee.getPasswordHash());
            //pst.setString(i++, employee.getDesignation());

            pst.setInt(i++, employee.getRoleId());
            pst.setInt(i++, employee.getAddressId());
            pst.setInt(i++, employee.getEmployeeStatusId());

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }
        }
        return generatedId;
    }

    public boolean updateEmployee(Employee_dto employee) throws SQLException {
        String query = "UPDATE Employee SET " +
                       "last_name = ?, first_name = ?, birthdate = ?, civil_status = ?, role_id = ?, " +
                       "address_id = ?, phone_number = ?, sss = ?, philhealth = ?, pag_ibig = ?, tin = ?, " +
                       "gender = ?, employee_status_id = ?, bank_detail_id = ?, " +
                       "password = ?, email = ? " +
                       "WHERE employee_id = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            int i = 1;

            pst.setString(i++, employee.getLastName());
            pst.setString(i++, employee.getFirstName());
            //pst.setString(i++, employee.getMiddleName());

            if (employee.getBirthdate() != null) {
                pst.setDate(i++, Date.valueOf(employee.getBirthdate()));
            } else {
                pst.setNull(i++, java.sql.Types.DATE);
            }

            pst.setString(i++, employee.getCivilStatus());

            pst.setInt(i++, employee.getRoleId());
            pst.setInt(i++, employee.getAddressId());

            pst.setString(i++, employee.getPhoneNumber());
            pst.setString(i++, employee.getUniqueSss());
            pst.setString(i++, employee.getUniquePhilhealth());
            pst.setString(i++, employee.getUniquePagibig());
            pst.setString(i++, employee.getUniqueTin());

            pst.setString(i++, employee.getGender());
            pst.setInt(i++, employee.getEmployeeStatusId());

            pst.setInt(i++, 0); // Placeholder for bank_detail_id.

            pst.setString(i++, employee.getPasswordHash());
            pst.setString(i++, employee.getEmail());

            pst.setInt(i++, employee.getEmployeeId());

            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public Employee_dto getEmployeeById(int employeeId) throws SQLException {
        Employee_dto employee = null;
        String query = "SELECT " +
                       "employee_id, last_name, first_name, birthdate, gender, civil_status, " +
                       "phone_number, email, philhealth, pag_ibig, " +
                       "tin, sss, password," +
                       "role_id, address_id, employee_status_id " +
                       "FROM Employee WHERE employee_id = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, employeeId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    employee = new Employee_dto();
                    employee.setEmployeeId(rs.getInt("employee_id"));
                    employee.setLastName(rs.getString("last_name"));
                    employee.setFirstName(rs.getString("first_name"));
                    //employee.setMiddleName(rs.getString("middle_name"));

                    Date sqlBirthdate = rs.getDate("birthdate");
                    if (sqlBirthdate != null) {
                        employee.setBirthdate(sqlBirthdate.toLocalDate());
                    }

                    employee.setGender(rs.getString("gender"));
                    employee.setCivilStatus(rs.getString("civil_status"));
                    employee.setPhoneNumber(rs.getString("phone_number"));
                    employee.setEmail(rs.getString("email"));
                    //employee.setEmployeeCode(rs.getString("employee_code"));
                    employee.setUniquePhilhealth(rs.getString("philhealth"));
                    employee.setUniquePagibig(rs.getString("pag_ibig"));
                    employee.setUniqueTin(rs.getString("tin"));
                    employee.setUniqueSss(rs.getString("sss"));

                   
                    employee.setPasswordHash(rs.getString("password"));
                    //employee.setDesignation(rs.getString("designation"));

                    employee.setRoleId(rs.getInt("role_id"));
                    employee.setAddressId(rs.getInt("address_id"));
                    employee.setEmployeeStatusId(rs.getInt("employee_status_id"));
                }
            }
        }
        return employee;
    }
    
    public boolean deleteEmployee(int employeeId) throws SQLException {
        String query = "DELETE FROM Employee WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;
        }
    }
    
    public List<Employee_dto> getAllEmployees() throws SQLException {
        List<Employee_dto> employees = new ArrayList<>();
        String query = "SELECT " +
                       "employee_id, last_name, first_name, birthdate, gender, civil_status, " +
                       "phone_number, email, philhealth, pag_ibig, " +
                       "tin, sss, password, " +
                       "role_id, address_id, employee_status_id " +
                       "FROM Employee"; // Select all columns from the Employee table

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Employee_dto employee = new Employee_dto();
                employee.setEmployeeId(rs.getInt("employee_id"));
                employee.setLastName(rs.getString("last_name"));
                employee.setFirstName(rs.getString("first_name"));
               

                Date sqlBirthdate = rs.getDate("birthdate");
                if (sqlBirthdate != null) {
                    employee.setBirthdate(sqlBirthdate.toLocalDate());
                }

                employee.setGender(rs.getString("gender"));
                employee.setCivilStatus(rs.getString("civil_status"));
                employee.setPhoneNumber(rs.getString("phone_number"));
                employee.setEmail(rs.getString("email"));
                
                employee.setUniquePhilhealth(rs.getString("philhealth"));
                employee.setUniquePagibig(rs.getString("pag_ibig"));
                employee.setUniqueTin(rs.getString("tin"));
                employee.setUniqueSss(rs.getString("sss"));

                
                employee.setPasswordHash(rs.getString("password")); // Be cautious with displaying password hashes directly
                employee.setRoleId(rs.getInt("role_id"));
                employee.setAddressId(rs.getInt("address_id"));
                employee.setEmployeeStatusId(rs.getInt("employee_status_id"));

                employees.add(employee);
            }
        }
        return employees;
    }
    
    
    public Employee_dto getEmployeeById1(int employeeId) throws SQLException {
        String query = "SELECT employee_id, first_name, last_name FROM Employee WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    // Only populating essential fields for this context
                    Employee_dto employee = new Employee_dto();
                    employee.setEmployeeId(rs.getInt("employee_id"));
                    employee.setFirstName(rs.getString("first_name"));
                    employee.setLastName(rs.getString("last_name"));
                    // You might want to populate more fields if needed elsewhere
                    return employee;
                }
            }
        }
        return null; // Return null or throw an exception if not found
    }
    
    public String getEmployeeFullName(int employeeId) throws SQLException {
        String fullName = null;
        String query = "SELECT first_name, last_name FROM Employee WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    fullName = rs.getString("first_name") + " " + rs.getString("last_name");
                }
            }
        }
        return fullName;
    }

    public double getHourlyRateForEmployee(int employeeId) throws SQLException {
        double hourlyRate = 0.0;
        String query = "SELECT hourly_rate FROM Employee WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    // It's better to use BigDecimal for currency, then convert to double if necessary for UI
                    hourlyRate = rs.getBigDecimal("hourly_rate").doubleValue();
                }
            }
        }
        return hourlyRate;
    }
}