package Components;

import java.util.Objects;

public class Bonus_dto {
    private int bonusId;
    private String uniqueBonusName; // Corresponds to unique_bonus_name
    private String type;
    private double amount; // Using double for currency values

    public Bonus_dto() {
    }

    public Bonus_dto(int bonusId, String uniqueBonusName, String type, double amount) {
        this.bonusId = bonusId;
        this.uniqueBonusName = uniqueBonusName;
        this.type = type;
        this.amount = amount;
    }

    // Getters
    public int getBonusId() {
        return bonusId;
    }

    public String getUniqueBonusName() {
        return uniqueBonusName;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    // Setters
    public void setBonusId(int bonusId) {
        this.bonusId = bonusId;
    }

    public void setUniqueBonusName(String uniqueBonusName) {
        this.uniqueBonusName = uniqueBonusName;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bonus_dto bonus_dto = (Bonus_dto) o;
        return bonusId == bonus_dto.bonusId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bonusId);
    }

    @Override
    public String toString() {
        return "Bonus_dto{" +
               "bonusId=" + bonusId +
               ", uniqueBonusName='" + uniqueBonusName + '\'' +
               ", type='" + type + '\'' +
               ", amount=" + amount +
               '}';
    }
}