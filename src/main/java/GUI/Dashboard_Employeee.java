/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Components.Employee_dto;
import Logic.DTR; // Corrected import for your DTR logic
import Services.SessionManager; // Import SessionManager
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date; // For java.sql.Date
import java.sql.Time; // For java.sql.Time
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import java.sql.SQLException;

/**
 *
 * @author hp
 */
public class Dashboard_Employeee extends javax.swing.JFrame {

    private boolean isCheckedIn = false; // Class-level flag to track if employee has timed in today
    private boolean isCheckedOut = false;
    
    public Dashboard_Employeee() {
        initComponents();
        time(); // Start live clock
        currentDate(); // Display current date
        displayEmployeeName(); // Display logged-in employee's name
        initializeTimeCardStatus(); // Load and display today's time-in/out status
        setLocationRelativeTo(null); // Center the window
        setResizable(false);
    }

    Timer t;
    SimpleDateFormat st;

    public void time() {
        t = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                java.util.Date dt = new java.util.Date();
                st = new SimpleDateFormat("hh:mm:ss a");
                String tt = st.format(dt);
                jLabel6Time.setText(tt);
            }
        });
        t.start();
    }

    public void currentDate() {
        Calendar cal = new GregorianCalendar();
        SimpleDateFormat monthFormat = new SimpleDateFormat("MMMM");
        String month = monthFormat.format(cal.getTime());
        int year = cal.get(Calendar.YEAR);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        jLabel6Date.setText(month + " " + day + ", " + year);
    }
    
    private void displayEmployeeName() {
        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee != null) {
            jLabel5_empUser.setText(loggedInEmployee.getFirstName());
        } else {
            jLabel5_empUser.setText("Employee"); // Fallback text
            JOptionPane.showMessageDialog(this, "No user session found. Please log in again.", "Session Error", JOptionPane.WARNING_MESSAGE);
            // Optionally, redirect to login if session is critical for this view:
            // new Login().setVisible(true); this.dispose();
        }
    }

    /**
     * Initializes and displays today's time-in/out status for the logged-in employee.
     */
    private void initializeTimeCardStatus() {
        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee == null) {
            // This scenario should be caught by displayEmployeeName, but good to double-check.
            return;
        }
        int employeeId = loggedInEmployee.getEmployeeId();
        Date sqlCurrentDate = new Date(System.currentTimeMillis()); // Current date as java.sql.Date

        try {
            Time timeIn = DTR.getEmployeeTimeIn(employeeId, sqlCurrentDate);
            Time timeOut = DTR.getEmployeeTimeOut(employeeId, sqlCurrentDate);

            if (timeIn != null) {
                jLabel17CheckIN1.setText(timeIn.toString());
                isCheckedIn = true;
            } else {
                jLabel17CheckIN1.setText("No time-in yet.");
                isCheckedIn = false;
            }

            if (timeOut != null) {
                jLabel8CheckOUT.setText(timeOut.toString());
                isCheckedOut = true;
            } else {
                jLabel8CheckOUT.setText("No time-out yet.");
                isCheckedOut = false;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading time card status: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BG = new javax.swing.JLayeredPane();
        jButton5_EmpDashboard = new javax.swing.JButton();
        jButton1_EmpDetails = new javax.swing.JButton();
        jButton7_EmpLeave = new javax.swing.JButton();
        jButton8_EmpPayslip = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel5_empUser = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton6_EmpLogout = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6Date = new javax.swing.JLabel();
        jLabel6Time = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel17CheckIN1 = new javax.swing.JLabel();
        jLabel8CheckOUT = new javax.swing.JLabel();
        jButton1CheckOUT = new javax.swing.JButton();
        jButton2CheckIN = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BG.setBackground(new java.awt.Color(255, 255, 255));
        BG.setOpaque(true);
        BG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton5_EmpDashboard.setText("Dashboard");
        BG.add(jButton5_EmpDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 130, -1));

        jButton1_EmpDetails.setText("Employee Details");
        BG.add(jButton1_EmpDetails, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 130, -1));

        jButton7_EmpLeave.setText("Requests");
        jButton7_EmpLeave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7_EmpLeaveActionPerformed(evt);
            }
        });
        BG.add(jButton7_EmpLeave, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 130, -1));

        jButton8_EmpPayslip.setText("Payslip");
        BG.add(jButton8_EmpPayslip, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 130, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel3.setText("!");
        BG.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 40, 70, -1));

        jLabel5_empUser.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5_empUser.setText("jLabel5");
        BG.add(jLabel5_empUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 40, 130, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel4.setText("Hello");
        BG.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 40, 100, -1));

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

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Current Time");
        BG.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 130, 90, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Current Date");
        BG.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 130, 90, -1));

        jLabel6Date.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel6Date.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6Date.setText("jLabel6");
        BG.add(jLabel6Date, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 150, 240, 60));

        jLabel6Time.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel6Time.setText("jLabel6");
        BG.add(jLabel6Time, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 150, 230, 60));

        jPanel10.setBackground(new java.awt.Color(0, 0, 0));
        jPanel10.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("EMPLOYEE TIME CARD");
        jPanel10.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, -1, -1));

        BG.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, 630, 50));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Time");
        BG.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 330, 40, -1));

        jLabel17CheckIN1.setBackground(new java.awt.Color(153, 153, 153));
        jLabel17CheckIN1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17CheckIN1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17CheckIN1.setText("No time-in yet.");
        jLabel17CheckIN1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel17CheckIN1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        BG.add(jLabel17CheckIN1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 360, 150, 20));

        jLabel8CheckOUT.setBackground(new java.awt.Color(153, 153, 153));
        jLabel8CheckOUT.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8CheckOUT.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8CheckOUT.setText("No time-out yet");
        jLabel8CheckOUT.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel8CheckOUT.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BG.add(jLabel8CheckOUT, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 400, -1, 20));

        jButton1CheckOUT.setBackground(new java.awt.Color(0, 0, 0));
        jButton1CheckOUT.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1CheckOUT.setForeground(new java.awt.Color(255, 255, 255));
        jButton1CheckOUT.setText("TIME - OUT");
        jButton1CheckOUT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1CheckOUTActionPerformed(evt);
            }
        });
        BG.add(jButton1CheckOUT, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 400, 120, -1));

        jButton2CheckIN.setBackground(new java.awt.Color(0, 0, 0));
        jButton2CheckIN.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2CheckIN.setForeground(new java.awt.Color(255, 255, 255));
        jButton2CheckIN.setText("TIME - IN");
        jButton2CheckIN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2CheckINActionPerformed(evt);
            }
        });
        BG.add(jButton2CheckIN, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 360, 120, -1));

        getContentPane().add(BG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    private void jButton1CheckOUTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1CheckOUTActionPerformed
if (isCheckedOut) {
            JOptionPane.showMessageDialog(null, "You have already timed out for today.");
            return;
        }

        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee == null) {
            JOptionPane.showMessageDialog(this, "Session expired or no user logged in. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
            // Optionally, redirect to login:
            // new Login().setVisible(true); this.dispose();
            return;
        }
        int employeeId = loggedInEmployee.getEmployeeId();

        Date sqlCurrentDate = new Date(System.currentTimeMillis());
        Time sqlCurrentTime = new Time(System.currentTimeMillis());

        try {
            // Check if user has timed in today (required before timing out)
            if (!DTR.hasTimeInForToday(employeeId, sqlCurrentDate)) {
                JOptionPane.showMessageDialog(null, "Please time in first before timing out.");
                return;
            }

            if (DTR.hasTimeOutForToday(employeeId, sqlCurrentDate)) {
                JOptionPane.showMessageDialog(null, "You have already timed out for today.");
                isCheckedOut = true; // Update local flag
            } else {
                DTR.saveTimeOutToDatabase(employeeId, sqlCurrentDate, sqlCurrentTime);
                jLabel8CheckOUT.setText(sqlCurrentTime.toString());
                JOptionPane.showMessageDialog(null, "Time-out recorded successfully!");
                isCheckedOut = true; // Update local flag
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error during time-out: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred during time-out: " + ex.getMessage(), "Application Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
       
    }//GEN-LAST:event_jButton1CheckOUTActionPerformed
    
    
    private void jButton2CheckINActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2CheckINActionPerformed
       if (isCheckedIn) {
            JOptionPane.showMessageDialog(null, "You have already timed in for today.");
            return;
        }

        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee == null) {
            JOptionPane.showMessageDialog(this, "Session expired or no user logged in. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
            // Optionally, redirect to login:
            // new Login().setVisible(true); this.dispose();
            return;
        }
        int employeeId = loggedInEmployee.getEmployeeId();

        Date sqlCurrentDate = new Date(System.currentTimeMillis());
        Time sqlCurrentTime = new Time(System.currentTimeMillis());

        try {
            if (DTR.hasTimeInForToday(employeeId, sqlCurrentDate)) {
                JOptionPane.showMessageDialog(null, "You have already timed in for today.");
                isCheckedIn = true; // Update local flag
            } else {
                DTR.saveTimeInToDatabase(employeeId, sqlCurrentDate, sqlCurrentTime);
                jLabel17CheckIN1.setText(sqlCurrentTime.toString());
                JOptionPane.showMessageDialog(null, "Time-in recorded successfully!");
                isCheckedIn = true; // Update local flag
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error during time-in: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred during time-in: " + ex.getMessage(), "Application Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }

    }//GEN-LAST:event_jButton2CheckINActionPerformed

    private void jButton7_EmpLeaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7_EmpLeaveActionPerformed
        this.hide();
        Leave_Employee payrollObj = new Leave_Employee();
        payrollObj.show();
    }//GEN-LAST:event_jButton7_EmpLeaveActionPerformed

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
            java.util.logging.Logger.getLogger(Dashboard_Employeee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard_Employeee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard_Employeee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard_Employeee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard_Employeee().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane BG;
    private javax.swing.JButton jButton1CheckOUT;
    private javax.swing.JButton jButton1_EmpDetails;
    private javax.swing.JButton jButton2CheckIN;
    private javax.swing.JButton jButton5_EmpDashboard;
    private javax.swing.JButton jButton6_EmpLogout;
    private javax.swing.JButton jButton7_EmpLeave;
    private javax.swing.JButton jButton8_EmpPayslip;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel17CheckIN1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel5_empUser;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel6Date;
    private javax.swing.JLabel jLabel6Time;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel8CheckOUT;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    // End of variables declaration//GEN-END:variables
}
