package utils;

public class AuthService {
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "Cisco123";

    public static boolean authenticate(String username, String password) {
        return VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password);
    }
}