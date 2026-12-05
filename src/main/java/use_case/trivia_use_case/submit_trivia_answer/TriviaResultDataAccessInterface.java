package use_case.trivia_use_case.submit_trivia_answer;

/**
 * What the Submit Trivia Answer use case needs in order to record a finished quiz:
 * who is playing, and somewhere to save their score.
 * Kept separate from the session interface so each data access class only
 * implements what it is actually responsible for (Interface Segregation).
 */
public interface TriviaResultDataAccessInterface {
    /**
     * Returns the logged-in player's username, or null if nobody is logged in.
     */
    String getCurrentUsername();

    /**
     * Saves the result of a finished trivia quiz for the given player.
     *
     * @param username the player who finished the quiz
     * @param score    how many questions they answered correctly
     * @param maxScore how many questions the quiz had
     */
    void saveTriviaResult(String username, int score, int maxScore);
}
