/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Components.Address_dto;
import Components.BankDetail_dto;
import Components.Employee_dto;
import Components.Role_dto;
import DAO.AddressDAO;
import DAO.BankDetailDAO;
import DAO.EmployeeDAO;
import DAO.RoleDAO;
import Services.PasswordService; // For password hashing

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel; // For table manipulation
import java.util.logging.Level; 
import java.util.logging.Logger;

public class Employee_CRUD extends javax.swing.JFrame {

    private EmployeeDAO employeeDAO;
    private AddressDAO addressDAO;
    private BankDetailDAO bankDetailDAO;
    private RoleDAO roleDAO;
    private final Logger logger = Logger.getLogger(this.getClass().getName());

    private int selectedEmployeeId = -1; // To store the ID of the selected employee for update/delete
    private int selectedAddressId = -1; // To store the ID of the selected employee's address
    private int selectedBankDetailId = -1;
    
    public Employee_CRUD() {
        initComponents();
        initializeDAOs();
        populateRoleComboBox();
        loadEmployeesToTable();
        // Set up action listeners for buttons if not already done by NetBeans
        setLocationRelativeTo(null); // Center the window
        setResizable(false);
    }

    private void initializeDAOs() {
        employeeDAO = new EmployeeDAO();
        addressDAO = new AddressDAO();
        bankDetailDAO = new BankDetailDAO();
        roleDAO = new RoleDAO();
    }
     

    // Method to populate the Role JComboBox
    private void populateRoleComboBox() {
        try {
            List<Role_dto> roles = roleDAO.getAllRoles();
            jComboBox1Role.removeAllItems(); // Clear existing items
            for (Role_dto role : roles) {
                jComboBox1Role.addItem(role.getUniqueRoleType());
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading roles: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Method to load all employees into the JTable
    private void loadEmployeesToTable() {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);

    try {
        List<Employee_dto> employees = employeeDAO.getAllEmployees();
        for (Employee_dto emp : employees) {
            model.addRow(new Object[]{
                emp.getEmployeeId(),
                emp.getLastName(),
                emp.getFirstName(),
                emp.getUniqueSss(),
                emp.getUniquePhilhealth(),
                emp.getUniqueTin(),
                emp.getUniquePagibig()
            });
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error loading employees: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
    }
}

    // Method to filter table based on search input
    private void search(String searchText) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Clear existing table data

        try {
            // This search logic will need to be implemented in your EmployeeDAO
            // For now, let's assume a generic search by name or ID.
            // You might need a new method in EmployeeDAO like `searchEmployees(String searchText)`
            // For simplicity, let's filter the *currently loaded* data for quick demo.
            // For production, this should be a DB query for efficiency.

            List<Employee_dto> allEmployees = employeeDAO.getAllEmployees(); // Re-fetch or use a cached list
            for (Employee_dto emp : allEmployees) {
                String idStr = String.valueOf(emp.getEmployeeId());
                String lastName = emp.getLastName().toLowerCase();
                String firstName = emp.getFirstName().toLowerCase();
                String sss = emp.getUniqueSss() != null ? emp.getUniqueSss().toLowerCase() : "";
                String philhealth = emp.getUniquePhilhealth() != null ? emp.getUniquePhilhealth().toLowerCase() : "";
                String tin = emp.getUniqueTin() != null ? emp.getUniqueTin().toLowerCase() : "";
                String pagibig = emp.getUniquePagibig() != null ? emp.getUniquePagibig().toLowerCase() : "";

                if (idStr.contains(searchText.toLowerCase()) ||
                    lastName.contains(searchText.toLowerCase()) ||
                    firstName.contains(searchText.toLowerCase()) ||
                    sss.contains(searchText.toLowerCase()) ||
                    philhealth.contains(searchText.toLowerCase()) ||
                    tin.contains(searchText.toLowerCase()) ||
                    pagibig.contains(searchText.toLowerCase()))
                {
                    model.addRow(new Object[]{
                        emp.getEmployeeId(),
                        emp.getLastName(),
                        emp.getFirstName(),
                        emp.getUniqueSss(),
                        emp.getUniquePhilhealth(),
                        emp.getUniqueTin(),
                        emp.getUniquePagibig()
                    });
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error during search: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void clearTextFieldsData() {
        jTextField1LastName.setText("");
        jTextField2FirstName.setText("");
        jTextField3Email.setText("");
        jPasswordField1Password.setText("");
        jComboBox1Role.setSelectedIndex(0); // Default to "Employee" or first item
        jTextField5SSS.setText("");
        jTextField2Pagibig.setText("");
        jTextField4TIN.setText("");
        jTextField3PHealth.setText("");
        jTextField1SearchTextField.setText(""); // Also clear search
        selectedEmployeeId = -1; // Reset selected ID
        selectedAddressId = -1;
        selectedBankDetailId = -1;
        loadEmployeesToTable(); // Refresh table to show all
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
        jLabel3 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jTextField1LastName = new javax.swing.JTextField();
        jTextField2FirstName = new javax.swing.JTextField();
        jComboBox1Role = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        jTextField3Email = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jPasswordField1Password = new javax.swing.JPasswordField();
        jLabel21 = new javax.swing.JLabel();
        jTextField2Pagibig = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        jTextField5SSS = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        jTextField4TIN = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jTextField3PHealth = new javax.swing.JTextField();
        jButton8 = new javax.swing.JButton();
        jButton11Claer = new javax.swing.JButton();
        jButton9Update = new javax.swing.JButton();
        jButton9Delete = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jTextField1SearchTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLayeredPane1.setBackground(new java.awt.Color(255, 255, 255));
        jLayeredPane1.setOpaque(true);
        jLayeredPane1.setPreferredSize(new java.awt.Dimension(880, 600));
        jLayeredPane1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("MPH");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, -1, -1));

        jButton1_AdminEmployees.setText("Employees");
        jPanel1.add(jButton1_AdminEmployees, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 130, -1));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("MotorPH");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, -1, -1));

        jButton5_AdminDashboard.setText("Dashboard");
        jButton5_AdminDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5_AdminDashboardActionPerformed(evt);
            }
        });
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

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Last Name:");
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 72, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17.setText("First Name:");
        jPanel4.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 340, 72, -1));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel27.setText("Role:");
        jPanel4.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 340, 72, -1));

        jTextField1LastName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1LastNameKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField1LastName, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 140, -1));

        jTextField2FirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2FirstNameActionPerformed(evt);
            }
        });
        jTextField2FirstName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2FirstNameKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField2FirstName, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 360, 140, -1));

        jComboBox1Role.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Employee", "Admin" }));
        jPanel4.add(jComboBox1Role, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 360, 140, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel19.setText("Email:");
        jPanel4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 72, -1));

        jTextField3Email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3EmailActionPerformed(evt);
            }
        });
        jPanel4.add(jTextField3Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 140, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel20.setText("Password:");
        jPanel4.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 400, 72, -1));

        jPasswordField1Password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jPasswordField1PasswordKeyReleased(evt);
            }
        });
        jPanel4.add(jPasswordField1Password, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 420, 140, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel21.setText("Pag-ibig No.:");
        jPanel4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 400, 90, -1));

        jTextField2Pagibig.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField2PagibigKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField2Pagibig, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, 140, -1));

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel30.setText("SSS No.:");
        jPanel4.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 90, -1));

        jTextField5SSS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField5SSSKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField5SSSKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField5SSS, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, 140, -1));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel29.setText("TIN No.:");
        jPanel4.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 460, 90, -1));

        jTextField4TIN.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField4TINKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField4TIN, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 480, 140, -1));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel28.setText("PhilHealth No.:");
        jPanel4.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 460, 90, -1));

        jTextField3PHealth.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField3PHealthKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField3PHealth, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, 140, -1));

        jButton8.setBackground(new java.awt.Color(0, 0, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Add");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 540, 90, -1));

        jButton11Claer.setBackground(new java.awt.Color(0, 0, 0));
        jButton11Claer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton11Claer.setForeground(new java.awt.Color(255, 255, 255));
        jButton11Claer.setText("Clear");
        jButton11Claer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ClaerActionPerformed(evt);
            }
        });
        jPanel4.add(jButton11Claer, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 540, 90, -1));

        jButton9Update.setBackground(new java.awt.Color(0, 0, 0));
        jButton9Update.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton9Update.setForeground(new java.awt.Color(255, 255, 255));
        jButton9Update.setText("Update");
        jButton9Update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9UpdateActionPerformed(evt);
            }
        });
        jPanel4.add(jButton9Update, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 540, 90, -1));

        jButton9Delete.setBackground(new java.awt.Color(0, 0, 0));
        jButton9Delete.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton9Delete.setForeground(new java.awt.Color(255, 255, 255));
        jButton9Delete.setText("Delete");
        jButton9Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9DeleteActionPerformed(evt);
            }
        });
        jPanel4.add(jButton9Delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 540, 90, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Search :");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 60, 30));

        jTextField1SearchTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1SearchTextFieldActionPerformed(evt);
            }
        });
        jTextField1SearchTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField1SearchTextFieldKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1SearchTextFieldKeyReleased(evt);
            }
        });
        jPanel4.add(jTextField1SearchTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 230, 30));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Last Name", "First Name", "SSS", "PhilHealth", "TIN", "Pag-ibig"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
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

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 630, 250));

        jLayeredPane1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 670, 590));

        getContentPane().add(jLayeredPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 880, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1LastNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1LastNameKeyReleased
        String input = jTextField1LastName.getText();
        if (!input.matches("[a-zA-Z ]*")) {
            JOptionPane.showMessageDialog(this, "Please enter alphabetic characters and spaces only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField1LastName.setText(input.replaceAll("[^a-zA-Z ]", ""));
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1LastNameKeyReleased

    private void jTextField2FirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2FirstNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2FirstNameActionPerformed

    private void jTextField2FirstNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2FirstNameKeyReleased
        String input = jTextField2FirstName.getText();
        if (!input.matches("[a-zA-Z ]*")) {
            JOptionPane.showMessageDialog(this, "Please enter alphabetic characters and spaces only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField2FirstName.setText(input.replaceAll("[^a-zA-Z ]", ""));
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2FirstNameKeyReleased

    private void jTextField3EmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3EmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3EmailActionPerformed

    private void jPasswordField1PasswordKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jPasswordField1PasswordKeyReleased
        String password = new String(jPasswordField1Password.getPassword());
        if (password.trim().isEmpty()) { // Check for empty or only spaces
            JOptionPane.showMessageDialog(this, "Password cannot be empty or contain only spaces.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jPasswordField1Password.setText("");
        }
    }//GEN-LAST:event_jPasswordField1PasswordKeyReleased

    private void jTextField2PagibigKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2PagibigKeyReleased
        String input = jTextField2Pagibig.getText();
        if (!input.matches("\\d*")) {
            JOptionPane.showMessageDialog(this, "Please enter numeric characters only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField2Pagibig.setText(input.replaceAll("\\D", ""));
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2PagibigKeyReleased

    private void jTextField5SSSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField5SSSKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5SSSKeyPressed

    private void jTextField5SSSKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField5SSSKeyReleased
        String input = jTextField5SSS.getText();
        if (!input.matches("\\d*")) {
            JOptionPane.showMessageDialog(this, "Please enter numeric characters only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField5SSS.setText(input.replaceAll("\\D", ""));
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5SSSKeyReleased

    private void jTextField4TINKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4TINKeyReleased
        String input = jTextField4TIN.getText();
        if (!input.matches("\\d*")) {
            JOptionPane.showMessageDialog(this, "Please enter numeric characters only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField4TIN.setText(input.replaceAll("\\D", ""));
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4TINKeyReleased

    private void jTextField3PHealthKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField3PHealthKeyReleased
       String input = jTextField3PHealth.getText();
        if (!input.matches("\\d*")) {
            JOptionPane.showMessageDialog(this, "Please enter numeric characters only.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            jTextField3PHealth.setText(input.replaceAll("\\D", ""));
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3PHealthKeyReleased

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        String lastName = jTextField1LastName.getText().trim();
        String firstName = jTextField2FirstName.getText().trim();
        String email = jTextField3Email.getText().trim();
        String password = new String(jPasswordField1Password.getPassword());
        String selectedRoleType = (String) jComboBox1Role.getSelectedItem();
        String sss = jTextField5SSS.getText().trim();
        String pagibig = jTextField2Pagibig.getText().trim();
        String tin = jTextField4TIN.getText().trim();
        String philhealth = jTextField3PHealth.getText().trim();

        // 2. Basic Input Validation
        if (lastName.isEmpty() || firstName.isEmpty() || email.isEmpty() || password.isEmpty() || selectedRoleType == null) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (Last Name, First Name, Email, Password, Role).", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (password.trim().isEmpty()) { // Double-check password for spaces only
             JOptionPane.showMessageDialog(this, "Password cannot be empty or contain only spaces.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
             return;
        }

        // Email format validation (simple regex, can be more complex)
        if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Invalid Email", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // 3. Get Role ID
            Role_dto role = roleDAO.getRoleByUniqueType(selectedRoleType);
            if (role == null) {
                JOptionPane.showMessageDialog(this, "Selected role not found in database. This should not happen.", "Internal Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int roleId = role.getRoleId();

            // 4. Hash the password
            String hashedPassword = PasswordService.hashPassword(password);

            // 5. Create Address and BankDetail DTOs (with employee_id as 0 for now, will be updated)
            // For simplicity, we'll create dummy/empty address/bank details for now
            // In a real system, you'd have more fields and possibly separate input forms for them.
            Address_dto address = new Address_dto();
            address.setEmployeeId(0); // Will be updated after employee creation
            address.setStreet("N/A"); // Default or get from more detailed input
            address.setCity("N/A");
            address.setProvince("N/A");
            address.setPostalCode("N/A");
            address.setCountry("N/A");

            BankDetail_dto bankDetail = new BankDetail_dto();
            bankDetail.setEmployeeId(0); // Will be updated after employee creation
            bankDetail.setBankName("N/A"); // Default or get from more detailed input
            bankDetail.setBranchName("N/A"); // Default or get from more detailed input
            bankDetail.setAccountNumber("N/A"); // Default or get from more detailed input


            // Database operations should be transacted for atomicity.
            // For simplicity in GUI example, we'll do sequential calls.
            // In a real application, use a Service layer with transaction management.
            int addressId = addressDAO.addAddress(address);
            if (addressId == -1) {
                throw new SQLException("Failed to create address record.");
            }
            address.setAddressId(addressId); // Set the generated ID back to DTO

            int bankDetailId = bankDetailDAO.addBankDetail(bankDetail);
            if (bankDetailId == -1) {
                throw new SQLException("Failed to create bank detail record.");
            }
            bankDetail.setBankDetailId(bankDetailId); // Set the generated ID back to DTO

            // 6. Create Employee DTO
            Employee_dto newEmployee = new Employee_dto();
            newEmployee.setLastName(lastName);
            newEmployee.setFirstName(firstName);
            newEmployee.setEmail(email);
            newEmployee.setPasswordHash(hashedPassword);
            newEmployee.setRoleId(roleId);
            
            newEmployee.setUniqueSss(sss.isEmpty() ? null : sss); // Set null if empty string
            newEmployee.setUniquePagibig(pagibig.isEmpty() ? null : pagibig);
            newEmployee.setUniqueTin(tin.isEmpty() ? null : tin);
            newEmployee.setUniquePhilhealth(philhealth.isEmpty() ? null : philhealth);

            // Set other fields to NULL/default if not in GUI
            newEmployee.setMiddleName(null);
            newEmployee.setBirthdate(null); // Assuming birthdate isn't in this GUI
            newEmployee.setGender(null);
            newEmployee.setCivilStatus(null);
            newEmployee.setPhoneNumber(null);
            newEmployee.setEmployeeStatusId(1); // Assuming 1 is 'Active' from EmployeeStatus table
            

            // 7. Add Employee to Database
            int newEmployeeId = employeeDAO.addEmployee(newEmployee);
            if (newEmployeeId == -1) {
                throw new SQLException("Failed to create employee record.");
            }
            newEmployee.setEmployeeId(newEmployeeId); // Set the generated ID back to DTO

            // 8. Update employeeId in Address and BankDetail (if employeeId FK is nullable or set to 0 initially)
            // IMPORTANT: If employeeId is NOT nullable and NOT auto-incremented in Address/BankDetail,
            // you might need to insert Employee first, then update Address/BankDetail with the new employeeId.
            // My current schema analysis shows `employee_id` in Address and BankDetail is a FK.
            // If it's nullable, adding with 0 and then updating is fine. If not, this sequence might need a transaction.
            // Let's update Address and BankDetail to link to the new employee.
            address.setEmployeeId(newEmployeeId);
            addressDAO.updateAddress(address); // Update the address to link to the new employee

            bankDetail.setEmployeeId(newEmployeeId);
            bankDetailDAO.updateBankDetail(bankDetail); // Update bank details to link to the new employee


            JOptionPane.showMessageDialog(this, "Employee '" + firstName + " " + lastName + "' added successfully with ID: " + newEmployeeId, "Success", JOptionPane.INFORMATION_MESSAGE);
            clearTextFieldsData(); // Clear fields and refresh table
            loadEmployeesToTable();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error adding employee: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton11ClaerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ClaerActionPerformed

        clearTextFieldsData();
    }//GEN-LAST:event_jButton11ClaerActionPerformed

    private void jButton9UpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9UpdateActionPerformed

        if (selectedEmployeeId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee from the table to update.", "No Employee Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 1. Gather data from fields
        String lastName = jTextField1LastName.getText().trim();
        String firstName = jTextField2FirstName.getText().trim();
        String email = jTextField3Email.getText().trim();
        String password = new String(jPasswordField1Password.getPassword()); // Get password, will hash if not empty
        String selectedRoleType = (String) jComboBox1Role.getSelectedItem();
        String sss = jTextField5SSS.getText().trim();
        String pagibig = jTextField2Pagibig.getText().trim();
        String tin = jTextField4TIN.getText().trim();
        String philhealth = jTextField3PHealth.getText().trim();

        // 2. Basic Input Validation
        if (lastName.isEmpty() || firstName.isEmpty() || email.isEmpty() || selectedRoleType == null) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (Last Name, First Name, Email, Role).", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Email format validation
        if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Invalid Email", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // 3. Get Role ID
            Role_dto role = roleDAO.getRoleByUniqueType(selectedRoleType);
            if (role == null) {
                JOptionPane.showMessageDialog(this, "Selected role not found in database. This should not happen.", "Internal Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int roleId = role.getRoleId();

            // 4. Create Employee DTO with updated data
            Employee_dto updatedEmployee = new Employee_dto();
            updatedEmployee.setEmployeeId(selectedEmployeeId);
            updatedEmployee.setLastName(lastName);
            updatedEmployee.setFirstName(firstName);
            updatedEmployee.setEmail(email);
            updatedEmployee.setRoleId(roleId);
            updatedEmployee.setUniqueSss(sss.isEmpty() ? null : sss);
            updatedEmployee.setUniquePagibig(pagibig.isEmpty() ? null : pagibig);
            updatedEmployee.setUniqueTin(tin.isEmpty() ? null : tin);
            updatedEmployee.setUniquePhilhealth(philhealth.isEmpty() ? null : philhealth);
            // Re-use existing Address and BankDetail IDs
           

            // Handle password update: only update if password field is not empty
            if (!password.isEmpty()) {
                if (password.trim().isEmpty()) { // Check for spaces only
                     JOptionPane.showMessageDialog(this, "Password cannot be empty or contain only spaces.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                     return;
                }
                String hashedPassword = PasswordService.hashPassword(password);
                updatedEmployee.setPasswordHash(hashedPassword);
            } else {
                // If password field is empty, retrieve existing hash from DB
                // This requires fetching the employee first or using a specific updatePassword method
                // For now, let's fetch the current employee to get existing password hash
                Employee_dto currentEmployee = employeeDAO.getEmployeeById(selectedEmployeeId);
                if(currentEmployee != null) {
                    updatedEmployee.setPasswordHash(currentEmployee.getPasswordHash());
                } else {
                    // This scenario shouldn't happen if selectedEmployeeId is valid
                    throw new SQLException("Could not retrieve current employee data for password.");
                }
            }

            // Set other fields to NULL/default if not in GUI or not updated
            updatedEmployee.setMiddleName(null); // Assuming no middle name in GUI
            
            updatedEmployee.setBirthdate(null); // Assuming no birthdate in GUI
            updatedEmployee.setGender(null); // Assuming no gender in GUI
            updatedEmployee.setCivilStatus(null); // Assuming no marital status in GUI
            updatedEmployee.setPhoneNumber(null); // Assuming no contact number in GUI
            updatedEmployee.setEmployeeStatusId(1); // Assuming status is 'Active'

            // 5. Update Employee in Database
            boolean success = employeeDAO.updateEmployee(updatedEmployee);

            if (success) {
                JOptionPane.showMessageDialog(this, "Employee '" + firstName + " " + lastName + "' updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearTextFieldsData(); // Clear fields and refresh table
                loadEmployeesToTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update employee. Employee might not exist or no changes were made.", "Update Failed", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error updating employee: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_jButton9UpdateActionPerformed

    private void jButton9DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9DeleteActionPerformed
         int selectedRowIndex = jTable1.getSelectedRow();

if (selectedRowIndex == -1) {
    JOptionPane.showMessageDialog(this, "Please select an employee from the table to delete.", "No Employee Selected", JOptionPane.WARNING_MESSAGE);
    return;
}

int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this employee?\nThis action cannot be undone.", "Confirm Delete", JOptionPane.YES_NO_OPTION);

if (confirm == JOptionPane.YES_OPTION) {
    try {
        int employeeIdToDelete = (int) jTable1.getValueAt(selectedRowIndex, 0);

        Address_dto empAddress = addressDAO.getAddressByEmployeeId(employeeIdToDelete);
        BankDetail_dto empBankDetail = bankDetailDAO.getBankDetailByEmployeeId(employeeIdToDelete);

        boolean deleteSuccess = true;
        StringBuilder errorMsg = new StringBuilder();

        if (empBankDetail != null) {
            if (!bankDetailDAO.deleteBankDetail(empBankDetail.getBankDetailId())) {
                deleteSuccess = false;
                errorMsg.append("Failed to delete bank details. ");
                logger.log(Level.WARNING, "Failed to delete bank detail for employeeId: " + employeeIdToDelete);
            }
        }

        if (empAddress != null) {
            if (!addressDAO.deleteAddress(empAddress.getAddressId())) {
                deleteSuccess = false;
                errorMsg.append("Failed to delete address. ");
                logger.log(Level.WARNING, "Failed to delete address for employeeId: " + employeeIdToDelete);
            }
        }

        if (deleteSuccess) {
            if (employeeDAO.deleteEmployee(employeeIdToDelete)) {
                JOptionPane.showMessageDialog(this, "Employee and related data successfully deleted.", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearTextFieldsData();
                loadEmployeesToTable();
            } else {
                errorMsg.append("Failed to delete employee from main table.");
                JOptionPane.showMessageDialog(this, "Delete operation failed: " + errorMsg.toString(), "Delete Failed", JOptionPane.ERROR_MESSAGE);
                logger.log(Level.SEVERE, "Failed to delete employee " + employeeIdToDelete + " from main table. Error: " + errorMsg.toString());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete all related employee data: " + errorMsg.toString() + "\nEmployee not deleted.", "Delete Failed", JOptionPane.ERROR_MESSAGE);
            logger.log(Level.SEVERE, "Failed to delete related data for employee " + employeeIdToDelete + ". Error: " + errorMsg.toString());
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Database Error deleting employee: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "SQL Exception during employee deletion", ex);
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "An unexpected error occurred during delete: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Unexpected Exception during employee deletion", ex);
    }
}
    }//GEN-LAST:event_jButton9DeleteActionPerformed

    private void jTextField1SearchTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1SearchTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1SearchTextFieldActionPerformed

    private void jTextField1SearchTextFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1SearchTextFieldKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1SearchTextFieldKeyPressed

    private void jTextField1SearchTextFieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1SearchTextFieldKeyReleased
        String searchString = jTextField1SearchTextField.getText();
        search(searchString);
    }//GEN-LAST:event_jTextField1SearchTextFieldKeyReleased

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int row = jTable1.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select any record from table", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            selectedEmployeeId = (int) jTable1.getValueAt(row, 0);

            Employee_dto employee = employeeDAO.getEmployeeById(selectedEmployeeId);
            if (employee != null) {
                jTextField1LastName.setText(employee.getLastName());
                jTextField2FirstName.setText(employee.getFirstName());
                jTextField3Email.setText(employee.getEmail());
                jPasswordField1Password.setText("");
                jComboBox1Role.setSelectedItem(employee.getDesignation());
                jTextField2Pagibig.setText(employee.getUniquePagibig());
                jTextField5SSS.setText(employee.getUniqueSss());
                jTextField4TIN.setText(employee.getUniqueTin());
                jTextField3PHealth.setText(employee.getUniquePhilhealth());

            } else {
                JOptionPane.showMessageDialog(this, "No data found for the selected ID.", "Data Not Found", JOptionPane.WARNING_MESSAGE);
                clearTextFieldsData();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error fetching employee details: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Employee_CRUD.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton5_AdminDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5_AdminDashboardActionPerformed
        this.hide();
        Dashboard_Admin payrollObj = new Dashboard_Admin();
        payrollObj.show();
    }//GEN-LAST:event_jButton5_AdminDashboardActionPerformed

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
            java.util.logging.Logger.getLogger(Employee_CRUD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Employee_CRUD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Employee_CRUD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Employee_CRUD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Employee_CRUD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton11Claer;
    private javax.swing.JButton jButton1_AdminEmployees;
    private javax.swing.JButton jButton5_AdminDashboard;
    private javax.swing.JButton jButton6_AdminLogout;
    private javax.swing.JButton jButton7_AdminAprrovals;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton8_AdminPayroll;
    private javax.swing.JButton jButton9Delete;
    private javax.swing.JButton jButton9Update;
    private javax.swing.JButton jButton9_AdminReports;
    private javax.swing.JComboBox<String> jComboBox1Role;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPasswordField jPasswordField1Password;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1LastName;
    private javax.swing.JTextField jTextField1SearchTextField;
    private javax.swing.JTextField jTextField2FirstName;
    private javax.swing.JTextField jTextField2Pagibig;
    private javax.swing.JTextField jTextField3Email;
    private javax.swing.JTextField jTextField3PHealth;
    private javax.swing.JTextField jTextField4TIN;
    private javax.swing.JTextField jTextField5SSS;
    // End of variables declaration//GEN-END:variables
}
