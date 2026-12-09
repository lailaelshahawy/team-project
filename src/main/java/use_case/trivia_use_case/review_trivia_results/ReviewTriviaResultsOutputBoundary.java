package use_case.trivia_use_case.review_trivia_results;

/**
 * How the Review Trivia Results use case reports its outcome.
 */
public interface ReviewTriviaResultsOutputBoundary {
    /**
     * Shows the final score and the review of every question.
     */
    void prepareSuccessView(ReviewTriviaResultsOutputData output);

    /**
     * Shows why the results could not be reviewed.
     */
    void prepareFailView(String message);
}
