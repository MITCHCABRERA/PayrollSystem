package Components;

import java.util.Objects;

public class Position_dto {
    private int positionId;
    private String positionName;
    private String description;
    private int departmentId; // FK: Implied in ERD, but no Department table. If exists, link here.
    private int supervisorId; // FK: This likely refers to an employee_id or position_id

    public Position_dto() {
    }

    public Position_dto(int positionId, String positionName, String description, int departmentId, int supervisorId) {
        this.positionId = positionId;
        this.positionName = positionName;
        this.description = description;
        this.departmentId = departmentId;
        this.supervisorId = supervisorId;
    }

    // Getters
    public int getPositionId() {
        return positionId;
    }

    public String getPositionName() {
        return positionName;
    }

    public String getDescription() {
        return description;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public int getSupervisorId() {
        return supervisorId;
    }

    // Setters
    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }

    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setSupervisorId(int supervisorId) {
        this.supervisorId = supervisorId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position_dto that = (Position_dto) o;
        return positionId == that.positionId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(positionId);
    }

    @Override
    public String toString() {
        return "Position_dto{" +
               "positionId=" + positionId +
               ", positionName='" + positionName + '\'' +
               ", description='" + description + '\'' +
               ", departmentId=" + departmentId +
               ", supervisorId=" + supervisorId +
               '}';
    }
}