/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Components.Employee_dto;
import Logic.DTR; // For Daily Time Record operations
import DAO.EmployeeDAO; // For getting total employees
import Services.SessionManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date; // For java.sql.Date
import java.sql.SQLException;
import java.sql.Time; // For java.sql.Time
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/**
 *
 * @author hp
 */
public class Dashboard_Admin extends javax.swing.JFrame {

    
    private final EmployeeDAO employeeDAO;
    private boolean isCheckedIn = false;
    private boolean isCheckedOut = false;
    /**
     * Creates new form Dashboard_Admin
     */
    public Dashboard_Admin() {
        initComponents();
        this.employeeDAO = new EmployeeDAO(); // Initialize EmployeeDAO
        time(); // Start live clock
        currentDate(); // Display current date
        displayAdminName(); // Display logged-in admin's name
        loadTotalEmployees(); // Load and display total employees count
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

    // Method to display the logged-in admin's first name
    private void displayAdminName() {
        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee != null) {
            jLabel5_adminUser.setText(loggedInEmployee.getFirstName());
        } else {
            jLabel5_adminUser.setText("Admin"); // Fallback
            JOptionPane.showMessageDialog(this, "No user session found. Please log in again.", "Session Error", JOptionPane.WARNING_MESSAGE);
            // new Login().setVisible(true); this.dispose(); // Optional: Redirect to login
        }
    }

    // Method to load and display total employee count
    private void loadTotalEmployees() {
        try {
            int totalEmployees = employeeDAO.getTotalEmployees(); // Use EmployeeDAO
            jLabel8_TotalEmp.setText(String.valueOf(totalEmployees));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading total employees: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            jLabel8_TotalEmp.setText("N/A");
            ex.printStackTrace();
        }
    }

    // Method to initialize and display time card status (time-in/out)
    private void initializeTimeCardStatus() {
        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee == null) {
            return;
        }
        int employeeId = loggedInEmployee.getEmployeeId();
        Date sqlCurrentDate = new Date(System.currentTimeMillis());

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
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5_adminUser = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6Date = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8_TotalEmp = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel6Time = new javax.swing.JLabel();
        jButton2CheckIN = new javax.swing.JButton();
        jButton1CheckOUT = new javax.swing.JButton();
        jLabel17CheckIN1 = new javax.swing.JLabel();
        jLabel8CheckOUT = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jLayeredPane1.setBackground(new java.awt.Color(255, 255, 255));
        jLayeredPane1.setOpaque(true);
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
        jButton7_AdminAprrovals.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7_AdminAprrovalsActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7_AdminAprrovals, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 130, -1));

        jButton8_AdminPayroll.setText("Payroll");
        jPanel1.add(jButton8_AdminPayroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 130, -1));

        jButton9_AdminReports.setText("Reports");
        jPanel1.add(jButton9_AdminReports, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 130, -1));

        jLayeredPane1.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 670));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel3.setText("!");
        jLayeredPane1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 40, 70, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel4.setText("Hello");
        jLayeredPane1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 40, 100, -1));

        jLabel5_adminUser.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5_adminUser.setText("jLabel5");
        jLayeredPane1.add(jLabel5_adminUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 40, 450, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Current Date");
        jLayeredPane1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 140, 90, -1));

        jLabel6Date.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel6Date.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6Date.setText("jLabel6");
        jLayeredPane1.add(jLabel6Date, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 160, 240, 60));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Current Time");
        jLayeredPane1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 140, 90, -1));

        jLabel8_TotalEmp.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel8_TotalEmp.setText("jLabel6");
        jLayeredPane1.add(jLabel8_TotalEmp, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 160, 110, 60));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Time");
        jLayeredPane1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 330, 40, -1));

        jLabel6Time.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel6Time.setText("jLabel6");
        jLayeredPane1.add(jLabel6Time, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 160, 230, 60));

        jButton2CheckIN.setBackground(new java.awt.Color(0, 0, 0));
        jButton2CheckIN.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2CheckIN.setForeground(new java.awt.Color(255, 255, 255));
        jButton2CheckIN.setText("TIME - IN");
        jButton2CheckIN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2CheckINActionPerformed(evt);
            }
        });
        jLayeredPane1.add(jButton2CheckIN, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 360, 120, -1));

        jButton1CheckOUT.setBackground(new java.awt.Color(0, 0, 0));
        jButton1CheckOUT.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1CheckOUT.setForeground(new java.awt.Color(255, 255, 255));
        jButton1CheckOUT.setText("TIME - OUT");
        jButton1CheckOUT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1CheckOUTActionPerformed(evt);
            }
        });
        jLayeredPane1.add(jButton1CheckOUT, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 400, 120, -1));

        jLabel17CheckIN1.setBackground(new java.awt.Color(153, 153, 153));
        jLabel17CheckIN1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17CheckIN1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17CheckIN1.setText("No time-in yet.");
        jLabel17CheckIN1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel17CheckIN1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jLayeredPane1.add(jLabel17CheckIN1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 360, 150, 20));

        jLabel8CheckOUT.setBackground(new java.awt.Color(153, 153, 153));
        jLabel8CheckOUT.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8CheckOUT.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8CheckOUT.setText("No time-out yet");
        jLabel8CheckOUT.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jLabel8CheckOUT.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLayeredPane1.add(jLabel8CheckOUT, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 400, -1, 20));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("Total Employees");
        jLayeredPane1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 140, 120, -1));

        jPanel10.setBackground(new java.awt.Color(0, 0, 0));
        jPanel10.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("EMPLOYEE TIME CARD");
        jPanel10.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, -1, -1));

        jLayeredPane1.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, 630, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLayeredPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLayeredPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    private void jButton2CheckINActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2CheckINActionPerformed
        if (isCheckedIn) {
            JOptionPane.showMessageDialog(null, "You have already timed in for today.");
            return;
        }

        Date sqlCurrentDate = new Date(System.currentTimeMillis());
        Time sqlCurrentTime = new Time(System.currentTimeMillis());

        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee == null) {
            JOptionPane.showMessageDialog(this, "Session expired or no user logged in. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int employeeId = loggedInEmployee.getEmployeeId();

        try {
            if (DTR.hasTimeInForToday(employeeId, sqlCurrentDate)) {
                JOptionPane.showMessageDialog(null, "You have already timed in for today.");
                isCheckedIn = true;
            } else {
                DTR.saveTimeInToDatabase(employeeId, sqlCurrentDate, sqlCurrentTime);
                jLabel17CheckIN1.setText(sqlCurrentTime.toString());
                JOptionPane.showMessageDialog(null, "Time-in recorded successfully!");
                isCheckedIn = true;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error during time-in: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred during time-in: " + ex.getMessage(), "Application Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }//GEN-LAST:event_jButton2CheckINActionPerformed

   
    private void jButton1CheckOUTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1CheckOUTActionPerformed
        if (isCheckedOut) {
            JOptionPane.showMessageDialog(null, "You have already timed out for today.");
            return;
        }

        Date sqlCurrentDate = new Date(System.currentTimeMillis());
        Time sqlCurrentTime = new Time(System.currentTimeMillis());

        Employee_dto loggedInEmployee = SessionManager.getCurrentUser();
        if (loggedInEmployee == null) {
            JOptionPane.showMessageDialog(this, "Session expired or no user logged in. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int employeeId = loggedInEmployee.getEmployeeId();

        try {
            if (!DTR.hasTimeInForToday(employeeId, sqlCurrentDate)) {
                JOptionPane.showMessageDialog(null, "Please time in first before timing out.");
                return;
            }

            if (DTR.hasTimeOutForToday(employeeId, sqlCurrentDate)) {
                JOptionPane.showMessageDialog(null, "You have already timed out for today.");
                isCheckedOut = true;
            } else {
                DTR.saveTimeOutToDatabase(employeeId, sqlCurrentDate, sqlCurrentTime);
                jLabel8CheckOUT.setText(sqlCurrentTime.toString());
                JOptionPane.showMessageDialog(null, "Time-out recorded successfully!");
                isCheckedOut = true;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error during time-out: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred during time-out: " + ex.getMessage(), "Application Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }//GEN-LAST:event_jButton1CheckOUTActionPerformed

    private void jButton1_AdminEmployeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1_AdminEmployeesActionPerformed
this.hide();
        Employee_CRUD payrollObj = new Employee_CRUD();
        payrollObj.show();
    }//GEN-LAST:event_jButton1_AdminEmployeesActionPerformed

    private void jButton7_AdminAprrovalsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7_AdminAprrovalsActionPerformed
        this.hide();
        Approval_Leave payrollObj = new Approval_Leave();
        payrollObj.show();
    }//GEN-LAST:event_jButton7_AdminAprrovalsActionPerformed
    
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
            java.util.logging.Logger.getLogger(Dashboard_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard_Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard_Admin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1CheckOUT;
    private javax.swing.JButton jButton1_AdminEmployees;
    private javax.swing.JButton jButton2CheckIN;
    private javax.swing.JButton jButton5_AdminDashboard;
    private javax.swing.JButton jButton6_AdminLogout;
    private javax.swing.JButton jButton7_AdminAprrovals;
    private javax.swing.JButton jButton8_AdminPayroll;
    private javax.swing.JButton jButton9_AdminReports;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel17CheckIN1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel5_adminUser;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel6Date;
    private javax.swing.JLabel jLabel6Time;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel8CheckOUT;
    private javax.swing.JLabel jLabel8_TotalEmp;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    // End of variables declaration//GEN-END:variables
}
