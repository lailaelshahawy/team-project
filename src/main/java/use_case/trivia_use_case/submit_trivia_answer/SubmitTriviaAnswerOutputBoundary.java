package use_case.trivia_use_case.submit_trivia_answer;

/**
 * How the Submit Trivia Answer use case reports its outcome.
 */
public interface SubmitTriviaAnswerOutputBoundary {
    /**
     * Shows whether the answer was correct and what comes next.
     */
    void prepareSuccessView(SubmitTriviaAnswerOutputData output);

    /**
     * Shows why the answer could not be submitted.
     */
    void prepareFailView(String message);
}
