package Components;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Employee_dto {
    private int employeeId;
    private String lastName;
    private String firstName;
    private String middleName;
    // Suffix attribute removed
    private LocalDate birthdate;
    private String gender;
    private String civilStatus; // Changed from maritalStatus to civilStatus
    private String phoneNumber; // Changed from contactNumber to phoneNumber
    private String email;
    private String employeeCode;
    private String uniquePhilhealth;
    private String uniquePagibig;
    private String uniqueTin;
    private String uniqueSss;
    private LocalDate dateHired;
    private LocalDate endDate;
    private boolean chiefStatus;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;

    // IMPORTANT: Added for login/authentication purposes
    private String passwordHash; // Stores the HASHED password from the database
    
    private String designation; // Assuming designation is also part of Employee_dto for access control

    // Foreign Keys
    private int roleId;
    private int addressId;
    private int employeeStatusId;

    // Constructors
    public Employee_dto() {
    }

    public Employee_dto(int employeeId, String lastName, String firstName, String middleName,
                        LocalDate birthdate, String gender, String civilStatus, String phoneNumber, String email, // Updated constructor
                        String employeeCode, String uniquePhilhealth, String uniquePagibig, String uniqueTin, String uniqueSss,
                        LocalDate dateHired, LocalDate endDate, boolean chiefStatus, LocalDateTime createDate, LocalDateTime updateDate,
                        String passwordHash, String designation,
                        int roleId, int addressId, int employeeStatusId) {
        this.employeeId = employeeId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        // this.suffix = suffix; // Suffix removed from constructor
        this.birthdate = birthdate;
        this.gender = gender;
        this.civilStatus = civilStatus; // Initialize civilStatus
        this.phoneNumber = phoneNumber; // Initialize phoneNumber
        this.email = email;
        this.employeeCode = employeeCode;
        this.uniquePhilhealth = uniquePhilhealth;
        this.uniquePagibig = uniquePagibig;
        this.uniqueTin = uniqueTin;
        this.uniqueSss = uniqueSss;
        this.dateHired = dateHired;
        this.endDate = endDate;
        this.chiefStatus = chiefStatus;
        this.createDate = createDate;
        this.updateDate = updateDate;
        this.passwordHash = passwordHash;
       
        this.designation = designation;
        this.roleId = roleId;
        this.addressId = addressId;
        this.employeeStatusId = employeeStatusId;
    }

    // --- Getters ---
    public int getEmployeeId() { return employeeId; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    // public String getSuffix() { return suffix; } // Suffix getter removed
    public LocalDate getBirthdate() { return birthdate; }
    public String getGender() { return gender; }
    public String getCivilStatus() { return civilStatus; } // Getter for civilStatus
    public String getPhoneNumber() { return phoneNumber; } // Getter for phoneNumber
    public String getEmail() { return email; }
    public String getEmployeeCode() { return employeeCode; }
    public String getUniquePhilhealth() { return uniquePhilhealth; }
    public String getUniquePagibig() { return uniquePagibig; }
    public String getUniqueTin() { return uniqueTin; }
    public String getUniqueSss() { return uniqueSss; }
   

    public String getPasswordHash() { return passwordHash; }
   
    public String getDesignation() { return designation; }

    public int getRoleId() { return roleId; }
    public int getAddressId() { return addressId; }
    public int getEmployeeStatusId() { return employeeStatusId; }

    // --- Setters ---
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    // public void setSuffix(String suffix) { this.suffix = suffix; } // Suffix setter removed
    public void setBirthdate(LocalDate birthdate) { this.birthdate = birthdate; }
    public void setGender(String gender) { this.gender = gender; }
    public void setCivilStatus(String civilStatus) { this.civilStatus = civilStatus; } // Setter for civilStatus
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; } // Setter for phoneNumber
    public void setEmail(String email) { this.email = email; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
    public void setUniquePhilhealth(String uniquePhilhealth) { this.uniquePhilhealth = uniquePhilhealth; }
    public void setUniquePagibig(String uniquePagibig) { this.uniquePagibig = uniquePagibig; }
    public void setUniqueTin(String uniqueTin) { this.uniqueTin = uniqueTin; }
    public void setUniqueSss(String uniqueSss) { this.uniqueSss = uniqueSss; }
    
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    
    public void setDesignation(String designation) { this.designation = designation; }

    public void setRoleId(int roleId) { this.roleId = roleId; }
    public void setAddressId(int addressId) { this.addressId = addressId; }
    public void setEmployeeStatusId(int employeeStatusId) { this.employeeStatusId = employeeStatusId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee_dto that = (Employee_dto) o;
        return employeeId == that.employeeId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }

    @Override
    public String toString() {
        return "Employee_dto{" +
                "employeeId=" + employeeId +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", email='" + email + '\'' +
                ", designation='" + designation + '\'' +
                
                // Omit sensitive fields like passwordHash from toString for security
                '}';
    }
}