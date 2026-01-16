package Services;

import Components.Employee_dto;

public class SessionManager {
    private static Employee_dto currentUser; // Holds the logged-in user's data

    public static Employee_dto getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(Employee_dto user) {
        currentUser = user;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static void logout() {
        currentUser = null; // Clear the session
    }
}