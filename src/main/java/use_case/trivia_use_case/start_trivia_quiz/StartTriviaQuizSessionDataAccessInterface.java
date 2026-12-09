package use_case.trivia_use_case.start_trivia_quiz;

import entity.trivia_entity.TriviaSession;

/**
 * Where the Start Trivia Quiz use case stores the quiz it has just created,
 * so that later use cases (Submit Answer, Review Results) can find it.
 */
public interface StartTriviaQuizSessionDataAccessInterface {
    /**
     * Stores the new quiz session so later use cases can find it.
     */
    void saveSession(TriviaSession session);
}
