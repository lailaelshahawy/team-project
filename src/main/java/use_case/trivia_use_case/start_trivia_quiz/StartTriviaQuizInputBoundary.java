package use_case.trivia_use_case.start_trivia_quiz;

/**
 * The entry point to the Start Trivia Quiz use case.
 */
public interface StartTriviaQuizInputBoundary {
    /**
     * Starts a new quiz using the given input.
     */
    void execute(StartTriviaQuizInputData input);
}
