package Components;

import java.util.Objects;

public class Role_dto {
    private int roleId;
    private String uniqueRoleType; // Corresponds to unique_role_type
    private String description;

    public Role_dto() {
    }

    public Role_dto(int roleId, String uniqueRoleType, String description) {
        this.roleId = roleId;
        this.uniqueRoleType = uniqueRoleType;
        this.description = description;
    }

    // Getters
    public int getRoleId() {
        return roleId;
    }

    public String getUniqueRoleType() {
        return uniqueRoleType;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public void setUniqueRoleType(String uniqueRoleType) {
        this.uniqueRoleType = uniqueRoleType;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Role_dto role_dto = (Role_dto) o;
        return roleId == role_dto.roleId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(roleId);
    }

    @Override
    public String toString() {
        return "Role_dto{" +
               "roleId=" + roleId +
               ", uniqueRoleType='" + uniqueRoleType + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}
