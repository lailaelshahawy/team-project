package signup;

import data_access.login_data_access.InMemoryUserDataAccessObject;
import entity.login_entity.UserFactory;
import entity.login_entity.User;
import org.junit.jupiter.api.Test;
import use_case.login_use_case.signup.*;

import static org.junit.jupiter.api.Assertions.*;

public class SignupInteractorTest {

    private static class OutputRecorder implements SignupOutputBoundary {
        SignupOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(SignupOutputData data) {
            success = data;
        }

        @Override
        public void prepareFailView(String error) {
            failure = error;
        }

        @Override
        public void switchToLoginView() {

        }
    }

    @Test
    void successTest() {
        SignupInputData inputData = new SignupInputData("Player", "password", "password");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, new UserFactory());
        interactor.execute(inputData);

        assertNotNull(recorder.success);
        assertEquals("Player", recorder.success.getUsername());
        assertNull(recorder.failure);
        assertTrue(userRepository.existsByName("Player"));
    }

    @Test
    void failurePasswordMismatchTest() {
        SignupInputData inputData = new SignupInputData("Player", "password", "wrong");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, new UserFactory());
        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Passwords don't match.", recorder.failure);
        assertFalse(userRepository.existsByName("Player"));
    }

    @Test
    void failureUserExistsTest() {
        SignupInputData inputData = new SignupInputData("Player", "password","password");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();
        User user = factory.create("Player", "pwd");
        userRepository.save(user);

        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, factory);
        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("User already exists.", recorder.failure);
        assertTrue(userRepository.existsByName("Player"));
    }

    @Test
    void failurePasswordEmptyTest() {
        SignupInputData inputData = new SignupInputData("Player,Name", "", "");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();

        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, factory);
        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("New password cannot be empty.", recorder.failure);
        assertFalse(userRepository.existsByName("Player"));
    }

    @Test
    void failureUsernameEmptyTest() {
        SignupInputData inputData = new SignupInputData("", "password", "password");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();

        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, factory);
        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Username cannot be empty.", recorder.failure);
        assertFalse(userRepository.existsByName(""));
    }

    @Test
    void failureUsernameContainsCommaTest() {
        SignupInputData inputData = new SignupInputData("Player,Name", "password", "password");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();

        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, factory);
        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Username cannot contain commas.", recorder.failure);
        assertFalse(userRepository.existsByName("Player,Name"));
    }

    @Test
    void failurePasswordContainsCommaTest() {
        SignupInputData inputData = new SignupInputData("Player", "pass,word", "pass,word");
        SignupUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        UserFactory factory = new UserFactory();

        OutputRecorder recorder = new OutputRecorder();

        SignupInputBoundary interactor = new SignupInteractor(userRepository, recorder, factory);
        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Password cannot contain commas.", recorder.failure);
        assertFalse(userRepository.existsByName("Player"));
    }

}
