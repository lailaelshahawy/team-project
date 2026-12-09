package use_case.login_use_case.signup;

/**
 * Output Data for the Signup Use Case.
 */
public class SignupOutputData {

    private final String username;

    /**
     * Constructs the output data for the Signup Use Case.
     *
     * @param username the username of the successfully registered player
     */
    public SignupOutputData(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

}
