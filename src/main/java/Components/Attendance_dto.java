package Components;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime; // For create_at_time and update_at_time
import java.util.Objects;

public class Attendance_dto {
    private int attendanceId;
    private int employeeId; // FK: Links to Employee_dto
    private LocalDate date;
    private LocalTime timeIn;
    private LocalTime timeOut;
    private LocalDateTime createAtTime;
    private LocalDateTime updateAtTime;

    public Attendance_dto() {
    }

    public Attendance_dto(int attendanceId, int employeeId, LocalDate date, LocalTime timeIn, LocalTime timeOut, LocalDateTime createAtTime, LocalDateTime updateAtTime) {
        this.attendanceId = attendanceId;
        this.employeeId = employeeId;
        this.date = date;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
        this.createAtTime = createAtTime;
        this.updateAtTime = updateAtTime;
    }

    // Getters
    public int getAttendanceId() {
        return attendanceId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTimeIn() {
        return timeIn;
    }

    public LocalTime getTimeOut() {
        return timeOut;
    }

    public LocalDateTime getCreateAtTime() {
        return createAtTime;
    }

    public LocalDateTime getUpdateAtTime() {
        return updateAtTime;
    }

    // Setters
    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTimeIn(LocalTime timeIn) {
        this.timeIn = timeIn;
    }

    public void setTimeOut(LocalTime timeOut) {
        this.timeOut = timeOut;
    }

    public void setCreateAtTime(LocalDateTime createAtTime) {
        this.createAtTime = createAtTime;
    }

    public void setUpdateAtTime(LocalDateTime updateAtTime) {
        this.updateAtTime = updateAtTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Attendance_dto that = (Attendance_dto) o;
        return attendanceId == that.attendanceId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(attendanceId);
    }

    @Override
    public String toString() {
        return "Attendance_dto{" +
               "attendanceId=" + attendanceId +
               ", employeeId=" + employeeId +
               ", date=" + date +
               ", timeIn=" + timeIn +
               ", timeOut=" + timeOut +
               ", createAtTime=" + createAtTime +
               ", updateAtTime=" + updateAtTime +
               '}';
    }
}