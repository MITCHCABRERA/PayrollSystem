package Components;

import java.time.LocalDate;
import java.util.Objects;

public class Overtime_dto {
    private int overtimeId;
    private int employeeId; // FK: Links to Employee_dto
    private String overtimeStatus; // This will store the status name (e.g., "Pending", "Approved")
    private LocalDate overtimeDate;
    private double overtimeHours; // Using double for hours, if fractional
    private double overtimeRate;
    private String reason;

    // Added fields for display in Admin's table (not directly part of the Overtime table)
    private String employeeFirstName;
    private String employeeLastName;

    public Overtime_dto() {
    }

    // Constructor without employee names (for creating new requests)
    public Overtime_dto(int employeeId, String overtimeStatus, LocalDate overtimeDate, double overtimeHours, double overtimeRate, String reason) {
        this.employeeId = employeeId;
        this.overtimeStatus = overtimeStatus;
        this.overtimeDate = overtimeDate;
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.reason = reason;
    }

    // Full constructor (for retrieving from DB with joined data)
    public Overtime_dto(int overtimeId, int employeeId, String overtimeStatus, LocalDate overtimeDate, double overtimeHours, double overtimeRate, String reason, String employeeFirstName, String employeeLastName) {
        this.overtimeId = overtimeId;
        this.employeeId = employeeId;
        this.overtimeStatus = overtimeStatus;
        this.overtimeDate = overtimeDate;
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.reason = reason;
        this.employeeFirstName = employeeFirstName;
        this.employeeLastName = employeeLastName;
    }

    // Getters
    public int getOvertimeId() {
        return overtimeId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getOvertimeStatus() {
        return overtimeStatus;
    }

    public LocalDate getOvertimeDate() {
        return overtimeDate;
    }

    public double getOvertimeHours() {
        return overtimeHours;
    }

    public double getOvertimeRate() {
        return overtimeRate;
    }

    public String getReason() {
        return reason;
    }

    public String getEmployeeFirstName() {
        return employeeFirstName;
    }

    public String getEmployeeLastName() {
        return employeeLastName;
    }

    // Setters
    public void setOvertimeId(int overtimeId) {
        this.overtimeId = overtimeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setOvertimeStatus(String overtimeStatus) {
        this.overtimeStatus = overtimeStatus;
    }

    public void setOvertimeDate(LocalDate overtimeDate) {
        this.overtimeDate = overtimeDate;
    }

    public void setOvertimeHours(double overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public void setOvertimeRate(double overtimeRate) {
        this.overtimeRate = overtimeRate;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setEmployeeFirstName(String employeeFirstName) {
        this.employeeFirstName = employeeFirstName;
    }

    public void setEmployeeLastName(String employeeLastName) {
        this.employeeLastName = employeeLastName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Overtime_dto that = (Overtime_dto) o;
        return overtimeId == that.overtimeId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(overtimeId);
    }

    @Override
    public String toString() {
        return "Overtime_dto{" +
                "overtimeId=" + overtimeId +
                ", employeeId=" + employeeId +
                ", overtimeStatus='" + overtimeStatus + '\'' +
                ", overtimeDate=" + overtimeDate +
                ", overtimeHours=" + overtimeHours +
                ", overtimeRate=" + overtimeRate +
                ", reason='" + reason + '\'' +
                ", employeeFirstName='" + employeeFirstName + '\'' +
                ", employeeLastName='" + employeeLastName + '\'' +
                '}';
    }
}