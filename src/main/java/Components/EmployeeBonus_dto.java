package Components;

import java.time.LocalDate; // For paying_date
import java.util.Objects;

public class EmployeeBonus_dto {
    private int employeeBonusId;
    private int employeeId; // FK: Links to Employee_dto
    private int bonusId; // FK: Links to Bonus_dto
    private double amountPaid; // Corresponds to amount_paid
    private LocalDate payingDate; // Corresponds to paying_date

    public EmployeeBonus_dto() {
    }

    public EmployeeBonus_dto(int employeeBonusId, int employeeId, int bonusId, double amountPaid, LocalDate payingDate) {
        this.employeeBonusId = employeeBonusId;
        this.employeeId = employeeId;
        this.bonusId = bonusId;
        this.amountPaid = amountPaid;
        this.payingDate = payingDate;
    }

    // Getters
    public int getEmployeeBonusId() {
        return employeeBonusId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getBonusId() {
        return bonusId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public LocalDate getPayingDate() {
        return payingDate;
    }

    // Setters
    public void setEmployeeBonusId(int employeeBonusId) {
        this.employeeBonusId = employeeBonusId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setBonusId(int bonusId) {
        this.bonusId = bonusId;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setPayingDate(LocalDate payingDate) {
        this.payingDate = payingDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeBonus_dto that = (EmployeeBonus_dto) o;
        return employeeBonusId == that.employeeBonusId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeBonusId);
    }

    @Override
    public String toString() {
        return "EmployeeBonus_dto{" +
               "employeeBonusId=" + employeeBonusId +
               ", employeeId=" + employeeId +
               ", bonusId=" + bonusId +
               ", amountPaid=" + amountPaid +
               ", payingDate=" + payingDate +
               '}';
    }
}