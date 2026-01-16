/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Components.Employee_dto;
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


public class Leave_Employee extends javax.swing.JFrame {

    private final LeaveService leaveService;
    private DefaultTableModel tableModel;
    
    public Leave_Employee() {
        initComponents();
        leaveService = new LeaveService();
        initializeTable();
        loadEmployeeLeaveHistory();
        //displayEmployeeDetails();
        setLocationRelativeTo(null);
        setResizable(false);
    }
/*
    private void displayEmployeeDetails() {
        Employee_dto currentUser = SessionManager.getCurrentUser();
        if (currentUser != null) {
            jTextField3LName.setText(currentUser.getLastName());
            jTextField2FName.setText(currentUser.getFirstName());
            // Assuming Approver is fetched from a different table or logic, for now set as empty or default
            jTextField1Approver.setText(""); // Admin might be the approver, so this field might be read-only or derived
        } else {
            JOptionPane.showMessageDialog(this, "No employee session found. Please log in.", "Session Error", JOptionPane.ERROR_MESSAGE);
            // Consider redirecting to login page
        }
    }*/

    private void initializeTable() {
        // Update the table model to match the columns shown in the GUI image and what we fetch
        tableModel = new DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "Status", "Type", "Start Date", "End Date", "Reason" // Changed from original C# design for clarity
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false // All cells non-editable
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        };
        jTable1.setModel(tableModel);
    }

    private void loadEmployeeLeaveHistory() {
        Employee_dto currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Cannot load leave history: No user logged in.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            List<Leaves_dto> leaves = leaveService.getEmployeeLeaveHistory(currentUser.getEmployeeId());
            tableModel.setRowCount(0); // Clear existing data

            for (Leaves_dto leave : leaves) {
                // Fetch leave status name from ID
                String statusName = leaveService.getLeaveStatusNameById(leave.getLeaveStatusId());

                tableModel.addRow(new Object[]{
                    leave.getLeavesId(),
                    statusName,
                    leave.getLeaveType(),
                    leave.getStartDate(),
                    leave.getEndDate(),
                    leave.getReason()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading leave history: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearForm() {
        // jTextField3LName.setText(""); // Keep employee details as they are from session
        // jTextField2FName.setText("");
        jComboBox1LeaveType.setSelectedIndex(0);
        jDateChooser1LeaveStart.setDate(null);
        jDateChooser1LeaveEnd.setDate(null);
        jTextArea1Description.setText("");
        // jTextField1Approver.setText("");
       
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BG = new javax.swing.JLayeredPane();
        jButton5_EmpDashboard = new javax.swing.JButton();
        jButton1_EmpDetails = new javax.swing.JButton();
        jButton7_EmpLeave = new javax.swing.JButton();
        jButton8_EmpPayslip = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton6_EmpLogout = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jComboBox1LeaveType = new javax.swing.JComboBox<>();
        jDateChooser1LeaveEnd = new com.toedter.calendar.JDateChooser();
        jDateChooser1LeaveStart = new com.toedter.calendar.JDateChooser();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1Description = new javax.swing.JTextArea();
        jLabel8 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BG.setBackground(new java.awt.Color(255, 255, 255));
        BG.setOpaque(true);
        BG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton5_EmpDashboard.setText("Dashboard");
        jButton5_EmpDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5_EmpDashboardActionPerformed(evt);
            }
        });
        BG.add(jButton5_EmpDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 130, -1));

        jButton1_EmpDetails.setText("Employee Details");
        BG.add(jButton1_EmpDetails, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 130, -1));

        jButton7_EmpLeave.setText("Requests");
        BG.add(jButton7_EmpLeave, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 130, -1));

        jButton8_EmpPayslip.setText("Payslip");
        BG.add(jButton8_EmpPayslip, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 130, -1));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("MotorPH");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, -1, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("MPH");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, -1, -1));

        jButton6_EmpLogout.setText("Logout");
        jPanel1.add(jButton6_EmpLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 470, 130, -1));

        BG.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 620));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Leave Request List :");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 180, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Start :");
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 70, -1));

        jComboBox1LeaveType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bereavement", "Sick Leave", "Vacation" }));
        jPanel4.add(jComboBox1LeaveType, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 310, 190, 30));
        jPanel4.add(jDateChooser1LeaveEnd, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 390, 190, 30));
        jPanel4.add(jDateChooser1LeaveStart, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 350, 190, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("End :");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, 70, -1));

        jTextArea1Description.setColumns(20);
        jTextArea1Description.setRows(5);
        jScrollPane1.setViewportView(jTextArea1Description);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 430, 370, 100));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Reason :");
        jPanel4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 70, -1));

        jButton2.setBackground(new java.awt.Color(0, 0, 0));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Cancel");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 120, 100, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Status", "Type", "Start Date", "End Date", "Reason"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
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
        jScrollPane2.setViewportView(jTable1);

        jPanel4.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 600, 80));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Leave Type :");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, -1, -1));

        jButton3.setBackground(new java.awt.Color(0, 0, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Submit");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 540, 100, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Overtime Request Form");
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 280, -1, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("Overtime Request List :");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 180, -1));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Status", "Type", "Start Date", "End Date", "Reason"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTable2);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 600, 80));

        jButton4.setBackground(new java.awt.Color(0, 0, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Cancel");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 270, 100, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setText("Leave Request Form");
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, -1, -1));

        BG.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 670, 580));

        getContentPane().add(BG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 880, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5_EmpDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5_EmpDashboardActionPerformed
        this.hide();
        Dashboard_Employeee payrollObj = new Dashboard_Employeee();
        payrollObj.show();
    }//GEN-LAST:event_jButton5_EmpDashboardActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a leave request from the table to cancel.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int leaveId = (int) tableModel.getValueAt(selectedRow, 0); // Get Leave ID from the first column
        Employee_dto currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Session expired. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this leave request?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean success = leaveService.cancelLeave(leaveId, currentUser.getEmployeeId());
                if (success) {
                    JOptionPane.showMessageDialog(this, "Leave request cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadEmployeeLeaveHistory(); // Reload table
                    clearForm(); // Clear form fields
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to cancel leave request. It might already be processed or not cancellable.", "Cancellation Failed", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Database error during cancellation: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int row = jTable1.getSelectedRow();
        if (row >= 0) {
            // Retrieve data from the selected row
            int leaveId = (int) tableModel.getValueAt(row, 0);
            String status = (String) tableModel.getValueAt(row, 1);
            String leaveType = (String) tableModel.getValueAt(row, 2);
            LocalDate startDate = (LocalDate) tableModel.getValueAt(row, 3);
            LocalDate endDate = (LocalDate) tableModel.getValueAt(row, 4);
            String reason = (String) tableModel.getValueAt(row, 5);

            // Populate form fields
            jComboBox1LeaveType.setSelectedItem(leaveType);
            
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
            jTextArea1Description.setText(reason);
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        Employee_dto currentUser = SessionManager.getCurrentUser();
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Session expired. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int employeeId = currentUser.getEmployeeId();
        String leaveType = (String) jComboBox1LeaveType.getSelectedItem();
        LocalDate startDate = null;
        if (jDateChooser1LeaveStart.getDate() != null) {
            startDate = jDateChooser1LeaveStart.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        LocalDate endDate = null;
        if (jDateChooser1LeaveEnd.getDate() != null) {
            endDate = jDateChooser1LeaveEnd.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        String reason = jTextArea1Description.getText();

        try {
            int newLeaveId = leaveService.requestLeave(employeeId, leaveType, startDate, endDate, reason);
            if (newLeaveId != -1) {
                JOptionPane.showMessageDialog(this, "Leave request submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadEmployeeLeaveHistory(); // Reload table to show the new request
                clearForm(); // Clear the form fields
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit leave request.", "Submission Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error during leave submission: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTable2MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        this.hide();
        Overtime_Employee payrollObj = new Overtime_Employee();
        payrollObj.show();
    }//GEN-LAST:event_jLabel11MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Leave_Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Leave_Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Leave_Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Leave_Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Leave_Employee().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane BG;
    private javax.swing.JButton jButton1_EmpDetails;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5_EmpDashboard;
    private javax.swing.JButton jButton6_EmpLogout;
    private javax.swing.JButton jButton7_EmpLeave;
    private javax.swing.JButton jButton8_EmpPayslip;
    private javax.swing.JComboBox<String> jComboBox1LeaveType;
    private com.toedter.calendar.JDateChooser jDateChooser1LeaveEnd;
    private com.toedter.calendar.JDateChooser jDateChooser1LeaveStart;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextArea jTextArea1Description;
    // End of variables declaration//GEN-END:variables
}
