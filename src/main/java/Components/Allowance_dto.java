package Components;

import java.util.Objects;

public class Allowance_dto {
    private int allowanceId;
    private String uniqueAllowanceType; // Corresponds to unique_allowance_type
    private String description;
    private double amount; // Using double for currency values

    public Allowance_dto() {
    }

    public Allowance_dto(int allowanceId, String uniqueAllowanceType, String description, double amount) {
        this.allowanceId = allowanceId;
        this.uniqueAllowanceType = uniqueAllowanceType;
        this.description = description;
        this.amount = amount;
    }

    // Getters
    public int getAllowanceId() {
        return allowanceId;
    }

    public String getUniqueAllowanceType() {
        return uniqueAllowanceType;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    // Setters
    public void setAllowanceId(int allowanceId) {
        this.allowanceId = allowanceId;
    }

    public void setUniqueAllowanceType(String uniqueAllowanceType) {
        this.uniqueAllowanceType = uniqueAllowanceType;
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
        Allowance_dto that = (Allowance_dto) o;
        return allowanceId == that.allowanceId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowanceId);
    }

    @Override
    public String toString() {
        return "Allowance_dto{" +
               "allowanceId=" + allowanceId +
               ", uniqueAllowanceType='" + uniqueAllowanceType + '\'' +
               ", description='" + description + '\'' +
               ", amount=" + amount +
               '}';
    }
}