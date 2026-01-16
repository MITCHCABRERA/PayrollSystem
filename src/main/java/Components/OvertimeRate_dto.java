package Components;

import java.math.BigDecimal; // This import is crucial

public class OvertimeRate_dto {
    private int overtimeRateId;
    private int employeeId;
    private BigDecimal overtimeRate;

    public OvertimeRate_dto() {
    }

    public OvertimeRate_dto(int overtimeRateId, int employeeId, BigDecimal overtimeRate) {
        this.overtimeRateId = overtimeRateId;
        this.employeeId = employeeId;
        this.overtimeRate = overtimeRate;
    }

    public OvertimeRate_dto(int employeeId, BigDecimal overtimeRate) {
        this.employeeId = employeeId;
        this.overtimeRate = overtimeRate;
    }

    public int getOvertimeRateId() {
        return overtimeRateId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public BigDecimal getOvertimeRate() {
        return overtimeRate;
    }

    public void setOvertimeRateId(int overtimeRateId) {
        this.overtimeRateId = overtimeRateId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setOvertimeRate(BigDecimal overtimeRate) {
        this.overtimeRate = overtimeRate;
    }

    @Override
    public String toString() {
        return "OvertimeRate_dto{" + // Changed from OvertimeRate to OvertimeRate_dto for consistency
               "overtimeRateId=" + overtimeRateId +
               ", employeeId=" + employeeId +
               ", overtimeRate=" + overtimeRate +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        OvertimeRate_dto that = (OvertimeRate_dto) o; // Changed from OvertimeRate to OvertimeRate_dto

        if (overtimeRateId != that.overtimeRateId) return false;
        if (employeeId != that.employeeId) return false;
        return overtimeRate != null ? overtimeRate.equals(that.overtimeRate) : that.overtimeRate == null;
    }

    @Override
    public int hashCode() {
        int result = overtimeRateId;
        result = 31 * result + employeeId;
        result = 31 * result + (overtimeRate != null ? overtimeRate.hashCode() : 0);
        return result;
    }
}