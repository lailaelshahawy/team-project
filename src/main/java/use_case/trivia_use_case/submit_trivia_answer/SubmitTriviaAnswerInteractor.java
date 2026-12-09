package use_case.trivia_use_case.submit_trivia_answer;

import entity.trivia_entity.TriviaQuestion;
import entity.trivia_entity.TriviaSession;
import java.util.List;

/**
 * Checks the player's answer, updates the score, and saves the result when the quiz ends.
 */
public class SubmitTriviaAnswerInteractor implements SubmitTriviaAnswerInputBoundary {
    private final SubmitTriviaAnswerDataAccessInterface sessionDataAccess;
    private final SubmitTriviaAnswerOutputBoundary presenter;
    private final TriviaResultDataAccessInterface resultDataAccess;

    /**
     * Creates the interactor with where the quiz session lives, who to present to, and where to
     * save results.
     */
    public SubmitTriviaAnswerInteractor(SubmitTriviaAnswerDataAccessInterface sessionDataAccess,
                                        SubmitTriviaAnswerOutputBoundary presenter,
                                        TriviaResultDataAccessInterface resultDataAccess) {
        this.sessionDataAccess = sessionDataAccess;
        this.presenter = presenter;
        this.resultDataAccess = resultDataAccess;
    }

    @Override
    public void execute(SubmitTriviaAnswerInputData input) {
        TriviaSession session = sessionDataAccess.getSession();
        if (session == null) {
            presenter.prepareFailView("There is no quiz in progress. Start a quiz first.");
            return;
        }

        TriviaQuestion answered;
        boolean correct;
        try {
            answered = session.getCurrentQuestion();
            correct = session.submitAnswer(input.getSelectedAnswer());
        } catch (IllegalStateException | IllegalArgumentException ex) {
            // The entity enforces the rules: quiz already finished, or not a valid option.
            presenter.prepareFailView(ex.getMessage());
            return;
        }
        sessionDataAccess.saveSession(session);

        SubmitTriviaAnswerOutputData output;
        if (session.isComplete()) {
            // Only logged-in players get a score saved to their progress.
            String username = resultDataAccess.getCurrentUsername();
            if (username != null && !username.isBlank()) {
                resultDataAccess.saveTriviaResult(
                        username, session.getScore(), TriviaSession.QUESTION_COUNT);
            }
            output = new SubmitTriviaAnswerOutputData(correct, answered.getCorrectAnswer(),
                    session.getScore(), TriviaSession.QUESTION_COUNT, true,
                    0, "", List.of());
        } else {
            TriviaQuestion next = session.getCurrentQuestion();
            output = new SubmitTriviaAnswerOutputData(correct, answered.getCorrectAnswer(),
                    session.getScore(), TriviaSession.QUESTION_COUNT, false,
                    session.getAnsweredCount() + 1, next.getQuestionText(), next.getOptions());
        }
        presenter.prepareSuccessView(output);
    }
}
