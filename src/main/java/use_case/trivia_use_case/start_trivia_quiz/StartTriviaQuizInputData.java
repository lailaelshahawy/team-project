package use_case.trivia_use_case.start_trivia_quiz;

/**
 * The category and difficulty the player chose for a new quiz.
 */
public class StartTriviaQuizInputData {
    private final String category;
    private final String difficulty;

    /**
     * Creates the input with the chosen category and difficulty.
     */
    public StartTriviaQuizInputData(String category, String difficulty) {
        this.category = category;
        this.difficulty = difficulty;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
