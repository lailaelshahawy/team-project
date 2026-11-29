package login;

import login_data_access.InMemoryUserDataAccessObject;
import login_entity.UserFactory;
import login_entity.User;
import login_use_case.login.*;
import org.junit.jupiter.api.Test;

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
}
