package Components;

import java.util.Objects;

public class BankDetail_dto {
    private int bankDetailId;
    private int employeeId; // FK: Links to Employee_dto
    private String bankName;
    private String accountNumber; // Renamed from unique_account_number for consistency
    private String branchName;

    public BankDetail_dto() {
    }

    public BankDetail_dto(int bankDetailId, int employeeId, String bankName, String accountNumber, String branchName) {
        this.bankDetailId = bankDetailId;
        this.employeeId = employeeId;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.branchName = branchName;
    }

    // Getters
    public int getBankDetailId() {
        return bankDetailId;
    }

    public int getBankEmployeeId() {
        return employeeId;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBranchName() {
        return branchName;
    }

    // Setters
    public void setBankDetailId(int bankDetailId) {
        this.bankDetailId = bankDetailId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankDetail_dto that = (BankDetail_dto) o;
        return bankDetailId == that.bankDetailId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bankDetailId);
    }

    @Override
    public String toString() {
        return "BankDetail_dto{" +
               "bankDetailId=" + bankDetailId +
               ", employeeId=" + employeeId +
               ", bankName='" + bankName + '\'' +
               ", accountNumber='" + accountNumber + '\'' +
               ", branchName='" + branchName + '\'' +
               '}';
    }
}