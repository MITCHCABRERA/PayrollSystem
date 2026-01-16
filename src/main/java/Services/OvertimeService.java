package Services;

import Components.Overtime_dto;
import Components.OvertimeStatus_dto;
import DAO.OvertimeRequestDAO;
import DAO.OvertimeStatusDAO;
import DAO.EmployeeDAO; // Assuming you have an EmployeeDAO to get employee names
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.swing.JOptionPane; // For simple validation messages

public class OvertimeService {
    private OvertimeRequestDAO overtimeRequestDAO;
    private OvertimeStatusDAO overtimeStatusDAO;
    private EmployeeDAO employeeDAO; // To fetch employee names

    public OvertimeService() {
        this.overtimeRequestDAO = new OvertimeRequestDAO();
        this.overtimeStatusDAO = new OvertimeStatusDAO();
        this.employeeDAO = new EmployeeDAO(); // Initialize your EmployeeDAO
    }

    // Method for Employee to request overtime
    public int requestOvertime(int employeeId, LocalDate overtimeDate, double overtimeHours, String reason) throws SQLException {
        // Basic validation
        if (overtimeDate == null) {
            throw new IllegalArgumentException("Overtime date cannot be empty.");
        }
        if (overtimeHours <= 0) {
            throw new IllegalArgumentException("Overtime hours must be greater than 0.");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Reason for overtime cannot be empty.");
        }

        // Default status for new requests is "Pending"
        String defaultStatus = "Pending";

        // Fetch overtime rate for the employee
        double overtimeRate = employeeDAO.getHourlyRateForEmployee(employeeId); // Assuming EmployeeDAO has this method
        if (overtimeRate == 0) {
            throw new IllegalArgumentException("Overtime rate not found for employee. Cannot submit request.");
        }

        Overtime_dto newOvertime = new Overtime_dto(employeeId, defaultStatus, overtimeDate, overtimeHours, overtimeRate, reason);

        return overtimeRequestDAO.addOvertime(newOvertime);
    }

    // Method for Employee to cancel their own pending overtime request
    public boolean cancelOvertimeRequest(int overtimeId, int employeeId) throws SQLException {
        Overtime_dto overtime = overtimeRequestDAO.getOvertimeById(overtimeId)
                                                .orElseThrow(() -> new IllegalArgumentException("Overtime request not found."));

        if (overtime.getEmployeeId() != employeeId) {
            throw new IllegalArgumentException("You are not authorized to cancel this request.");
        }

        if (!overtime.getOvertimeStatus().equalsIgnoreCase("Pending")) {
            throw new IllegalArgumentException("Only 'Pending' overtime requests can be cancelled.");
        }

        // Update the status to "Cancelled"
        overtime.setOvertimeStatus("Cancelled");
        overtime.setReason("Cancelled by employee."); // Optional: update reason for audit trail

        return overtimeRequestDAO.updateOvertime(overtime);
    }


    // Method for Admin to update overtime status
    public boolean updateOvertimeStatus(int overtimeId, String newStatus, String reason) throws SQLException {
        // Validate newStatus against available statuses
        Optional<OvertimeStatus_dto> statusDto = overtimeStatusDAO.getOvertimeStatusByName(newStatus);
        if (statusDto.isEmpty()) {
            throw new IllegalArgumentException("Invalid overtime status: " + newStatus);
        }

        Optional<Overtime_dto> existingOvertimeOpt = overtimeRequestDAO.getOvertimeById(overtimeId);
        if (existingOvertimeOpt.isEmpty()) {
            throw new IllegalArgumentException("Overtime request with ID " + overtimeId + " not found.");
        }

        Overtime_dto existingOvertime = existingOvertimeOpt.get();
        existingOvertime.setOvertimeStatus(newStatus);
        // Optionally update reason if provided for status change
        if (reason != null && !reason.trim().isEmpty()) {
            existingOvertime.setReason(reason);
        }

        return overtimeRequestDAO.updateOvertime(existingOvertime);
    }

    // Method for Admin to delete overtime record
    public boolean deleteOvertimeRequest(int overtimeId) throws SQLException {
        return overtimeRequestDAO.deleteOvertime(overtimeId);
    }

    // Method to get all overtime requests for a specific employee (for employee UI)
    public List<Overtime_dto> getEmployeeOvertimeHistory(int employeeId) throws SQLException {
        return overtimeRequestDAO.getOvertimeByEmployeeId(employeeId);
    }

    // Method to get all overtime requests with employee details for Admin UI
    public List<Overtime_dto> getAllOvertimeRequestsForAdmin() throws SQLException {
        // The DAO method `getAllOvertimeRequestsWithDetails` already performs the join.
        // We just need to ensure it correctly maps to the Overtime_dto (now with name fields).
        List<Overtime_dto> requests = overtimeRequestDAO.getAllOvertimeRequestsWithDetails();

        // The DAO's mapResultSetToOvertimeDtoWithEmployeeAndStatus must be updated
        // to populate employeeFirstName and employeeLastName fields in Overtime_dto.
        // If not, you'd need to fetch employee names here.
        return requests;
    }

    // Method to search overtime requests for Admin UI
    public List<Overtime_dto> searchAllOvertimeRequests(String searchTerm) throws SQLException {
        return overtimeRequestDAO.searchOvertimeRequestsWithDetails(searchTerm);
    }

    // Helper to get employee full name (if not directly in Overtime_dto)
    public String getEmployeeName(int employeeId) throws SQLException {
        return employeeDAO.getEmployeeFullName(employeeId); // Assuming EmployeeDAO has this method
    }

    // Helper to get overtime status name by ID (if needed, though DAO already handles mapping names)
    public String getOvertimeStatusNameById(int statusId) throws SQLException {
        return overtimeStatusDAO.getOvertimeStatusById(statusId)
                                .map(OvertimeStatus_dto::getUniqueOvertimeStatusName)
                                .orElse("Unknown Status");
    }

    // Helper to get all overtime statuses (for dropdowns)
    public List<String> getAllOvertimeStatusNames() throws SQLException {
        return overtimeStatusDAO.getAllOvertimeStatuses().stream()
                .map(OvertimeStatus_dto::getUniqueOvertimeStatusName)
                .collect(Collectors.toList());
    }

}