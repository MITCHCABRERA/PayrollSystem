package Components;

import java.time.LocalDateTime; // For timestamp
import java.util.Objects;

public class History_dto {
    private int historyId;
    private int employeeId; // FK: Links to Employee_dto (assuming action_by is an employee_id)
    private int entityId;
    private String entityType;
    private int actionBy; // Assuming this is also an employee_id, could be a separate user ID
    private String actionType;
    private LocalDateTime timestamp;
    private String oldValue; // Storing as String, consider JSON or specific types if complex
    private String newValue; // Storing as String, consider JSON or specific types if complex

    public History_dto() {
    }

    public History_dto(int historyId, int employeeId, int entityId, String entityType, int actionBy, String actionType, LocalDateTime timestamp, String oldValue, String newValue) {
        this.historyId = historyId;
        this.employeeId = employeeId;
        this.entityId = entityId;
        this.entityType = entityType;
        this.actionBy = actionBy;
        this.actionType = actionType;
        this.timestamp = timestamp;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    // Getters
    public int getHistoryId() {
        return historyId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getEntityId() {
        return entityId;
    }

    public String getEntityType() {
        return entityType;
    }

    public int getActionBy() {
        return actionBy;
    }

    public String getActionType() {
        return actionType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getOldValue() {
        return oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    // Setters
    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEntityId(int entityId) {
        this.entityId = entityId;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setActionBy(int actionBy) {
        this.actionBy = actionBy;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        History_dto that = (History_dto) o;
        return historyId == that.historyId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(historyId);
    }

    @Override
    public String toString() {
        return "History_dto{" +
               "historyId=" + historyId +
               ", employeeId=" + employeeId +
               ", entityId=" + entityId +
               ", entityType='" + entityType + '\'' +
               ", actionBy=" + actionBy +
               ", actionType='" + actionType + '\'' +
               ", timestamp=" + timestamp +
               ", oldValue='" + oldValue + '\'' +
               ", newValue='" + newValue + '\'' +
               '}';
    }
}