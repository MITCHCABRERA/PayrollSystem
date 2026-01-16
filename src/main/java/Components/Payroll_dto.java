package Components;

import java.time.LocalDate;
import java.util.Objects;

public class Payroll_dto {
    private int payrollId;
    private int employeeId; // FK: Links to Employee_dto
    private LocalDate payPeriodStart; // Corresponds to pay_period_start
    private LocalDate payPeriodEnd; // Corresponds to pay_period_end
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;
    private LocalDate paymentDate; // Corresponds to payment_date

    public Payroll_dto() {
    }

    public Payroll_dto(int payrollId, int employeeId, LocalDate payPeriodStart, LocalDate payPeriodEnd, double grossSalary, double totalDeductions, double netSalary, LocalDate paymentDate) {
        this.payrollId = payrollId;
        this.employeeId = employeeId;
        this.payPeriodStart = payPeriodStart;
        this.payPeriodEnd = payPeriodEnd;
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
        this.paymentDate = paymentDate;
    }

    // Getters
    public int getPayrollId() {
        return payrollId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public LocalDate getPayPeriodStart() {
        return payPeriodStart;
    }

    public LocalDate getPayPeriodEnd() {
        return payPeriodEnd;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    // Setters
    public void setPayrollId(int payrollId) {
        this.payrollId = payrollId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setPayPeriodStart(LocalDate payPeriodStart) {
        this.payPeriodStart = payPeriodStart;
    }

    public void setPayPeriodEnd(LocalDate payPeriodEnd) {
        this.payPeriodEnd = payPeriodEnd;
    }

    public void setGrossSalary(double grossSalary) {
        this.grossSalary = grossSalary;
    }

    public void setTotalDeductions(double totalDeductions) {
        this.totalDeductions = totalDeductions;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payroll_dto that = (Payroll_dto) o;
        return payrollId == that.payrollId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(payrollId);
    }

    @Override
    public String toString() {
        return "Payroll_dto{" +
               "payrollId=" + payrollId +
               ", employeeId=" + employeeId +
               ", payPeriodStart=" + payPeriodStart +
               ", payPeriodEnd=" + payPeriodEnd +
               ", grossSalary=" + grossSalary +
               ", totalDeductions=" + totalDeductions +
               ", netSalary=" + netSalary +
               ", paymentDate=" + paymentDate +
               '}';
    }
}