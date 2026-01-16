// **DAO/LeaveRequestDAO.java**

package DAO;

import Components.Leaves_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date; // For java.sql.Date conversions
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate; // For LocalDate

public class LeaveRequestDAO {

    // Helper method to map ResultSet to Leaves_dto (base mapping)
    // This method is correctly provided in your original snippet.
    private Leaves_dto mapResultSetToLeavesDto(ResultSet rs) throws SQLException {
        Leaves_dto leave = new Leaves_dto();
        leave.setLeavesId(rs.getInt("leave_id"));
        leave.setEmployeeId(rs.getInt("employee_id"));
        leave.setLeaveStatusId(rs.getInt("leave_status_id"));
        leave.setLeaveType(rs.getString("leave_type"));
        // Handle potential null dates from DB by checking before converting
        Date startDateSql = rs.getDate("leave_start_date");
        leave.setStartDate(startDateSql != null ? startDateSql.toLocalDate() : null);
        Date endDateSql = rs.getDate("leave_end_date");
        leave.setEndDate(endDateSql != null ? endDateSql.toLocalDate() : null);
        leave.setReason(rs.getString("reason"));
        return leave;
    }

    // Existing helper, but renamed for clarity (to distinguish from the other map method)
    // This method needs to be modified if you want to store employee name and status name
    // directly in Leaves_dto. For now, it just maps the core Leaves_dto fields.
    // The GUI will fetch employee name and status name separately or via updated DTO.
    private Leaves_dto mapResultSetToLeavesDtoWithEmployeeAndStatus(ResultSet rs) throws SQLException {
        Leaves_dto leave = new Leaves_dto();
        leave.setLeavesId(rs.getInt("leave_id"));
        leave.setEmployeeId(rs.getInt("employee_id"));
        leave.setLeaveStatusId(rs.getInt("leave_status_id"));
        leave.setLeaveType(rs.getString("leave_type"));
        Date startDateSql = rs.getDate("leave_start_date");
        leave.setStartDate(startDateSql != null ? startDateSql.toLocalDate() : null);
        Date endDateSql = rs.getDate("leave_end_date");
        leave.setEndDate(endDateSql != null ? endDateSql.toLocalDate() : null);
        leave.setReason(rs.getString("reason"));
        // The first_name, last_name, Unique_status_name are retrieved by the query,
        // but Leaves_dto does not have fields for them.
        // The Service layer or GUI will need to handle these additional pieces of info.
        return leave;
    }


    // --- MISSING CRUD METHODS IMPLEMENTATIONS ---

    public int addLeave(Leaves_dto leave) throws SQLException {
        String query = "INSERT INTO Leaves (employee_id, leave_status_id, leave_type, leave_start_date, leave_end_date, reason) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, leave.getEmployeeId());
            pst.setInt(2, leave.getLeaveStatusId());
            pst.setString(3, leave.getLeaveType());
            pst.setDate(4, Date.valueOf(leave.getStartDate()));
            pst.setDate(5, Date.valueOf(leave.getEndDate()));
            pst.setString(6, leave.getReason());

            int affectedRows = pst.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating leave request failed, no rows affected.");
            }

            try (ResultSet generatedKeys = pst.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1); // Return the generated leave_id
                } else {
                    throw new SQLException("Creating leave request failed, no ID obtained.");
                }
            }
        }
    }

    public boolean updateLeave(Leaves_dto leave) throws SQLException {
        String query = "UPDATE Leaves SET employee_id = ?, leave_status_id = ?, leave_type = ?, leave_start_date = ?, leave_end_date = ?, reason = ? WHERE leave_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, leave.getEmployeeId());
            pst.setInt(2, leave.getLeaveStatusId());
            pst.setString(3, leave.getLeaveType());
            pst.setDate(4, Date.valueOf(leave.getStartDate()));
            pst.setDate(5, Date.valueOf(leave.getEndDate()));
            pst.setString(6, leave.getReason());
            pst.setInt(7, leave.getLeavesId());

            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        }
    }

    public boolean deleteLeave(int leaveId) throws SQLException {
        String query = "DELETE FROM Leaves WHERE leave_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, leaveId);
            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        }
    }

    public Optional<Leaves_dto> getLeaveById(int leaveId) throws SQLException {
        String query = "SELECT leave_id, employee_id, leave_status_id, leave_type, leave_start_date, leave_end_date, reason FROM Leaves WHERE leave_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, leaveId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToLeavesDto(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<Leaves_dto> getAllLeaves() throws SQLException {
        List<Leaves_dto> leaves = new ArrayList<>();
        String query = "SELECT leave_id, employee_id, leave_status_id, leave_type, leave_start_date, leave_end_date, reason FROM Leaves";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                leaves.add(mapResultSetToLeavesDto(rs));
            }
        }
        return leaves;
    }

    public List<Leaves_dto> getLeavesByEmployeeId(int employeeId) throws SQLException {
        List<Leaves_dto> leaves = new ArrayList<>();
        String query = "SELECT leave_id, employee_id, leave_status_id, leave_type, leave_start_date, leave_end_date, reason FROM Leaves WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    leaves.add(mapResultSetToLeavesDto(rs));
                }
            }
        }
        return leaves;
    }


    // ... (Existing getPendingLeavesForAdmin, getAllLeavesWithDetails, searchLeavesWithDetails methods remain as is) ...

    public List<Leaves_dto> getPendingLeavesForAdmin() throws SQLException {
        List<Leaves_dto> pendingLeaves = new ArrayList<>();
        // Join with Employee and LeaveStatus to get displayable names
        String query = "SELECT l.leave_id, l.employee_id, l.leave_status_id, l.leave_type, l.leave_start_date, l.leave_end_date, l.reason, " +
                "e.first_name, e.last_name, ls.Unique_status_name " +
                "FROM Leaves l " +
                "JOIN Employee e ON l.employee_id = e.employee_id " +
                "JOIN LeaveStatus ls ON l.leave_status_id = ls.leave_status_id " +
                "WHERE ls.Unique_status_name = 'Pending' " +
                "ORDER BY l.leave_id DESC"; // Added order for consistent display
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                pendingLeaves.add(mapResultSetToLeavesDtoWithEmployeeAndStatus(rs));
            }
        }
        return pendingLeaves;
    }

    public List<Leaves_dto> getAllLeavesWithDetails() throws SQLException {
        List<Leaves_dto> allLeaves = new ArrayList<>();
        String query = "SELECT l.leave_id, l.employee_id, l.leave_status_id, l.leave_type, l.leave_start_date, l.leave_end_date, l.reason, " +
                "e.first_name, e.last_name, ls.Unique_status_name " +
                "FROM Leaves l " +
                "JOIN Employee e ON l.employee_id = e.employee_id " +
                "JOIN LeaveStatus ls ON l.leave_status_id = ls.leave_status_id " +
                "ORDER BY l.leave_id DESC"; // Order by ID descending for newest first
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                allLeaves.add(mapResultSetToLeavesDtoWithEmployeeAndStatus(rs));
            }
        }
        return allLeaves;
    }

    // New method for searching leaves with employee and status details
    public List<Leaves_dto> searchLeavesWithDetails(String searchTerm) throws SQLException {
        List<Leaves_dto> leaves = new ArrayList<>();
        String query = "SELECT l.leave_id, l.employee_id, l.leave_status_id, l.leave_type, l.leave_start_date, l.leave_end_date, l.reason, " +
                "e.first_name, e.last_name, ls.Unique_status_name " +
                "FROM Leaves l " +
                "JOIN Employee e ON l.employee_id = e.employee_id " +
                "JOIN LeaveStatus ls ON l.leave_status_id = ls.leave_status_id " +
                "WHERE l.leave_id LIKE ? OR l.employee_id LIKE ? OR l.leave_type LIKE ? OR l.reason LIKE ? " +
                "OR e.first_name LIKE ? OR e.last_name LIKE ? OR ls.Unique_status_name LIKE ?";

        String searchPattern = "%" + searchTerm + "%";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, searchPattern);
            pst.setString(2, searchPattern);
            pst.setString(3, searchPattern);
            pst.setString(4, searchPattern);
            pst.setString(5, searchPattern);
            pst.setString(6, searchPattern);
            pst.setString(7, searchPattern);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    leaves.add(mapResultSetToLeavesDtoWithEmployeeAndStatus(rs));
                }
            }
        }
        return leaves;
    }
}