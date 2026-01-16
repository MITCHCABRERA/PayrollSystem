package DAO;

import Components.Employee_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate; // For java.time.LocalDate

public class UserDAO {

    /**
     * Retrieves an Employee_dto object by email.
     * @param email The email of the employee.
     * @return Employee_dto if found, null otherwise.
     * @throws SQLException If a database access error occurs.
     */
    public Employee_dto getUserByEmail(String email) throws SQLException {
        Employee_dto employee = null;
        // Make sure 'middle_name' and 'suffix' are in your Employee table if you intend to select them
        String query = "SELECT " +
                       "e.employee_id, e.last_name, e.first_name," +
                       "e.birthdate, e.gender, e.civil_status, e.phone_number, e.email, " +
                       "e.sss, e.philhealth, e.pag_ibig, e.tin, " +
                       "e.password, " + // This is the hashed password column
                       "r.unique_role_type AS designation, " + // Join with Role table for designation
                       "e.role_id, e.address_id, e.employee_status_id " + // Include FKs if needed in DTO
                       "FROM employee e " +
                       "JOIN role r ON e.role_id = r.role_id " + // Join to get the role description
                       "WHERE e.email = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, email);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    employee = new Employee_dto();
                    employee.setEmployeeId(rs.getInt("employee_id"));
                    employee.setLastName(rs.getString("last_name"));
                    employee.setFirstName(rs.getString("first_name"));
                    // Check for middle_name and suffix before setting if they might be null or not exist
                    //employee.setMiddleName(rs.getString("middle_name"));
                    //employee.setSuffix(rs.getString("suffix")); // Assuming 'suffix' column exists

                    if (rs.getDate("birthdate") != null) {
                        employee.setBirthdate(rs.getDate("birthdate").toLocalDate());
                    }
                    employee.setGender(rs.getString("gender"));
                    employee.setCivilStatus(rs.getString("civil_status"));
                    employee.setPhoneNumber(rs.getString("phone_number"));
                    employee.setEmail(rs.getString("email"));

                    // Assuming employee_id can serve as employeeCode for login purposes if not explicitly stored
                    employee.setEmployeeCode(String.valueOf(rs.getInt("employee_id")));

                    employee.setUniquePhilhealth(rs.getString("philhealth"));
                    employee.setUniquePagibig(rs.getString("pag_ibig")); // Corrected column name to match DB
                    employee.setUniqueTin(rs.getString("tin"));

                    // Set password hash and designation for authentication
                    employee.setPasswordHash(rs.getString("password"));
                    employee.setDesignation(rs.getString("designation")); // From the JOINed role table

                    // Set Foreign Keys if needed in DTO
                    employee.setRoleId(rs.getInt("role_id"));
                    employee.setAddressId(rs.getInt("address_id"));
                    employee.setEmployeeStatusId(rs.getInt("employee_status_id"));

                    // You might also need to set dateHired, endDate, chiefStatus, createDate, updateDate
                    // if these are retrieved from the Employee table or EmployeeJob table.
                    // Example: if (rs.getDate("hire_date") != null) employee.setDateHired(rs.getDate("hire_date").toLocalDate());
                }
            }
        }
        return employee;
    }

    /**
     * Updates an employee's password hash in the database.
     * @param employeeId The ID of the employee whose password to update.
     * @param newPasswordHash The new hashed password.
     * @return true if the password was updated successfully, false otherwise.
     * @throws SQLException If a database access error occurs.
     */
    public boolean updateEmployeePassword(int employeeId, String newPasswordHash) throws SQLException {
        String query = "UPDATE employee SET password = ? WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, newPasswordHash);
            pst.setInt(2, employeeId);
            return pst.executeUpdate() > 0;
        }
    }
}