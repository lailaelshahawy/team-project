package change_password;

import use_case.login_use_case.change_password.ChangePasswordOutputBoundary;
import use_case.login_use_case.change_password.ChangePasswordOutputData;
import data_access.login_data_access.InMemoryUserDataAccessObject;
import entity.login_entity.UserFactory;
import org.junit.jupiter.api.Test;
import use_case.login_use_case.change_password.ChangePasswordInputData;
import use_case.login_use_case.change_password.ChangePasswordInteractor;
import use_case.login_use_case.change_password.ChangePasswordInputBoundary;

import static org.junit.jupiter.api.Assertions.*;

public class ChangePasswordInteractorTest {
    private static class OutputRecorder implements ChangePasswordOutputBoundary {
        ChangePasswordOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(ChangePasswordOutputData data) {
            success = data;
        }

        @Override
        public void prepareFailView(String error) {
            failure = error;
        }
    }
    @Test
    void successTest() {
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();
        userRepository.save(factory.create("Player", "oldPassword"));

        OutputRecorder recorder = new OutputRecorder();

        ChangePasswordInputData inputData = new ChangePasswordInputData("newPassword", "Player");

        ChangePasswordInputBoundary interactor = new ChangePasswordInteractor(userRepository, recorder, factory);

        interactor.execute(inputData);

        assertNotNull(recorder.success);
        assertNull(recorder.failure);
        assertEquals("Player", recorder.success.getUsername());
        assertEquals("newPassword", userRepository.get("Player").getPassword());
    }

    @Test
    void emptyPasswordTest() {
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();
        userRepository.save(factory.create("Player", "oldPassword"));

        OutputRecorder recorder = new OutputRecorder();

        ChangePasswordInputData inputData = new ChangePasswordInputData("", "Player");

        ChangePasswordInputBoundary interactor = new ChangePasswordInteractor(userRepository, recorder, factory);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("oldPassword", userRepository.get("Player").getPassword());
    }

    @Test
    void otherUsersUnaffectedTest() {
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();
        userRepository.save(factory.create("Player1", "password1"));
        userRepository.save(factory.create("Player2", "password2"));

        OutputRecorder recorder = new OutputRecorder();

        ChangePasswordInputData inputData = new ChangePasswordInputData("newPassword", "Player1");

        ChangePasswordInputBoundary interactor = new ChangePasswordInteractor(userRepository, recorder, factory);

        interactor.execute(inputData);

        assertNotNull(recorder.success);
        assertNull(recorder.failure);
        assertEquals("newPassword", userRepository.get("Player1").getPassword());
        assertEquals("password2", userRepository.get("Player2").getPassword());
    }
}
