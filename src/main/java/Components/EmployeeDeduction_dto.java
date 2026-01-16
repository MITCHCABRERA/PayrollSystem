package Components;

import java.util.Objects;

public class EmployeeDeduction_dto {
    private int employeeDeductionId;
    private int employeeId; // FK: Links to Employee_dto
    private int deductionId; // FK: Links to Deduction_dto
    private double amount;

    public EmployeeDeduction_dto() {
    }

    public EmployeeDeduction_dto(int employeeDeductionId, int employeeId, int deductionId, double amount) {
        this.employeeDeductionId = employeeDeductionId;
        this.employeeId = employeeId;
        this.deductionId = deductionId;
        this.amount = amount;
    }

    // Getters
    public int getEmployeeDeductionId() {
        return employeeDeductionId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getDeductionId() {
        return deductionId;
    }

    public double getAmount() {
        return amount;
    }

    // Setters
    public void setEmployeeDeductionId(int employeeDeductionId) {
        this.employeeDeductionId = employeeDeductionId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setDeductionId(int deductionId) {
        this.deductionId = deductionId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeDeduction_dto that = (EmployeeDeduction_dto) o;
        return employeeDeductionId == that.employeeDeductionId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeDeductionId);
    }

    @Override
    public String toString() {
        return "EmployeeDeduction_dto{" +
               "employeeDeductionId=" + employeeDeductionId +
               ", employeeId=" + employeeId +
               ", deductionId=" + deductionId +
               ", amount=" + amount +
               '}';
    }
}