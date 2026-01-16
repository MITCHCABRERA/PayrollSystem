package DAO;

import Components.Overtime_dto;
import Components.OvertimeRate_dto;
import Components.OvertimeStatus_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;
import java.math.BigDecimal;

public class OvertimeRequestDAO {

    private OvertimeStatusDAO overtimeStatusDAO = new OvertimeStatusDAO();
    private OvertimeRateDAO overtimeRateDAO = new OvertimeRateDAO();

    public static class OvertimeNotFoundException extends SQLException {
        public OvertimeNotFoundException(String message) {
            super(message);
        }
    }

    public static class OvertimeStatusNotFoundException extends SQLException {
        public OvertimeStatusNotFoundException(String message) {
            super(message);
        }
    }

    public static class OvertimeRateNotFoundException extends SQLException {
        public OvertimeRateNotFoundException(String message) {
            super(message);
        }
    }

    private Overtime_dto mapResultSetToOvertimeDto(ResultSet rs) throws SQLException {
        Overtime_dto overtime = new Overtime_dto();
        overtime.setOvertimeId(rs.getInt("overtime_id"));
        overtime.setEmployeeId(rs.getInt("employee_id"));

        int overtimeStatusId = rs.getInt("overtime_status_id");
        overtimeStatusDAO.getOvertimeStatusById(overtimeStatusId)
                         .ifPresentOrElse(
                             statusDto -> overtime.setOvertimeStatus(statusDto.getUniqueOvertimeStatusName()),
                             () -> System.err.println("Warning: Overtime status name not found for ID: " + overtimeStatusId)
                         );

        Date overtimeDateSql = rs.getDate("overtime_date");
        overtime.setOvertimeDate(overtimeDateSql != null ? overtimeDateSql.toLocalDate() : null);

        overtime.setOvertimeHours(rs.getDouble("overtime_hours"));

        int overtimeRateId = rs.getInt("overtime_rate_id");
        overtimeRateDAO.getOvertimeRateById(overtimeRateId)
                       .ifPresentOrElse(
                           rateDto -> overtime.setOvertimeRate(rateDto.getOvertimeRate().doubleValue()),
                           () -> System.err.println("Warning: Overtime rate value not found for ID: " + overtimeRateId)
                       );

        overtime.setReason(rs.getString("reason"));
        return overtime;
    }

    private Overtime_dto mapResultSetToOvertimeDtoWithDetails(ResultSet rs) throws SQLException {
        Overtime_dto overtime = new Overtime_dto();
        overtime.setOvertimeId(rs.getInt("o_overtime_id"));
        overtime.setEmployeeId(rs.getInt("o_employee_id"));
        overtime.setOvertimeStatus(rs.getString("os_Unique_status_name"));
        
        Date overtimeDateSql = rs.getDate("o_overtime_date");
        overtime.setOvertimeDate(overtimeDateSql != null ? overtimeDateSql.toLocalDate() : null);

        overtime.setOvertimeHours(rs.getDouble("o_overtime_hours"));
        overtime.setOvertimeRate(rs.getBigDecimal("otr_overtime_rate").doubleValue());
        overtime.setReason(rs.getString("o_reason"));

        overtime.setEmployeeFirstName(rs.getString("e_first_name"));
        overtime.setEmployeeLastName(rs.getString("e_last_name"));

        return overtime;
    }

    public int addOvertime(Overtime_dto overtime) throws SQLException {
        int pendingStatusId = overtimeStatusDAO.getOvertimeStatusByName("Pending")
                                                .map(OvertimeStatus_dto::getOvertimeStatusId)
                                                .orElseThrow(() -> new OvertimeStatusNotFoundException("Pending status not found in database."));

        int overtimeRateId = overtimeRateDAO.getOvertimeRateByEmployeeId(overtime.getEmployeeId())
                                             .map(OvertimeRate_dto::getOvertimeRateId)
                                             .orElseThrow(() -> new OvertimeRateNotFoundException("Overtime rate not found for employee ID: " + overtime.getEmployeeId()));

        String query = "INSERT INTO Overtime (employee_id, overtime_status_id, overtime_date, overtime_hours, overtime_rate, reason) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, overtime.getEmployeeId());
            pst.setInt(2, pendingStatusId);
            pst.setDate(3, Date.valueOf(overtime.getOvertimeDate()));
            pst.setDouble(4, overtime.getOvertimeHours());
            pst.setInt(5, overtimeRateId);
            pst.setString(6, overtime.getReason());

            int affectedRows = pst.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating overtime request failed, no rows affected.");
            }

            try (ResultSet generatedKeys = pst.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating overtime request failed, no ID obtained.");
                }
            }
        }
    }

    public boolean updateOvertime(Overtime_dto overtime) throws SQLException {
        int statusId = overtimeStatusDAO.getOvertimeStatusByName(overtime.getOvertimeStatus())
                                        .map(OvertimeStatus_dto::getOvertimeStatusId)
                                        .orElseThrow(() -> new OvertimeStatusNotFoundException("Invalid overtime status: " + overtime.getOvertimeStatus()));

        int overtimeRateId = overtimeRateDAO.getOvertimeRateByEmployeeId(overtime.getEmployeeId())
                                             .map(OvertimeRate_dto::getOvertimeRateId)
                                             .orElseThrow(() -> new OvertimeRateNotFoundException("Overtime rate not found for employee ID: " + overtime.getEmployeeId()));

        String query = "UPDATE Overtime SET employee_id = ?, overtime_status_id = ?, overtime_date = ?, overtime_hours = ?, overtime_rate_id = ?, reason = ? WHERE overtime_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, overtime.getEmployeeId());
            pst.setInt(2, statusId);
            pst.setDate(3, Date.valueOf(overtime.getOvertimeDate()));
            pst.setDouble(4, overtime.getOvertimeHours());
            pst.setInt(5, overtimeRateId);
            pst.setString(6, overtime.getReason());
            pst.setInt(7, overtime.getOvertimeId());

            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        }
    }

    public boolean deleteOvertime(int overtimeId) throws SQLException {
        String query = "DELETE FROM Overtime WHERE overtime_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, overtimeId);
            int affectedRows = pst.executeUpdate();
            return affectedRows > 0;
        }
    }

    public Optional<Overtime_dto> getOvertimeById(int overtimeId) throws SQLException {
        String query = "SELECT overtime_id, employee_id, overtime_status_id, overtime_date, overtime_hours, overtime_rate, reason FROM Overtime WHERE overtime_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, overtimeId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToOvertimeDto(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<Overtime_dto> getAllOvertimeRequests() throws SQLException {
        List<Overtime_dto> overtimeRequests = new ArrayList<>();
        String query = "SELECT overtime_id, employee_id, overtime_status_id, overtime_date, overtime_hours, overtime_rate, reason FROM Overtime";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                overtimeRequests.add(mapResultSetToOvertimeDto(rs));
            }
        }
        return overtimeRequests;
    }

    public List<Overtime_dto> getOvertimeByEmployeeId(int employeeId) throws SQLException {
        List<Overtime_dto> overtimeRequests = new ArrayList<>();
        String query = "SELECT o.overtime_id, o.employee_id, os.Unique_status_name, o.overtime_date, o.overtime_hours, otr.overtime_rate, o.reason " +
                       "FROM Overtime o " +
                       "JOIN OvertimeStatus os ON o.overtime_status_id = os.overtime_status_id " +
                       "JOIN OvertimeRate otr ON overtime_rate_id = otr.overtime_rate_id " +
                       "WHERE o.employee_id = ? ORDER BY o.overtime_id DESC";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Overtime_dto overtime = new Overtime_dto();
                    overtime.setOvertimeId(rs.getInt("overtime_id"));
                    overtime.setEmployeeId(rs.getInt("employee_id"));
                    overtime.setOvertimeStatus(rs.getString("Unique_status_name"));
                    
                    Date overtimeDateSql = rs.getDate("overtime_date");
                    overtime.setOvertimeDate(overtimeDateSql != null ? overtimeDateSql.toLocalDate() : null);
                    
                    overtime.setOvertimeHours(rs.getDouble("overtime_hours"));
                    overtime.setOvertimeRate(rs.getBigDecimal("overtime_rate").doubleValue());
                    overtime.setReason(rs.getString("reason"));
                    overtimeRequests.add(overtime);
                }
            }
        }
        return overtimeRequests;
    }

    public List<Overtime_dto> getPendingOvertimeRequestsForAdmin() throws SQLException {
        List<Overtime_dto> pendingOvertimeRequests = new ArrayList<>();
        String query = "SELECT o.overtime_id AS o_overtime_id, o.employee_id AS o_employee_id, o.overtime_date AS o_overtime_date, o.overtime_hours AS o_overtime_hours, o.reason AS o_reason, " +
                       "e.first_name AS e_first_name, e.last_name AS e_last_name, os.Unique_status_name AS os_Unique_status_name, otr.overtime_rate AS otr_overtime_rate " +
                       "FROM Overtime o " +
                       "JOIN Employee e ON o.employee_id = e.employee_id " +
                       "JOIN OvertimeStatus os ON o.overtime_status_id = os.overtime_status_id " +
                       "JOIN OvertimeRate otr ON overtime_rate = otr.overtime_rate_id " +
                       "WHERE os.Unique_status_name = 'Pending' " +
                       "ORDER BY o.overtime_id DESC";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                pendingOvertimeRequests.add(mapResultSetToOvertimeDtoWithDetails(rs));
            }
        }
        return pendingOvertimeRequests;
    }

    public List<Overtime_dto> getAllOvertimeRequestsWithDetails() throws SQLException {
        List<Overtime_dto> allOvertimeRequests = new ArrayList<>();
        String query = "SELECT o.overtime_id AS o_overtime_id, o.employee_id AS o_employee_id, o.overtime_date AS o_overtime_date, o.overtime_hours AS o_overtime_hours, o.reason AS o_reason, " +
                       "e.first_name AS e_first_name, e.last_name AS e_last_name, os.Unique_status_name AS os_Unique_status_name, otr.overtime_rate AS otr_overtime_rate " +
                       "FROM Overtime o " +
                       "JOIN Employee e ON o.employee_id = e.employee_id " +
                       "JOIN OvertimeStatus os ON o.overtime_status_id = os.overtime_status_id " +
                       "JOIN OvertimeRate otr ON overtime_rate = otr.overtime_rate_id " +
                       "ORDER BY o.overtime_id DESC";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                allOvertimeRequests.add(mapResultSetToOvertimeDtoWithDetails(rs));
            }
        }
        return allOvertimeRequests;
    }

    public List<Overtime_dto> searchOvertimeRequestsWithDetails(String searchTerm) throws SQLException {
        List<Overtime_dto> overtimeRequests = new ArrayList<>();
        String query = "SELECT o.overtime_id AS o_overtime_id, o.employee_id AS o_employee_id, o.overtime_date AS o_overtime_date, o.overtime_hours AS o_overtime_hours, o.reason AS o_reason, " +
                       "e.first_name AS e_first_name, e.last_name AS e_last_name, os.Unique_status_name AS os_Unique_status_name, otr.overtime_rate AS otr_overtime_rate " +
                       "FROM Overtime o " +
                       "JOIN Employee e ON o.employee_id = e.employee_id " +
                       "JOIN OvertimeStatus os ON o.overtime_status_id = os.overtime_status_id " +
                       "JOIN OvertimeRate otr ON overtime_rate = otr.overtime_rate_id " +
                       "WHERE CAST(o.overtime_id AS CHAR) LIKE ? OR CAST(o.employee_id AS CHAR) LIKE ? OR os.Unique_status_name LIKE ? OR o.reason LIKE ? " +
                       "OR e.first_name LIKE ? OR e.last_name LIKE ? " +
                       "ORDER BY o.overtime_id DESC";

        String searchPattern = "%" + searchTerm + "%";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, searchPattern);
            pst.setString(2, searchPattern);
            pst.setString(3, searchPattern);
            pst.setString(4, searchPattern);
            pst.setString(5, searchPattern);
            pst.setString(6, searchPattern);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    overtimeRequests.add(mapResultSetToOvertimeDtoWithDetails(rs));
                }
            }
        }
        return overtimeRequests;
    }
}