package interface_adapter.trivia_interface_adapter.review_trivia_results;

import use_case.trivia_use_case.review_trivia_results.ReviewTriviaResultsInputBoundary;

/**
 * Passes the player's request to review their results to the Review Trivia Results use case.
 */
public class ReviewTriviaResultsController {
    private final ReviewTriviaResultsInputBoundary interactor;

    /**
     * Creates a controller that sends requests to the given interactor.
     */
    public ReviewTriviaResultsController(ReviewTriviaResultsInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Asks the use case to show the results of the finished quiz.
     */
    public void review() {
        interactor.execute();
    }
}
