package data_access.trivia_data_access;

import java.time.LocalDateTime;
import use_case.login_use_case.login.LoginUserDataAccessInterface;
import entity.progress_tracker_entity.ScoreRecord;
import use_case.progress_tracker_use_case.ViewProgressDataAccessInterface;
import use_case.trivia_use_case.submit_trivia_answer.TriviaResultDataAccessInterface;

/**
 * Connects the trivia use case to the existing login and progress-tracking storage.
 * Trivia only knows about TriviaResultDataAccessInterface; this class translates its calls
 * into the login and progress data access interfaces, so the trivia interactor never
 * depends on another use case directly.
 */
public class TriviaResultDataAccessObject implements TriviaResultDataAccessInterface {
    private static final String GAME_NAME = "Trivia";

    private final LoginUserDataAccessInterface userDataAccess;
    private final ViewProgressDataAccessInterface progressDataAccess;

    /**
     * Creates the adapter from the existing user and progress data access objects.
     */
    public TriviaResultDataAccessObject(LoginUserDataAccessInterface userDataAccess,
                                        ViewProgressDataAccessInterface progressDataAccess) {
        this.userDataAccess = userDataAccess;
        this.progressDataAccess = progressDataAccess;
    }

    @Override
    public String getCurrentUsername() {
        return userDataAccess.getCurrentUsername();
    }

    @Override
    public void saveTriviaResult(String username, int score, int maxScore) {
        progressDataAccess.saveScoreRecord(
                new ScoreRecord(username, GAME_NAME, score, maxScore, LocalDateTime.now()));
    }
}
