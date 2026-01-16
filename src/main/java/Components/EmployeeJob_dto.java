package Components;

import java.time.LocalDate;
import java.util.Objects;

public class EmployeeJob_dto {
    private int employeeJobId;
    private int employeeId; // FK: Links to Employee_dto
    private int positionId; // FK: Links to Position_dto
    private LocalDate dateHired; // Corresponds to date_hired
    private double salary;
    private double hourRate; // Corresponds to hour_rate
    private LocalDate effectiveDate; // Corresponds to effective_date

    // Note: The ERD showed 'supervisor_id' in Position, not EmployeeJob.
    // If a supervisor is linked to a specific job assignment, it would be here.
    // Assuming ERD is correct, 'supervisor_id' in Position refers to the position's supervisor.

    public EmployeeJob_dto() {
    }

    public EmployeeJob_dto(int employeeJobId, int employeeId, int positionId, LocalDate dateHired, double salary, double hourRate, LocalDate effectiveDate) {
        this.employeeJobId = employeeJobId;
        this.employeeId = employeeId;
        this.positionId = positionId;
        this.dateHired = dateHired;
        this.salary = salary;
        this.hourRate = hourRate;
        this.effectiveDate = effectiveDate;
    }

    // Getters
    public int getEmployeeJobId() {
        return employeeJobId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getPositionId() {
        return positionId;
    }

    public LocalDate getDateHired() {
        return dateHired;
    }

    public double getSalary() {
        return salary;
    }

    public double getHourRate() {
        return hourRate;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    // Setters
    public void setEmployeeJobId(int employeeJobId) {
        this.employeeJobId = employeeJobId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }

    public void setDateHired(LocalDate dateHired) {
        this.dateHired = dateHired;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setHourRate(double hourRate) {
        this.hourRate = hourRate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeJob_dto that = (EmployeeJob_dto) o;
        return employeeJobId == that.employeeJobId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeJobId);
    }

    @Override
    public String toString() {
        return "EmployeeJob_dto{" +
               "employeeJobId=" + employeeJobId +
               ", employeeId=" + employeeId +
               ", positionId=" + positionId +
               ", dateHired=" + dateHired +
               ", salary=" + salary +
               ", hourRate=" + hourRate +
               ", effectiveDate=" + effectiveDate +
               '}';
    }
}