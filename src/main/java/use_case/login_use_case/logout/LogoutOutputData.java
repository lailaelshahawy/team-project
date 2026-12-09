package use_case.login_use_case.logout;

/**
 * Output Data for the Logout Use Case.
 */
public class LogoutOutputData {

    private final String username;

    /**
     * Constructs the output data for the Logout Use Case.
     *
     * @param username the username of the player who logged out
     */
    public LogoutOutputData(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
