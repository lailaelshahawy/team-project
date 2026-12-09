package use_case.trivia_use_case.submit_trivia_answer;

/**
 * The entry point to the Submit Trivia Answer use case.
 */
public interface SubmitTriviaAnswerInputBoundary {
    /**
     * Submits the player's answer to the current question.
     */
    void execute(SubmitTriviaAnswerInputData input);
}
