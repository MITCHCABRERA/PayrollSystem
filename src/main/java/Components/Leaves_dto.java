package Components;

import java.time.LocalDate;
import java.util.Objects;

public class Leaves_dto {
    private int leavesId; // Corrected from leaves_id (PK)
    private int employeeId; // FK: Links to Employee_dto
    private int leaveStatusId; // FK: Links to LeaveStatus_dto
    private String leaveType;
    private LocalDate startDate; // Corresponds to start_date
    private LocalDate endDate; // Corresponds to end_date
    private String reason;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Leaves_dto() {
    }

    public Leaves_dto(int leavesId, int employeeId, int leaveStatusId, String leaveType, LocalDate startDate, LocalDate endDate, String reason) {
        this.leavesId = leavesId;
        this.employeeId = employeeId;
        this.leaveStatusId = leaveStatusId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
       
    }

    // Getters
    public int getLeavesId() {
        return leavesId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getLeaveStatusId() {
        return leaveStatusId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }


    // Setters
    public void setLeavesId(int leavesId) {
        this.leavesId = leavesId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setLeaveStatusId(int leaveStatusId) {
        this.leaveStatusId = leaveStatusId;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Leaves_dto that = (Leaves_dto) o;
        return leavesId == that.leavesId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(leavesId);
    }

    @Override
    public String toString() {
        return "Leaves_dto{" +
               "leavesId=" + leavesId +
               ", employeeId=" + employeeId +
               ", leaveStatusId=" + leaveStatusId +
               ", leaveType='" + leaveType + '\'' +
               ", startDate=" + startDate +
               ", endDate=" + endDate +
              
               '}';
    }
}