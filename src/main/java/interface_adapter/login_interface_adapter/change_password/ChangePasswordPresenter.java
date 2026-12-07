package interface_adapter.login_interface_adapter.change_password;

import use_case.login_use_case.change_password.ChangePasswordOutputBoundary;
import use_case.login_use_case.change_password.ChangePasswordOutputData;

/**
 * The Presenter for the Change Password Use Case.
 */
public class ChangePasswordPresenter implements ChangePasswordOutputBoundary {

    private final ChangePasswordViewModel changePasswordViewModel;

    public ChangePasswordPresenter(ChangePasswordViewModel changePasswordViewModel) {
        this.changePasswordViewModel = changePasswordViewModel;
    }

    @Override
    public void prepareSuccessView(ChangePasswordOutputData outputData) {
        changePasswordViewModel.getState().setPassword("");
        changePasswordViewModel.getState().setPasswordError(null);
        changePasswordViewModel.getState().setPasswordChanged(true);
        changePasswordViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String error) {
        changePasswordViewModel.getState().setPasswordError(error);
        changePasswordViewModel.getState().setPasswordChanged(false);
        changePasswordViewModel.notifyStateChanged();
    }
}