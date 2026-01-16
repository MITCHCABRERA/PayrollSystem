// In DAO/RoleDAO.java
package DAO;

import Components.BankDetail_dto;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BankDetailDAO {

  
    public List<BankDetail_dto> getBankDetail() throws SQLException {
        List<BankDetail_dto> banks = new ArrayList<>();
        String query = "SELECT address_id, employee_id, street, city, province, postal_code, country, description FROM address";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                BankDetail_dto bank = new BankDetail_dto();
                bank.setBankDetailId(rs.getInt("bank_detail_id"));
                bank.setEmployeeId(rs.getInt("employee_id"));
                bank.setBankName(rs.getString("bank_name"));
                bank.setAccountNumber(rs.getString("account_number"));
                bank.setBranchName(rs.getString("branch_name"));
                banks.add(bank);
            }
        }
        return banks;
    }

    
    public BankDetail_dto getBankDetailId(String uniqueRoleType) throws SQLException {
        BankDetail_dto bank = null;
        String query = "SELECT address_id, employee_id, description FROM address WHERE employee = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, uniqueRoleType);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    bank = new BankDetail_dto();
                    bank.setBankDetailId(rs.getInt("bank_detail_id"));
                    bank.setEmployeeId(rs.getInt("employee_id"));
                    
                }
            }
        }
        return bank;
    }
    
    
    public int addBankDetail(BankDetail_dto bankDetail) throws SQLException {
        String query = "INSERT INTO bankdetail (employee_id, bank_name, account_number, branch_name) VALUES (?, ?, ?, ?)";
        int generatedId = -1; // Default to -1 to indicate failure

        try (Connection con = DBConnect.getConnection();
             // Pass Statement.RETURN_GENERATED_KEYS to get the auto-generated ID
             PreparedStatement pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, bankDetail.getBankEmployeeId());
            pst.setString(2, bankDetail.getBankName());
            pst.setString(3, bankDetail.getAccountNumber());
            pst.setString(4, bankDetail.getBranchName());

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
    
    public boolean updateBankDetail(BankDetail_dto bankDetail) throws SQLException {
        String query = "UPDATE bank_detail SET " +
                       "employee_id = ?, bank_name = ?, account_number = ?, branch_name = ? " +
                       "WHERE bank_detail_id = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            int i = 1;

            // Uses bankDetail.getEmployeeId() if it exists, or bankDetail.getBankEmployeeId() if not
            // Based on your DTO, it should be bankDetail.getBankEmployeeId()
            pst.setInt(i++, bankDetail.getBankEmployeeId()); // Using getBankEmployeeId() as per your DTO
            pst.setString(i++, bankDetail.getBankName());
            pst.setString(i++, bankDetail.getAccountNumber());
            pst.setString(i++, bankDetail.getBranchName());

            pst.setInt(i++, bankDetail.getBankDetailId());

            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;
        }
    }
    public boolean deleteBankDetail(int bankDetailId) throws SQLException {
        String query = "DELETE FROM bank_detail WHERE bank_detail_id = ?";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {
            pst.setInt(1, bankDetailId);
            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;
        }
    }
    
    public BankDetail_dto getBankDetailByEmployeeId(int employeeId) throws SQLException {
        BankDetail_dto bank = null;
        String query = "SELECT bank_detail_id, employee_id, bank_name, account_number, branch_name FROM bankdetail WHERE employee_id = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, employeeId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    bank = new BankDetail_dto();
                    bank.setBankDetailId(rs.getInt("bank_detail_id"));
                    bank.setEmployeeId(rs.getInt("employee_id"));
                    bank.setBankName(rs.getString("bank_name"));
                    bank.setAccountNumber(rs.getString("account_number"));
                    bank.setBranchName(rs.getString("branch_name"));
                }
            }
        }
        return bank;
    }
}
