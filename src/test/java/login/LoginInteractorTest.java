package login;

import data_access.login_data_access.InMemoryUserDataAccessObject;
import entity.login_entity.UserFactory;
import entity.login_entity.User;
import org.junit.jupiter.api.Test;
import use_case.login_use_case.login.*;

import static org.junit.jupiter.api.Assertions.*;

public class LoginInteractorTest {

    @Test
    void successTest() {
        LoginInputData inputData = new LoginInputData("Player", "password");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        // Add Player to the data access repository before log in success test.
        UserFactory factory = new UserFactory();
        User user = factory.create("Player", "password");
        userRepository.save(user);

        //Create successPresenter to test whether we get expected results from test case.
        LoginOutputBoundary successPresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                assertEquals("Player", user.getUsername());
                assertEquals("Player", userRepository.getCurrentUsername());
            }
            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected.");
            }
        };

        LoginInputBoundary interactor = new LoginInteractor(userRepository, successPresenter);
        interactor.execute(inputData);
        }

    @Test
    void failurePasswordMisMatchTest() {
        LoginInputData inputData = new LoginInputData("Player", "wrong");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        //Add Player to data access repository before log in, and passwords shouldn't match.
        UserFactory factory = new UserFactory();
        User user = factory.create("Player", "password");
        userRepository.save(user);

        //Create presenter to test the test case works as expected.
        LoginOutputBoundary failurePresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("Incorrect password for \"Player\".", error);
            }
        };

        LoginInputBoundary interactor = new LoginInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void failureUserDoesNotExistTest() {
            LoginInputData inputData = new LoginInputData("Player", "password");
            LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

            LoginOutputBoundary failurePresenter = new LoginOutputBoundary() {
                @Override
                public void prepareSuccessView(LoginOutputData user) {
                    fail("Use case success is unexpected.");
                }

                @Override
                public void prepareFailView(String error) {
                    assertEquals("Player: Account does not exist.", error);
                }
            };
            LoginInputBoundary interactor = new LoginInteractor(userRepository, failurePresenter);
            interactor.execute(inputData);
    }

    @Test
    void failureUsernameContainsCommaTest() {
        LoginInputData inputData = new LoginInputData("Player,Name", "password");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();


        LoginOutputBoundary failurePresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("Player,Name: Username cannot contain commas.", error);
            }
        };
        LoginInputBoundary interactor = new LoginInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void failurePasswordContainsCommaTest() {
        LoginInputData inputData = new LoginInputData("Player", "pass,word");
        LoginUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();


        LoginOutputBoundary failurePresenter = new LoginOutputBoundary() {
            @Override
            public void prepareSuccessView(LoginOutputData user) {
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("pass,word: Password cannot contain commas.", error);
            }
        };
        LoginInputBoundary interactor = new LoginInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);
    }
}
