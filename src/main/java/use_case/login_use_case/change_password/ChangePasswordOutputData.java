package use_case.login_use_case.change_password;

/**
 * Output Data for the Change Password Use Case.
 */
public class ChangePasswordOutputData {

    private final String username;

    /**
     * Constructs the output data for the Change Password Use Case.
     *
     * @param username the username of the player whose password was changed
     */
    public ChangePasswordOutputData(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
