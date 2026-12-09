package use_case.trivia_use_case.start_trivia_quiz;

/**
 * How the Start Trivia Quiz use case reports its outcome.
 */
public interface StartTriviaQuizOutputBoundary {
    /**
     * Shows the first question of the new quiz.
     */
    void prepareSuccessView(StartTriviaQuizOutputData output);

    /**
     * Shows why the quiz could not start.
     */
    void prepareFailView(String message);
}
