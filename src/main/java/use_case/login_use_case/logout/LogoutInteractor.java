package use_case.login_use_case.logout;

import use_case.login_use_case.login.LoginInputBoundary;
import use_case.login_use_case.login.LoginInputData;

/**
 * The Logout Interactor.
 */
public class LogoutInteractor implements LogoutInputBoundary, LoginInputBoundary {
    private LogoutUserDataAccessInterface userDataAccessObject;
    private LogoutOutputBoundary logoutPresenter;

    /**
     * Constructs an interactor for the Logout Use Case.
     *
     * @param userDataAccessInterface the interface for accessing user data
     * @param logoutOutputBoundary the output boundary for presenting the logout results
     */
    public LogoutInteractor(LogoutUserDataAccessInterface userDataAccessInterface,
                            LogoutOutputBoundary logoutOutputBoundary) {
        this.userDataAccessObject = userDataAccessInterface;
        this.logoutPresenter = logoutOutputBoundary;
    }

    @Override
    public void execute() {
        // * set the current username to null in the DAO
        String username = userDataAccessObject.getCurrentUsername();
        userDataAccessObject.setCurrentUsername(null);
        // * instantiate the `LogoutOutputData`, which needs to contain the username.
        LogoutOutputData logoutOutputData = new LogoutOutputData(username);
        // * tell the presenter to prepare a success view.
        logoutPresenter.prepareSuccessView(logoutOutputData);

    }

    @Override
    public void execute(LoginInputData loginInputData) {

    }
}

