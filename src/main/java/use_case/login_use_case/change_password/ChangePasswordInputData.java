package use_case.login_use_case.change_password;

/**
 * The input data for the Change Password Use Case.
 */
public class ChangePasswordInputData {

    private final String password;
    private final String username;

    /**
     * Constructs the input data for the Change Password Use Case.
     *
     * @param password the player's new password
     * @param username the username of the player changing their password
     */
    public ChangePasswordInputData(String password, String username) {
        this.password = password;
        this.username = username;
    }

    String getPassword() {
        return password;
    }

    String getUsername() {
        return username;
    }

}
