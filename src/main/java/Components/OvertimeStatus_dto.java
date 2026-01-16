package Components;

import java.util.Objects;

public class OvertimeStatus_dto {
    private int overtimeStatusId;
    private String uniqueOvertimeStatusName; // Corresponds to unique_overtime_status_name

    public OvertimeStatus_dto() {
    }

    public OvertimeStatus_dto(int overtimeStatusId, String uniqueOvertimeStatusName) {
        this.overtimeStatusId = overtimeStatusId;
        this.uniqueOvertimeStatusName = uniqueOvertimeStatusName;
    }

    // Getters
    public int getOvertimeStatusId() {
        return overtimeStatusId;
    }

    public String getUniqueOvertimeStatusName() {
        return uniqueOvertimeStatusName;
    }

    // Setters
    public void setOvertimeStatusId(int overtimeStatusId) {
        this.overtimeStatusId = overtimeStatusId;
    }

    public void setUniqueOvertimeStatusName(String uniqueOvertimeStatusName) {
        this.uniqueOvertimeStatusName = uniqueOvertimeStatusName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OvertimeStatus_dto that = (OvertimeStatus_dto) o; // Changed from LeaveStatus_dto
        return overtimeStatusId == that.overtimeStatusId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(overtimeStatusId);
    }

    @Override
    public String toString() {
        return "OvertimeStatus_dto{" +
                "overtimeStatusId=" + overtimeStatusId +
                ", uniqueOvertimeStatusName='" + uniqueOvertimeStatusName + '\'' +
                '}';
    }
}