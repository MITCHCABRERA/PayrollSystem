// **DAO/LeaveStatusDAO.java** (New File or Add to Existing)

package DAO;

import Components.LeaveStatus_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;


public class LeaveStatusDAO {

    public Optional<LeaveStatus_dto> getLeaveStatusByName(String statusName) throws SQLException {
        String query = "SELECT leave_status_id, Unique_status_name, description FROM LeaveStatus WHERE Unique_status_name = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setString(1, statusName);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new LeaveStatus_dto(
                        rs.getInt("leave_status_id"),
                        rs.getString("Unique_status_name")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<LeaveStatus_dto> getLeaveStatusById(int statusId) throws SQLException {
        String query = "SELECT leave_status_id, Unique_status_name, description FROM LeaveStatus WHERE leave_status_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, statusId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new LeaveStatus_dto(
                        rs.getInt("leave_status_id"),
                        rs.getString("Unique_status_name")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public List<LeaveStatus_dto> getAllLeaveStatuses() throws SQLException {
        List<LeaveStatus_dto> statuses = new ArrayList<>();
        String query = "SELECT leave_status_id, Unique_status_name FROM LeaveStatus";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                statuses.add(new LeaveStatus_dto(
                    rs.getInt("leave_status_id"),
                    rs.getString("Unique_status_name")
                ));
            }
        }
        return statuses;
    }
}