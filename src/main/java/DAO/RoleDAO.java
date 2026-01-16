// In DAO/RoleDAO.java
package DAO;

import Components.Role_dto;
import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleDAO {

    /**
     * Retrieves all roles from the database.
     * @return A list of Role_dto objects.
     * @throws SQLException if a database access error occurs.
     */
    public List<Role_dto> getAllRoles() throws SQLException {
        List<Role_dto> roles = new ArrayList<>();
        String query = "SELECT role_id, unique_role_type, description FROM role";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Role_dto role = new Role_dto();
                role.setRoleId(rs.getInt("role_id"));
                role.setUniqueRoleType(rs.getString("unique_role_type"));
                role.setDescription(rs.getString("description"));
                roles.add(role);
            }
        }
        return roles;
    }

    /**
     * Retrieves a role by its unique role type.
     * @param uniqueRoleType The unique role type string.
     * @return A Role_dto object if found, null otherwise.
     * @throws SQLException if a database access error occurs.
     */
    public Role_dto getRoleByUniqueType(String uniqueRoleType) throws SQLException {
        Role_dto role = null;
        String query = "SELECT role_id, unique_role_type, description FROM role WHERE unique_role_type = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, uniqueRoleType);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    role = new Role_dto();
                    role.setRoleId(rs.getInt("role_id"));
                    role.setUniqueRoleType(rs.getString("unique_role_type"));
                    role.setDescription(rs.getString("description"));
                }
            }
        }
        return role;
    }

    /**
     * Retrieves a role by its ID.
     * @param roleId The ID of the role.
     * @return A Role_dto object if found, null otherwise.
     * @throws SQLException if a database access error occurs.
     */
    public Role_dto getRoleById(int roleId) throws SQLException {
        Role_dto role = null;
        String query = "SELECT role_id, unique_role_type, description FROM role WHERE role_id = ?";

        try (Connection con = DBConnect.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, roleId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    role = new Role_dto();
                    role.setRoleId(rs.getInt("role_id"));
                    role.setUniqueRoleType(rs.getString("unique_role_type"));
                    role.setDescription(rs.getString("description"));
                }
            }
        }
        return role;
    }
}