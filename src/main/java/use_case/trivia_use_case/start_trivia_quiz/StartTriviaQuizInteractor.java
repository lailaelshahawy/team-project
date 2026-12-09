package use_case.trivia_use_case.start_trivia_quiz;

import entity.trivia_entity.TriviaQuestion;
import entity.trivia_entity.TriviaSession;

/**
 * Fetches ten questions, starts a new quiz session, and shows the first question.
 */
public class StartTriviaQuizInteractor implements StartTriviaQuizInputBoundary {
    private final StartTriviaQuizDataAccessInterface questionDataAccess;
    private final StartTriviaQuizSessionDataAccessInterface sessionDataAccess;
    private final StartTriviaQuizOutputBoundary presenter;

    /**
     * Creates the interactor with where to get questions, where to store the session, and who to
     * present to.
     */
    public StartTriviaQuizInteractor(StartTriviaQuizDataAccessInterface questionDataAccess,
                                     StartTriviaQuizSessionDataAccessInterface sessionDataAccess,
                                     StartTriviaQuizOutputBoundary presenter) {
        this.questionDataAccess = questionDataAccess;
        this.sessionDataAccess = sessionDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(StartTriviaQuizInputData input) {
        TriviaSession session;
        try {
            session = new TriviaSession(questionDataAccess.fetchQuestions(
                    input.getCategory(), input.getDifficulty()));
        } catch (IllegalStateException | IllegalArgumentException ex) {
            presenter.prepareFailView(ex.getMessage());
            return;
        }
        sessionDataAccess.saveSession(session);

        TriviaQuestion first = session.getCurrentQuestion();
        presenter.prepareSuccessView(new StartTriviaQuizOutputData(
                session.getAnsweredCount() + 1, TriviaSession.QUESTION_COUNT,
                first.getQuestionText(), first.getOptions()));
    }
}
