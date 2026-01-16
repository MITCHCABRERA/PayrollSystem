/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Components.Leaves_dto;
import Services.LeaveService;
import Services.SessionManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import com.toedter.calendar.JDateChooser;
import Components.Employee_dto;

public class Approval_Leave extends javax.swing.JFrame {

    private final LeaveService leaveService;
    private DefaultTableModel tableModel;
    
    public Approval_Leave() {
        initComponents();
        leaveService = new LeaveService();
        initializeTable();
        loadAllLeaveRequests();
        populateLeaveStatusComboBox(); // Populate the status dropdown for admin
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initializeTable() {
        tableModel = new DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "EmpID", "Name", "Status", "Type", "Start Date", "End Date", "Reason"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false // All cells non-editable
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        };
        jTable1.setModel(tableModel);
    }

    private void loadAllLeaveRequests() {
        try {
            // Use the service method that fetches details
            List<Leaves_dto> leaves = leaveService.getAllLeaveRequestsWithDetails();
            tableModel.setRowCount(0); // Clear existing data

            for (Leaves_dto leave : leaves) {
                String employeeName = leaveService.getEmployeeName(leave.getEmployeeId()); // Get name via service
                String statusName = leaveService.getLeaveStatusNameById(leave.getLeaveStatusId());

                tableModel.addRow(new Object[]{
                    leave.getLeavesId(),
                    leave.getEmployeeId(),
                    employeeName, // Employee Name
                    statusName,
                    leave.getLeaveType(),
                    leave.getStartDate(),
                    leave.getEndDate(),
                    leave.getReason()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading leave requests: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Helper method to get employee name by ID (could be in EmployeeDAO or a combined service)
    private String getEmployeeName(int employeeId) {
        try {
            // This might require a new method in EmployeeDAO or fetching the Employee_dto
            // For simplicity, let's assume EmployeeDAO can give us basic employee info
            // If you have a separate EmployeeService, call that.
            return new DAO.EmployeeDAO().getEmployeeById1(employeeId).getFirstName() + " " +
                   new DAO.EmployeeDAO().getEmployeeById1(employeeId).getLastName();
        } catch (SQLException e) {
            System.err.println("Error fetching employee name for ID " + employeeId + ": " + e.getMessage());
            return "N/A";
        }
    }

    private void populateLeaveStatusComboBox() {
    try {
        // Change this line:
        List<Components.LeaveStatus_dto> statuses = leaveService.getAllLeaveStatuses(); // <-- Call the new method in LeaveService

        jComboBox1Status.removeAllItems(); // Clear existing items
        for (Components.LeaveStatus_dto status : statuses) {
            jComboBox1Status.addItem(status.getUniqueLeaveStatusName());
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading leave statuses: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

    private void clearForm() {
        // Reset all editable/displayable fields to a default state
        jTextField3LName.setText(""); // This will hold the last name
        jTextField2FName.setText(""); // This will hold the first name
        jComboBox1LeaveType.setSelectedIndex(0); // Default to first item or ""
        jComboBox1Status.setSelectedIndex(0); // Default to "Pending" or first status
        jDateChooser1LeaveStart.setDate(null);
        jDateChooser1LeaveEnd.setDate(null);
        jTextArea1Description.setText("");
        jTextField4.setText(""); // Clear search field
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLayeredPane1 = new javax.swing.JLayeredPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1_AdminEmployees = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButton5_AdminDashboard = new javax.swing.JButton();
        jButton6_AdminLogout = new javax.swing.JButton();
        jButton7_AdminAprrovals = new javax.swing.JButton();
        jButton8_AdminPayroll = new javax.swing.JButton();
        jButton9_AdminReports = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel15 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jTextField3LName = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jTextField2FName = new javax.swing.JTextField();
        jComboBox1Status = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jComboBox1LeaveType = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jDateChooser1LeaveStart = new com.toedter.calendar.JDateChooser();
        jLabel7 = new javax.swing.JLabel();
        jDateChooser1LeaveEnd = new com.toedter.calendar.JDateChooser();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1Description = new javax.swing.JTextArea();
        jLabel8 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLayeredPane1.setBackground(new java.awt.Color(255, 255, 255));
        jLayeredPane1.setOpaque(true);
        jLayeredPane1.setPreferredSize(new java.awt.Dimension(880, 670));
        jLayeredPane1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("MPH");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, -1, -1));

        jButton1_AdminEmployees.setText("Employees");
        jButton1_AdminEmployees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1_AdminEmployeesActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1_AdminEmployees, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 130, -1));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("MotorPH");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, -1, -1));

        jButton5_AdminDashboard.setText("Dashboard");
        jPanel1.add(jButton5_AdminDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 130, -1));

        jButton6_AdminLogout.setText("Logout");
        jPanel1.add(jButton6_AdminLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 470, 130, -1));

        jButton7_AdminAprrovals.setText("Approvals");
        jPanel1.add(jButton7_AdminAprrovals, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 130, -1));

        jButton8_AdminPayroll.setText("Payroll");
        jPanel1.add(jButton8_AdminPayroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 130, -1));

        jButton9_AdminReports.setText("Reports");
        jPanel1.add(jButton9_AdminReports, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 130, -1));

        jLayeredPane1.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 670));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "EmpID", "Name", "Status", "Type", "Start Date", "End Date", "Reason"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 610, 190));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("Search ID :");
        jPanel4.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 70, -1));

        jTextField4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField4KeyPressed(evt);
            }
        });
        jPanel4.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 60, 160, 20));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("Last Name :");
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 320, 70, -1));

        jTextField3LName.setEditable(false);
        jTextField3LName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField3LNameKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField3LName, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 310, 160, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("First Name :");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 320, 70, -1));

        jTextField2FName.setEditable(false);
        jTextField2FName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2FNameKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField2FName, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 310, 160, 30));

        jComboBox1Status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pending", "Approved", "Rejected", "Cancelled" }));
        jPanel4.add(jComboBox1Status, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 350, 160, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Status :");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 360, -1, -1));

        jComboBox1LeaveType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bereavement", "Sick Leave", "Vacation" }));
        jPanel4.add(jComboBox1LeaveType, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 350, 160, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Leave Type :");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 360, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Start :");
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, 70, -1));
        jPanel4.add(jDateChooser1LeaveStart, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 390, 160, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("End :");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 400, 70, -1));
        jPanel4.add(jDateChooser1LeaveEnd, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 390, 160, 30));

        jTextArea1Description.setEditable(false);
        jTextArea1Description.setColumns(20);
        jTextArea1Description.setRows(5);
        jScrollPane2.setViewportView(jTextArea1Description);

        jPanel4.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 430, 440, 60));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Description :");
        jPanel4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 430, 70, -1));

        jButton7.setBackground(new java.awt.Color(0, 0, 0));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Update");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 520, 110, -1));

        jButton8.setBackground(new java.awt.Color(0, 0, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Clear");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 520, 110, -1));

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Delete");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 520, 110, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Overtime Request List");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 20, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Leave Request List");
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLayeredPane1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 670, 580));

        getContentPane().add(jLayeredPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 880, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1_AdminEmployeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1_AdminEmployeesActionPerformed
        this.hide();
        Employee_CRUD payrollObj = new Employee_CRUD();
        payrollObj.show();
    }//GEN-LAST:event_jButton1_AdminEmployeesActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int row = jTable1.getSelectedRow();
        if (row >= 0) {
            // Retrieve data from the selected row
            int leaveId = (int) tableModel.getValueAt(row, 0);
            // int employeeId = (int) tableModel.getValueAt(row, 1); // Not needed in form directly
            String employeeName = (String) tableModel.getValueAt(row, 2); // Get full name
            String status = (String) tableModel.getValueAt(row, 3);
            String leaveType = (String) tableModel.getValueAt(row, 4);
            LocalDate startDate = (LocalDate) tableModel.getValueAt(row, 5);
            LocalDate endDate = (LocalDate) tableModel.getValueAt(row, 6);
            String reason = (String) tableModel.getValueAt(row, 7);

            // Populate form fields
            // Split employeeName into first and last if needed for separate fields,
            // or just display it in one field like FName if LName is for Leave ID
            // Assuming jTextField3LName is for Last Name and jTextField2FName for First Name based on labels
            // You need to adjust based on how employeeName is formatted (e.g., "First Last")
            String[] nameParts = employeeName.split(" ", 2); // Split once for First and Last
            if (nameParts.length > 1) {
                jTextField2FName.setText(nameParts[0]); // First Name
                jTextField3LName.setText(nameParts[1]); // Last Name
            } else {
                 jTextField2FName.setText(employeeName); // Fallback if only one part
                 jTextField3LName.setText("");
            }
            // Add a hidden field or store the actual leave ID if you're not putting it in a visible text field
            // For now, let's assume you'll use the ID directly from the table or from a hidden field.
            // If you want to put the leaveId in a text field, you'll need to add one.
            // For this example, let's just assume leaveId is obtained from selectedRow again for update/delete.

            jComboBox1LeaveType.setSelectedItem(leaveType);
            jComboBox1Status.setSelectedItem(status);
            jTextArea1Description.setText(reason);

            // Convert LocalDate to java.util.Date for JDateChooser
            if (startDate != null) {
                jDateChooser1LeaveStart.setDate(java.util.Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            } else {
                jDateChooser1LeaveStart.setDate(null);
            }
            if (endDate != null) {
                jDateChooser1LeaveEnd.setDate(java.util.Date.from(endDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            } else {
                jDateChooser1LeaveEnd.setDate(null);
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4KeyPressed
        String searchTerm = jTextField4.getText();
        try {
            List<Leaves_dto> leaves = leaveService.searchAllLeaveRequests(searchTerm);
            tableModel.setRowCount(0); // Clear existing data

            for (Leaves_dto leave : leaves) {
                String employeeName = leaveService.getEmployeeName(leave.getEmployeeId());
                String statusName = leaveService.getLeaveStatusNameById(leave.getLeaveStatusId());

                tableModel.addRow(new Object[]{
                    leave.getLeavesId(),
                    leave.getEmployeeId(),
                    employeeName,
                    statusName,
                    leave.getLeaveType(),
                    leave.getStartDate(),
                    leave.getEndDate(),
                    leave.getReason()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error during search: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_jTextField4KeyPressed

    private void jTextField3LNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField3LNameKeyReleased
        String searchString = jTextField3LName.getText();
        if (!searchString.matches("[a-zA-Z ]*")) {
            JOptionPane.showMessageDialog(null, "Please enter alphabetic characters and spaces only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField3LName.setText(""); // Clear the text field
            return;
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3LNameKeyReleased

    private void jTextField2FNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2FNameKeyReleased
        String searchString = jTextField2FName.getText();
        if (!searchString.matches("[a-zA-Z ]*")) {
            JOptionPane.showMessageDialog(null, "Please enter alphabetic characters and spaces only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField2FName.setText(""); // Clear the text field
            return;
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2FNameKeyReleased

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
    int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a leave request from the table to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int leaveId = (int) tableModel.getValueAt(selectedRow, 0); // Get ID from selected row
            String newStatus = (String) jComboBox1Status.getSelectedItem(); // Get from the correct combo box
            String reason = jTextArea1Description.getText(); // Get reason from text area

            // You might want to prevent updates if dates/type are changed here, as admin primarily updates status.
            // The DTO contains all fields, but only status is expected to change via this UI.
            // If you want to update all fields, you'd retrieve all current form values.
            // For now, we only pass status and reason to the service's update method.

            boolean success = leaveService.updateLeaveStatus(leaveId, newStatus, reason); // Pass reason
            if (success) {
                JOptionPane.showMessageDialog(this, "Leave status updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadAllLeaveRequests(); // Reload table
                clearForm(); // Clear form fields
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update leave status.", "Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error during status update: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        clearForm();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a leave request from the table to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int leaveId = (int) tableModel.getValueAt(selectedRow, 0); // Get Leave ID from the table
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this leave request permanently?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean success = leaveService.deleteLeaveRequest(leaveId); // Call delete service
                if (success) {
                    JOptionPane.showMessageDialog(this, "Leave request deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadAllLeaveRequests(); // Reload table
                    clearForm(); // Clear form fields
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete leave request.", "Deletion Failed", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Deletion Error", JOptionPane.WARNING_MESSAGE);
            }
            catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Database error during deletion: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        this.hide();
        Approval_Overtime payrollObj = new Approval_Overtime();
        payrollObj.show();
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel12MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Approval_Leave.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Approval_Leave.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Approval_Leave.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Approval_Leave.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Approval_Leave().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1_AdminEmployees;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5_AdminDashboard;
    private javax.swing.JButton jButton6_AdminLogout;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton7_AdminAprrovals;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton8_AdminPayroll;
    private javax.swing.JButton jButton9_AdminReports;
    private javax.swing.JComboBox<String> jComboBox1LeaveType;
    private javax.swing.JComboBox<String> jComboBox1Status;
    private com.toedter.calendar.JDateChooser jDateChooser1LeaveEnd;
    private com.toedter.calendar.JDateChooser jDateChooser1LeaveStart;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1Description;
    private javax.swing.JTextField jTextField2FName;
    private javax.swing.JTextField jTextField3LName;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
