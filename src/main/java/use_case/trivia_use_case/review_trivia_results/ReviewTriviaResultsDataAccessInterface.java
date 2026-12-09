package use_case.trivia_use_case.review_trivia_results;

import entity.trivia_entity.TriviaSession;

/**
 * What the Review Trivia Results use case needs: the quiz to review.
 */
public interface ReviewTriviaResultsDataAccessInterface {
    /**
     * Returns the most recent quiz, or null if no quiz has been started.
     */
    TriviaSession getSession();
}
