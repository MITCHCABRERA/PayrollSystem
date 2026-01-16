package Components;

import java.util.Objects;

public class LeaveStatus_dto {
    private int leaveStatusId;
    private String uniqueLeaveStatusName; // Corresponds to unique_leave_status_name
    

    public LeaveStatus_dto() {
    }

    public LeaveStatus_dto(int leaveStatusId, String uniqueLeaveStatusName) {
        this.leaveStatusId = leaveStatusId;
        this.uniqueLeaveStatusName = uniqueLeaveStatusName;
        
    }

    // Getters
    public int getLeaveStatusId() {
        return leaveStatusId;
    }

    public String getUniqueLeaveStatusName() {
        return uniqueLeaveStatusName;
    }

    

    // Setters
    public void setLeaveStatusId(int leaveStatusId) {
        this.leaveStatusId = leaveStatusId;
    }

    public void setUniqueLeaveStatusName(String uniqueLeaveStatusName) {
        this.uniqueLeaveStatusName = uniqueLeaveStatusName;
    }

   

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LeaveStatus_dto that = (LeaveStatus_dto) o;
        return leaveStatusId == that.leaveStatusId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(leaveStatusId);
    }

    @Override
    public String toString() {
        return "LeaveStatus_dto{" +
               "leaveStatusId=" + leaveStatusId +
               ", uniqueLeaveStatusName='" + uniqueLeaveStatusName + '\'' +
               
               '}';
    }
}