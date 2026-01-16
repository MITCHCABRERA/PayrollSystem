package Services;

import Components.Employee_dto;
import DAO.UserDAO;
import java.sql.SQLException;

public class UserAuthenticationService {

    private final UserDAO userDAO;

    public UserAuthenticationService() {
        this.userDAO = new UserDAO();
    }

    public Employee_dto authenticateUser(String email, String plainTextPassword) throws SQLException {
        Employee_dto employee = userDAO.getUserByEmail(email);

        if (employee != null) {
            if (PasswordHasher.verifyPassword(plainTextPassword, employee.getPasswordHash())) {
                return employee;
            }
        }
        return null;
    }

       
}