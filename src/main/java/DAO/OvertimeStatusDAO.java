package DAO;

import Components.OvertimeStatus_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

public class OvertimeStatusDAO {

    public Optional<OvertimeStatus_dto> getOvertimeStatusByName(String statusName) throws SQLException {
        String query = "SELECT overtime_status_id, Unique_status_name, description FROM OvertimeStatus WHERE Unique_status_name = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, statusName);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new OvertimeStatus_dto(
                            rs.getInt("overtime_status_id"),
                            rs.getString("Unique_status_name")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<OvertimeStatus_dto> getOvertimeStatusById(int statusId) throws SQLException {
        String query = "SELECT overtime_status_id, Unique_status_name, description FROM OvertimeStatus WHERE overtime_status_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, statusId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new OvertimeStatus_dto(
                            rs.getInt("overtime_status_id"),
                            rs.getString("Unique_status_name")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public List<OvertimeStatus_dto> getAllOvertimeStatuses() throws SQLException {
        List<OvertimeStatus_dto> statuses = new ArrayList<>();
        String query = "SELECT overtime_status_id, Unique_status_name FROM OvertimeStatus";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                statuses.add(new OvertimeStatus_dto(
                        rs.getInt("overtime_status_id"),
                        rs.getString("Unique_status_name")
                ));
            }
        }
        return statuses;
    }
}