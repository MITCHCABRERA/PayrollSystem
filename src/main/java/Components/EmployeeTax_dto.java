package Components;

import java.util.Objects;

public class EmployeeTax_dto {
    private int employeeTaxId;
    private int employeeId; // FK: Links to Employee_dto
    private int taxId; // FK: Links to Tax_dto
    private double amount;

    public EmployeeTax_dto() {
    }

    public EmployeeTax_dto(int employeeTaxId, int employeeId, int taxId, double amount) {
        this.employeeTaxId = employeeTaxId;
        this.employeeId = employeeId;
        this.taxId = taxId;
        this.amount = amount;
    }

    // Getters
    public int getEmployeeTaxId() {
        return employeeTaxId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getTaxId() {
        return taxId;
    }

    public double getAmount() {
        return amount;
    }

    // Setters
    public void setEmployeeTaxId(int employeeTaxId) {
        this.employeeTaxId = employeeTaxId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setTaxId(int taxId) {
        this.taxId = taxId;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeTax_dto that = (EmployeeTax_dto) o;
        return employeeTaxId == that.employeeTaxId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeTaxId);
    }

    @Override
    public String toString() {
        return "EmployeeTax_dto{" +
               "employeeTaxId=" + employeeTaxId +
               ", employeeId=" + employeeId +
               ", taxId=" + taxId +
               ", amount=" + amount +
               '}';
    }
}