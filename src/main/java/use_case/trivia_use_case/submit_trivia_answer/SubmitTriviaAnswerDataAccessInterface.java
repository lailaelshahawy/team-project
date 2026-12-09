package use_case.trivia_use_case.submit_trivia_answer;

import entity.trivia_entity.TriviaSession;

/**
 * What the Submit Trivia Answer use case needs: the quiz in progress.
 */
public interface SubmitTriviaAnswerDataAccessInterface {
    /**
     * Returns the quiz in progress, or null if no quiz has been started.
     */
    TriviaSession getSession();

    /**
     * Stores the updated quiz session.
     */
    void saveSession(TriviaSession session);
}
