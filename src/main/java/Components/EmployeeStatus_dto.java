package Components;

import java.util.Objects;

public class EmployeeStatus_dto {
    private int employeeStatusId;
    private String uniqueStatusName; // Corresponds to unique_status_name
    private String description;

    public EmployeeStatus_dto() {
    }

    public EmployeeStatus_dto(int employeeStatusId, String uniqueStatusName, String description) {
        this.employeeStatusId = employeeStatusId;
        this.uniqueStatusName = uniqueStatusName;
        this.description = description;
    }

    // Getters
    public int getEmployeeStatusId() {
        return employeeStatusId;
    }

    public String getUniqueStatusName() {
        return uniqueStatusName;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setEmployeeStatusId(int employeeStatusId) {
        this.employeeStatusId = employeeStatusId;
    }

    public void setUniqueStatusName(String uniqueStatusName) {
        this.uniqueStatusName = uniqueStatusName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeStatus_dto that = (EmployeeStatus_dto) o;
        return employeeStatusId == that.employeeStatusId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeStatusId);
    }

    @Override
    public String toString() {
        return "EmployeeStatus_dto{" +
               "employeeStatusId=" + employeeStatusId +
               ", uniqueStatusName='" + uniqueStatusName + '\'' +
               ", description='" + description + '\'' +
               '}';
    }
}