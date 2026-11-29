package logout;

import login_data_access.InMemoryUserDataAccessObject;
import login_entity.UserFactory;
import login_entity.User;
import login_use_case.login.LoginInputBoundary;
import login_use_case.logout.LogoutInputBoundary;
import login_use_case.logout.LogoutInteractor;
import login_use_case.logout.LogoutOutputBoundary;
import login_use_case.logout.LogoutOutputData;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LogoutInteractorTest {

    @Test
    void successTest() {
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        //Add Player to data access repository before log in for success case.
        UserFactory factory = new UserFactory();
        User user = factory.create("Player", "password");
        userRepository.save(user);
        userRepository.setCurrentUsername("Player");

        LogoutOutputBoundary successPresenter = new LogoutOutputBoundary() {
            @Override
            public void prepareSuccessView(LogoutOutputData outputData) {
                assertEquals("Player", user.getName());
                assertNull(userRepository.getCurrentUsername());
            }
        };
        LogoutInputBoundary interactor = new LogoutInteractor(userRepository, successPresenter);
        interactor.execute();
        assertNull(userRepository.getCurrentUsername());
    }
}


// test already logged out case...