package interface_adapter.login_interface_adapter.home;

import use_case.login_use_case.change_password.ChangePasswordOutputBoundary;
import use_case.login_use_case.change_password.ChangePasswordOutputData;

/**
 * The Presenter for the Change Password Use Case.
 */
public class ChangePasswordPresenter implements ChangePasswordOutputBoundary {

    private final HomeViewModel homeViewModel;

    public ChangePasswordPresenter(HomeViewModel homeViewModel) {
        this.homeViewModel = homeViewModel;
    }

    @Override
    public void prepareSuccessView(ChangePasswordOutputData outputData) {
        homeViewModel.getState().setPassword("");
        homeViewModel.getState().setPasswordError(null);
        homeViewModel.notifyPasswordChangeUpdate();
    }

    @Override
    public void prepareFailView(String error) {
        homeViewModel.getState().setPasswordError(error);
        homeViewModel.notifyPasswordChangeUpdate();
    }
}