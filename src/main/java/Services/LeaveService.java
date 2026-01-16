// **Services/LeaveService.java**

package Services;

import Components.Leaves_dto;
import Components.LeaveStatus_dto;
import DAO.LeaveRequestDAO;
import DAO.LeaveStatusDAO;
import DAO.EmployeeDAO; // Import EmployeeDAO
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class LeaveService {

    private final LeaveRequestDAO leaveRequestDAO;
    private final LeaveStatusDAO leaveStatusDAO;
    private final EmployeeDAO employeeDAO; // Add EmployeeDAO

    public LeaveService() {
        this.leaveRequestDAO = new LeaveRequestDAO();
        this.leaveStatusDAO = new LeaveStatusDAO();
        this.employeeDAO = new EmployeeDAO(); // Initialize EmployeeDAO
    }

    // Employee-facing methods
    public int requestLeave(int employeeId, String leaveType, LocalDate startDate, LocalDate endDate, String reason) throws SQLException, IllegalArgumentException {
        // Basic validation
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and End date cannot be empty.");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date.");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Leave start date cannot be in the past.");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Reason for leave cannot be empty.");
        }
        if (leaveType == null || leaveType.trim().isEmpty()) {
            throw new IllegalArgumentException("Leave type cannot be empty.");
        }

        // Get the 'Pending' status ID
        Optional<LeaveStatus_dto> pendingStatus = leaveStatusDAO.getLeaveStatusByName("Pending");
        if (!pendingStatus.isPresent()) {
            throw new SQLException("Leave status 'Pending' not found in database. Please configure LeaveStatus table.");
        }
        int pendingStatusId = pendingStatus.get().getLeaveStatusId();

        Leaves_dto newLeave = new Leaves_dto();
        newLeave.setEmployeeId(employeeId);
        newLeave.setLeaveStatusId(pendingStatusId);
        newLeave.setLeaveType(leaveType);
        newLeave.setStartDate(startDate);
        newLeave.setEndDate(endDate);
        newLeave.setReason(reason);

        return leaveRequestDAO.addLeave(newLeave);
    }

    public boolean cancelLeave(int leaveId, int employeeId) throws SQLException, IllegalArgumentException {
        // Retrieve the leave request to ensure it belongs to the employee and is in a cancellable status
        Optional<Leaves_dto> leaveOpt = leaveRequestDAO.getLeaveById(leaveId);
        if (!leaveOpt.isPresent()) {
            throw new IllegalArgumentException("Leave request not found.");
        }
        Leaves_dto leaveToCancel = leaveOpt.get();

        if (leaveToCancel.getEmployeeId() != employeeId) {
            throw new IllegalArgumentException("You are not authorized to cancel this leave request.");
        }

        Optional<LeaveStatus_dto> cancelledStatus = leaveStatusDAO.getLeaveStatusByName("Cancelled");
        if (!cancelledStatus.isPresent()) {
            throw new SQLException("Leave status 'Cancelled' not found in database. Please configure LeaveStatus table.");
        }

        // Only allow cancellation if status is Pending
        // Per your request, if "Approved" can also be cancelled, keep || "Approved"
        // I'll assume only Pending can be cancelled by employee based on typical flow
        Optional<LeaveStatus_dto> currentStatus = leaveStatusDAO.getLeaveStatusById(leaveToCancel.getLeaveStatusId());
        if (currentStatus.isPresent()) {
            String statusName = currentStatus.get().getUniqueLeaveStatusName();
            if ("Pending".equalsIgnoreCase(statusName)) { // Changed to only allow cancellation of Pending
                leaveToCancel.setLeaveStatusId(cancelledStatus.get().getLeaveStatusId());
                // Optionally update reason if it's a cancellation
                // leaveToCancel.setReason("Cancelled by employee: " + leaveToCancel.getReason());
                return leaveRequestDAO.updateLeave(leaveToCancel);
            } else {
                throw new IllegalArgumentException("Cannot cancel leave request with status: " + statusName + ". Only 'Pending' leaves can be cancelled.");
            }
        } else {
            throw new SQLException("Current leave status not found for leave ID: " + leaveId);
        }
    }

    public List<Leaves_dto> getEmployeeLeaveHistory(int employeeId) throws SQLException {
        return leaveRequestDAO.getLeavesByEmployeeId(employeeId);
    }

    // Admin-facing methods
    public List<Leaves_dto> getAllPendingLeaveRequests() throws SQLException {
        return leaveRequestDAO.getPendingLeavesForAdmin();
    }

    public List<Leaves_dto> getAllLeaveRequestsWithDetails() throws SQLException {
        // This method will now fetch details including employee names
        return leaveRequestDAO.getAllLeavesWithDetails();
    }

    public List<Leaves_dto> searchAllLeaveRequests(String searchTerm) throws SQLException {
        return leaveRequestDAO.searchLeavesWithDetails(searchTerm);
    }

    public boolean updateLeaveStatus(int leaveId, String newStatusName, String reason) throws SQLException, IllegalArgumentException {
        Optional<Leaves_dto> leaveOpt = leaveRequestDAO.getLeaveById(leaveId);
        if (!leaveOpt.isPresent()) {
            throw new IllegalArgumentException("Leave request not found for ID: " + leaveId);
        }
        Leaves_dto leaveToUpdate = leaveOpt.get();

        Optional<LeaveStatus_dto> targetStatus = leaveStatusDAO.getLeaveStatusByName(newStatusName);
        if (!targetStatus.isPresent()) {
            throw new IllegalArgumentException("Invalid leave status: " + newStatusName);
        }

        // Admin can update the reason, especially for rejection or approval notes
        if (reason != null) { // Allow empty string for reason if admin clears it
            leaveToUpdate.setReason(reason.trim()); // Trim whitespace
        }


        leaveToUpdate.setLeaveStatusId(targetStatus.get().getLeaveStatusId());
        return leaveRequestDAO.updateLeave(leaveToUpdate);
    }

    public boolean deleteLeaveRequest(int leaveId) throws SQLException, IllegalArgumentException {
        // Optional: Add logic to prevent deletion of 'Approved' or 'Taken' leaves
        // For example:
        Optional<Leaves_dto> leaveOpt = leaveRequestDAO.getLeaveById(leaveId);
        if (!leaveOpt.isPresent()) {
            throw new IllegalArgumentException("Leave request not found for ID: " + leaveId);
        }
        Leaves_dto leaveToDelete = leaveOpt.get();
        String currentStatusName = getLeaveStatusNameById(leaveToDelete.getLeaveStatusId());

        // Example business rule: Only allow deletion if Pending or Rejected
        if ("Pending".equalsIgnoreCase(currentStatusName) || "Rejected".equalsIgnoreCase(currentStatusName) || "Cancelled".equalsIgnoreCase(currentStatusName)) {
            return leaveRequestDAO.deleteLeave(leaveId);
        } else {
            throw new IllegalArgumentException("Cannot delete leave request with status: " + currentStatusName + ". Only 'Pending', 'Rejected', or 'Cancelled' leaves can be deleted.");
        }
    }

    // Helper to get leave status name by ID
    public String getLeaveStatusNameById(int statusId) throws SQLException {
        return leaveStatusDAO.getLeaveStatusById(statusId)
                                .map(LeaveStatus_dto::getUniqueLeaveStatusName)
                                .orElse("Unknown Status");
    }

    // Helper to get employee name from ID (for Admin GUI display)
    public String getEmployeeName(int employeeId) throws SQLException {
        Components.Employee_dto employee = employeeDAO.getEmployeeById1(employeeId);
        if (employee != null) {
            return employee.getFirstName() + " " + employee.getLastName();
        }
        return "N/A";
    }
    
    public List<Components.LeaveStatus_dto> getAllLeaveStatuses() throws SQLException {
    return leaveStatusDAO.getAllLeaveStatuses();
}
}