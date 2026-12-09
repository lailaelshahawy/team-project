package use_case.trivia_use_case.submit_trivia_answer;

/**
 * The answer the player selected for the current question.
 */
public class SubmitTriviaAnswerInputData {
    private final String selectedAnswer;

    /**
     * Creates the input with the selected answer, or null if nothing was selected.
     */
    public SubmitTriviaAnswerInputData(String selectedAnswer) {
        this.selectedAnswer = selectedAnswer;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }
}
