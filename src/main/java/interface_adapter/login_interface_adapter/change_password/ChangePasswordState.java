package interface_adapter.login_interface_adapter.change_password;

/**
 * Represents the state of the Change Password View.
 * Stores the player's username, new password, error message,
 * and whether the password has been successfully changed.
 */
public class ChangePasswordState {
    private String username = "";
    private String password = "";
    private String passwordError = "";
    private boolean passwordChanged = false;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordError() {
        return passwordError;
    }

    public void setPasswordError(String passwordError) {
        this.passwordError = passwordError;
    }

    public boolean isPasswordChanged() {
        return passwordChanged;
    }

    public void setPasswordChanged(boolean passwordChanged) {
        this.passwordChanged = passwordChanged;
    }
}
