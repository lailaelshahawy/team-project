package interface_adapter.trivia_interface_adapter.start_trivia_quiz;

import use_case.trivia_use_case.start_trivia_quiz.StartTriviaQuizInputBoundary;
import use_case.trivia_use_case.start_trivia_quiz.StartTriviaQuizInputData;

/**
 * Passes the player's chosen category and difficulty to the Start Trivia Quiz use case.
 */
public class StartTriviaQuizController {
    private final StartTriviaQuizInputBoundary interactor;

    /**
     * Creates a controller that sends requests to the given interactor.
     */
    public StartTriviaQuizController(StartTriviaQuizInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Starts a new quiz with the chosen category and difficulty.
     */
    public void start(String category, String difficulty) {
        interactor.execute(new StartTriviaQuizInputData(category, difficulty));
    }
}
