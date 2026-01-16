package Logic;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date; // For java.sql.Date
import java.sql.Time; // For java.sql.Time
import java.time.LocalDate; // For modern date handling if preferred

public class DTR {

    // Helper to convert LocalDate to java.sql.Date (if you use LocalDate internally)
    private static Date convertToSqlDate(LocalDate localDate) {
        return localDate == null ? null : Date.valueOf(localDate);
    }

    // Helper to convert java.sql.Date to LocalDate
    private static LocalDate convertToLocalDate(Date sqlDate) {
        return sqlDate == null ? null : sqlDate.toLocalDate();
    }

    /**
     * Checks if an employee has already timed in for a given date.
     * @param employeeId The ID of the employee.
     * @param date The date to check (java.sql.Date).
     * @return true if time-in exists, false otherwise.
     * @throws SQLException If a database error occurs.
     */
    public static boolean hasTimeInForToday(int employeeId, Date date) throws SQLException {
        String query = "SELECT COUNT(*) FROM Attendance WHERE employee_id = ? AND date = ? AND check_in_time IS NOT NULL";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            pst.setDate(2, date);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    /**
     * Checks if an employee has already timed out for a given date.
     * @param employeeId The ID of the employee.
     * @param date The date to check (java.sql.Date).
     * @return true if time-out exists, false otherwise.
     * @throws SQLException If a database error occurs.
     */
    public static boolean hasTimeOutForToday(int employeeId, Date date) throws SQLException {
        String query = "SELECT COUNT(*) FROM Attendance WHERE employee_id = ? AND date = ? AND check_out_time IS NOT NULL";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            pst.setDate(2, date);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    /**
     * Saves the time-in record for an employee for a specific date.
     * Inserts a new record if it doesn't exist, or updates if an attendance record exists
     * for the day but no time-in is set.
     * @param employeeId The ID of the employee.
     * @param date The date of the time-in (java.sql.Date).
     * @param time The time of the time-in (java.sql.Time).
     * @throws SQLException If a database error occurs.
     */
    public static void saveTimeInToDatabase(int employeeId, Date date, Time time) throws SQLException {
        // Check if an attendance record already exists for today for this employee
        String checkQuery = "SELECT attendance_id FROM Attendance WHERE employee_id = ? AND date = ?";
        String updateQuery = "UPDATE Attendance SET check_in_time = ?, status = ? WHERE attendance_id = ?";
        String insertQuery = "INSERT INTO Attendance (employee_id, date, check_in_time, status) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement checkPst = con.prepareStatement(checkQuery)) {

            checkPst.setInt(1, employeeId);
            checkPst.setDate(2, date);

            try (ResultSet rs = checkPst.executeQuery()) {
                if (rs.next()) {
                    // Record exists, update it
                    int attendanceId = rs.getInt("attendance_id");
                    try (PreparedStatement updatePst = con.prepareStatement(updateQuery)) {
                        updatePst.setTime(1, time);
                        updatePst.setString(2, "Present"); // Or a more specific status like "Timed In"
                        updatePst.setInt(3, attendanceId);
                        updatePst.executeUpdate();
                    }
                } else {
                    // No record for today, insert a new one
                    try (PreparedStatement insertPst = con.prepareStatement(insertQuery)) {
                        insertPst.setInt(1, employeeId);
                        insertPst.setDate(2, date);
                        insertPst.setTime(3, time);
                        insertPst.setString(4, "Present"); // Or "Timed In"
                        insertPst.executeUpdate();
                    }
                }
            }
        }
    }

    /**
     * Saves the time-out record for an employee for a specific date.
     * Assumes time-in has already been recorded.
     * @param employeeId The ID of the employee.
     * @param date The date of the time-out (java.sql.Date).
     * @param time The time of the time-out (java.sql.Time).
     * @throws SQLException If a database error occurs.
     * @throws IllegalStateException If no time-in record is found for the day to update.
     */
    public static void saveTimeOutToDatabase(int employeeId, Date date, Time time) throws SQLException, IllegalStateException {
        // First, ensure there's a time-in record for today to update
        String checkTimeInQuery = "SELECT attendance_id, check_in_time FROM Attendance WHERE employee_id = ? AND date = ? AND check_in_time IS NOT NULL";
        String updateQuery = "UPDATE Attendance SET check_out_time = ? WHERE attendance_id = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement checkPst = con.prepareStatement(checkTimeInQuery)) {
            checkPst.setInt(1, employeeId);
            checkPst.setDate(2, date);

            try (ResultSet rs = checkPst.executeQuery()) {
                if (rs.next()) {
                    int attendanceId = rs.getInt("attendance_id");
                    // Optionally, you can also calculate total hours here if needed for attendance status
                    // Time checkInTime = rs.getTime("check_in_time");
                    // long hours = (time.getTime() - checkInTime.getTime()) / (1000 * 60 * 60);

                    try (PreparedStatement updatePst = con.prepareStatement(updateQuery)) {
                        updatePst.setTime(1, time);
                        updatePst.setInt(2, attendanceId);
                        updatePst.executeUpdate();
                    }
                } else {
                    // This scenario should ideally be caught by the GUI's DTR.hasTimeInForToday() check.
                    // But it's good to have a robust check here too.
                    throw new IllegalStateException("Cannot time out. No time-in record found for today for employee ID: " + employeeId);
                }
            }
        }
    }

    /**
     * Retrieves the time-in record for a specific employee and date.
     * @param employeeId The ID of the employee.
     * @param date The date to retrieve time-in for (java.sql.Date).
     * @return The Time object for time-in, or null if no time-in is recorded for the day.
     * @throws SQLException If a database error occurs.
     */
    public static Time getEmployeeTimeIn(int employeeId, Date date) throws SQLException {
        String query = "SELECT check_in_time FROM Attendance WHERE employee_id = ? AND date = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            pst.setDate(2, date);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getTime("check_in_time");
                }
            }
        }
        return null;
    }

    /**
     * Retrieves the time-out record for a specific employee and date.
     * @param employeeId The ID of the employee.
     * @param date The date to retrieve time-out for (java.sql.Date).
     * @return The Time object for time-out, or null if no time-out is recorded for the day.
     * @throws SQLException If a database error occurs.
     */
    public static Time getEmployeeTimeOut(int employeeId, Date date) throws SQLException {
        String query = "SELECT check_out_time FROM Attendance WHERE employee_id = ? AND date = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            pst.setDate(2, date);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getTime("check_out_time");
                }
            }
        }
        return null;
    }
}