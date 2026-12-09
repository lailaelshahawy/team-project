package use_case.login_use_case.login;

/**
 * Output Data for the Login Use Case.
 */
public class LoginOutputData {

    private final String username;

    /**
     * Constructs the output data for the Login Use Case.
     *
     * @param username the username of the successfully authenticated player
     */
    public LoginOutputData(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

}
