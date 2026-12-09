package view.login_view;

import interface_adapter.login_interface_adapter.change_password.ChangePasswordController;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordState;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordViewModel;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordViewModelListener;
import interface_adapter.login_interface_adapter.logout.LogoutController;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

/**
 * The view for the Change Password Use Case.
 * Displays the password change form and responds to state changes
 * in the Change Password View Model.
 */
public class ChangePasswordView extends JPanel
        implements ChangePasswordViewModelListener {

    private final ChangePasswordViewModel changePasswordViewModel;
    private ChangePasswordController changePasswordController;
    private LogoutController logoutController;
    private final JLabel title = new JLabel("Change Password");
    private final JLabel passwordLabel = new JLabel("Enter your new password:");
    private final JPasswordField passwordField = new JPasswordField(15);
    private final JButton changePasswordButton = new JButton("Change Password");
    private final JButton backButton = new JButton("Back to Login");
    private final JLabel passwordErrorLabel = new JLabel();

    /**
     * Constructs the Change Password View and registers it as a listener
     * to receive state change notifications.
     *
     * @param changePasswordViewModel the view model for the Change Password View
     */
    public ChangePasswordView(ChangePasswordViewModel changePasswordViewModel) {
        this.changePasswordViewModel = changePasswordViewModel;
        this.changePasswordViewModel.addListener(this);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        changePasswordButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordErrorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField.setMaximumSize(new Dimension(200, 30));

        this.add(Box.createVerticalGlue());

        this.add(title);
        this.add(Box.createVerticalStrut(25));

        this.add(passwordLabel);
        this.add(Box.createVerticalStrut(10));

        this.add(passwordField);
        this.add(passwordErrorLabel);
        this.add(Box.createVerticalStrut(15));

        this.add(changePasswordButton);
        this.add(Box.createVerticalStrut(10));

        this.add(backButton);

        this.add(Box.createVerticalGlue());

        changePasswordButton.addActionListener(e -> { String password =
                new String(passwordField.getPassword());

            ChangePasswordState state = changePasswordViewModel.getState();
            state.setPassword(password);

            changePasswordController.execute(password, state.getUsername());
        });

        backButton.addActionListener(e -> {
            ChangePasswordState state = changePasswordViewModel.getState();

            state.setUsername("");
            state.setPassword("");
            state.setPasswordError(null);

            changePasswordViewModel.notifyStateChanged();

            logoutController.execute();
        });
    }

    public void setChangePasswordController(
            ChangePasswordController changePasswordController) {
        this.changePasswordController = changePasswordController;
    }

    public void setLogoutController(LogoutController logoutController) {
        this.logoutController = logoutController;
    }

    @Override
    public void stateChanged() {
        ChangePasswordState state = changePasswordViewModel.getState();

        passwordErrorLabel.setText(state.getPasswordError());
        passwordField.setText(state.getPassword());

        if (state.isPasswordChanged()) {
            state.setPasswordChanged(false);

            JOptionPane.showMessageDialog(this,
                    "Password updated successfully! Please log in again.");

            state.setUsername("");
            state.setPassword("");
            state.setPasswordError(null);

            logoutController.execute();
        }
    }

}