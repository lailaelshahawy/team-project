package interface_adapter.trivia_interface_adapter.submit_trivia_answer;

import use_case.trivia_use_case.submit_trivia_answer.SubmitTriviaAnswerInputBoundary;
import use_case.trivia_use_case.submit_trivia_answer.SubmitTriviaAnswerInputData;

/**
 * Passes the player's selected answer to the Submit Trivia Answer use case.
 */
public class SubmitTriviaAnswerController {
    private final SubmitTriviaAnswerInputBoundary interactor;

    /**
     * Creates a controller that sends requests to the given interactor.
     */
    public SubmitTriviaAnswerController(SubmitTriviaAnswerInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Submits the player's answer to the current question.
     *
     * @param selectedAnswer the option the player picked, or null if they picked nothing
     */
    public void submit(String selectedAnswer) {
        interactor.execute(new SubmitTriviaAnswerInputData(selectedAnswer));
    }
}
