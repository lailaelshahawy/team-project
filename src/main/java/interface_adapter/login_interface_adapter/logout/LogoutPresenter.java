package interface_adapter.login_interface_adapter.logout;

import interface_adapter.login_interface_adapter.ViewManagerModel;
import interface_adapter.login_interface_adapter.home.HomeState;
import interface_adapter.login_interface_adapter.home.HomeViewModel;
import interface_adapter.login_interface_adapter.login.LoginState;
import interface_adapter.login_interface_adapter.login.LoginViewModel;
import use_case.login_use_case.logout.LogoutOutputBoundary;
import use_case.login_use_case.logout.LogoutOutputData;

/**
 * The Presenter for the Logout Use Case.
 */
public class LogoutPresenter implements LogoutOutputBoundary {

    private HomeViewModel homeViewModel;
    private ViewManagerModel viewManagerModel;
    private LoginViewModel loginViewModel;

    public LogoutPresenter(ViewManagerModel viewManagerModel,
                           HomeViewModel homeViewModel,
                           LoginViewModel loginViewModel) {
        this.viewManagerModel = viewManagerModel;
        this.homeViewModel = homeViewModel;
        this.loginViewModel = loginViewModel;    }

    @Override
    public void prepareSuccessView(LogoutOutputData response) {
        // We need to switch to the login view, which should have
        // an empty username and password.

        // We also need to set the username in the HomeState to
        // the empty string.

        // have prepareSuccessView update the HomeState
        // 1. get the HomeState out of the appropriate View Model,
        final HomeState homeState = homeViewModel.getState();
        // 2. set the username in the state to the empty string
        homeState.setUsername("");
        homeState.setPassword("");        // 3. notify so that the View that is listening is updated.
        this.homeViewModel.notifyStateChanged();

        // have prepareSuccessView update the LoginState
        // 1. get the LoginState out of the appropriate View Model,
        final LoginState loginState = loginViewModel.getState();
        // 2. set the username in the state to be the username of the user that just logged out,
        loginState.setUsername(response.getUsername());
        loginState.setPassword("");
        // 3. notify so that the View that is listening is updated.
        loginViewModel.notifyStateChanged();

        // This code tells the View Manager to switch to the LoginView.
        this.viewManagerModel.setState(LoginViewModel.VIEW_NAME);
        this.viewManagerModel.notifyViewChanged();
    }
}
