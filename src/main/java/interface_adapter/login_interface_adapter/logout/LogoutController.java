package interface_adapter.login_interface_adapter.logout;

import use_case.login_use_case.logout.LogoutInputBoundary;

/**
 * The controller for the Logout Use Case.
 */
public class LogoutController {

    private LogoutInputBoundary logoutUseCaseInteractor;

    /**
     * Constructs a controller for the Logout Use Case.
     *
     * @param logoutUseCaseInteractor the input boundary for the Logout Use Case
     */
    public LogoutController(LogoutInputBoundary logoutUseCaseInteractor) {
        this.logoutUseCaseInteractor = logoutUseCaseInteractor;
    }

    /**
     * Executes the Logout Use Case.
     */
    public void execute() {
        logoutUseCaseInteractor.execute();
    }
}
