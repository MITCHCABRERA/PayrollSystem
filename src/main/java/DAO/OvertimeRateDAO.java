package DAO;

import Components.OvertimeRate_dto;
import database.DBConnect;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class OvertimeRateDAO {

    public Optional<OvertimeRate_dto> getOvertimeRateById(int overtimeRateId) throws SQLException {
        String query = "SELECT overtime_rate_id, employee_id, overtime_rate FROM OvertimeRate WHERE overtime_rate_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, overtimeRateId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new OvertimeRate_dto(
                            rs.getInt("overtime_rate_id"),
                            rs.getInt("employee_id"),
                            rs.getBigDecimal("overtime_rate")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<OvertimeRate_dto> getOvertimeRateByEmployeeId(int employeeId) throws SQLException {
        String query = "SELECT overtime_rate_id, employee_id, overtime_rate FROM OvertimeRate WHERE employee_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, employeeId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new OvertimeRate_dto(
                            rs.getInt("overtime_rate_id"),
                            rs.getInt("employee_id"),
                            rs.getBigDecimal("overtime_rate")
                    ));
                }
            }
        }
        return Optional.empty();
    }
}