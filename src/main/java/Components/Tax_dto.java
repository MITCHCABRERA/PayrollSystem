package Components;

import java.util.Objects;

public class Tax_dto {
    private int taxId;
    private String uniqueTaxName; // Corresponds to unique_tax_name
    private String type;
    private double rate; // Using double for rate

    public Tax_dto() {
    }

    public Tax_dto(int taxId, String uniqueTaxName, String type, double rate) {
        this.taxId = taxId;
        this.uniqueTaxName = uniqueTaxName;
        this.type = type;
        this.rate = rate;
    }

    // Getters
    public int getTaxId() {
        return taxId;
    }

    public String getUniqueTaxName() {
        return uniqueTaxName;
    }

    public String getType() {
        return type;
    }

    public double getRate() {
        return rate;
    }

    // Setters
    public void setTaxId(int taxId) {
        this.taxId = taxId;
    }

    public void setUniqueTaxName(String uniqueTaxName) {
        this.uniqueTaxName = uniqueTaxName;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tax_dto tax_dto = (Tax_dto) o;
        return taxId == tax_dto.taxId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(taxId);
    }

    @Override
    public String toString() {
        return "Tax_dto{" +
               "taxId=" + taxId +
               ", uniqueTaxName='" + uniqueTaxName + '\'' +
               ", type='" + type + '\'' +
               ", rate=" + rate +
               '}';
    }
}