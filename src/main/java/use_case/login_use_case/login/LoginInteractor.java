package use_case.login_use_case.login;

import entity.login_entity.User;

/**
 * The Login Interactor.
 */
public class LoginInteractor implements LoginInputBoundary {
    private final LoginUserDataAccessInterface userDataAccessObject;
    private final LoginOutputBoundary loginPresenter;

    /**
     * Constructs an interactor for the Login Use Case.
     *
     * @param userDataAccessInterface the interface for accessing user data
     * @param loginOutputBoundary the output boundary for presenting the login results
     */
    public LoginInteractor(LoginUserDataAccessInterface userDataAccessInterface,
                           LoginOutputBoundary loginOutputBoundary) {
        this.userDataAccessObject = userDataAccessInterface;
        this.loginPresenter = loginOutputBoundary;
    }

    @Override
    public void execute(LoginInputData loginInputData) {
        final String username = loginInputData.getUsername();
        final String password = loginInputData.getPassword();

        if (loginInputData.getUsername().contains(",")) {
            loginPresenter.prepareFailView(username + ": Username cannot contain commas.");
        } else if (loginInputData.getPassword().contains(",")) {
            loginPresenter.prepareFailView(password + ": Password cannot contain commas.");
        } else if (!userDataAccessObject. existsByName(username)) {
            loginPresenter.prepareFailView(username + ": Account does not exist.");
        } else {
            final String pwd = userDataAccessObject.get(username).getPassword();
            if (!password.equals(pwd)) {
                loginPresenter.prepareFailView("Incorrect password for \"" + username + "\".");
            } else {

                final User user = userDataAccessObject.get(loginInputData.getUsername());

                userDataAccessObject.setCurrentUsername(username);

                final LoginOutputData loginOutputData = new LoginOutputData(user.getName());
                loginPresenter.prepareSuccessView(loginOutputData);
            }
        }
    }
}
