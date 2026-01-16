package Components;

import java.util.Objects;

public class Deduction_dto {
    private int deductionId;
    private String uniqueDeductionType; // Corresponds to unique_deduction_type
    private String description;
    private double amount; // Using double for currency values

    public Deduction_dto() {
    }

    public Deduction_dto(int deductionId, String uniqueDeductionType, String description, double amount) {
        this.deductionId = deductionId;
        this.uniqueDeductionType = uniqueDeductionType;
        this.description = description;
        this.amount = amount;
    }

    // Getters
    public int getDeductionId() {
        return deductionId;
    }

    public String getUniqueDeductionType() {
        return uniqueDeductionType;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    // Setters
    public void setDeductionId(int deductionId) {
        this.deductionId = deductionId;
    }

    public void setUniqueDeductionType(String uniqueDeductionType) {
        this.uniqueDeductionType = uniqueDeductionType;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Deduction_dto that = (Deduction_dto) o;
        return deductionId == that.deductionId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(deductionId);
    }

    @Override
    public String toString() {
        return "Deduction_dto{" +
               "deductionId=" + deductionId +
               ", uniqueDeductionType='" + uniqueDeductionType + '\'' +
               ", description='" + description + '\'' +
               ", amount=" + amount +
               '}';
    }
}