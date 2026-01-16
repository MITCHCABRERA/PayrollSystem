package Components;

import java.util.Objects;

public class EmployeeAllowance_dto {
    private int employeeAllowanceId;
    private int employeeId; // FK: Links to Employee_dto
    private int allowanceId; // FK: Links to Allowance_dto
    private double amount;

    public EmployeeAllowance_dto() {
    }

    public EmployeeAllowance_dto(int employeeAllowanceId, int employeeId, int allowanceId, double amount) {
        this.employeeAllowanceId = employeeAllowanceId;
        this.employeeId = employeeId;
        this.allowanceId = allowanceId;
        this.amount = amount;
    }

    // Getters
    public int getEmployeeAllowanceId() {
        return employeeAllowanceId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getAllowanceId() {
        return allowanceId;
    }

    public double getAmount() {
        return amount;
    }

    // Setters
    public void setEmployeeAllowanceId(int employeeAllowanceId) {
        this.employeeAllowanceId = employeeAllowanceId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setAllowanceId(int allowanceId) {
        this.allowanceId = allowanceId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeAllowance_dto that = (EmployeeAllowance_dto) o;
        return employeeAllowanceId == that.employeeAllowanceId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeAllowanceId);
    }

    @Override
    public String toString() {
        return "EmployeeAllowance_dto{" +
               "employeeAllowanceId=" + employeeAllowanceId +
               ", employeeId=" + employeeId +
               ", allowanceId=" + allowanceId +
               ", amount=" + amount +
               '}';
    }
}