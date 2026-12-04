package use_case.submit_trivia_answer;

import entity.trivia_entity.TriviaQuestion;
import entity.trivia_entity.TriviaSession;
import java.time.LocalDateTime;
import use_case.progress_tracker.ScoreRecord;
import use_case.progress_tracker.ViewProgressDataAccessInterface;
import use_case.login_use_case.login.LoginUserDataAccessInterface;

import java.util.List;

public class SubmitTriviaAnswerInteractor implements SubmitTriviaAnswerInputBoundary {
    private final SubmitTriviaAnswerDataAccessInterface sessionDataAccess;
    private final SubmitTriviaAnswerOutputBoundary presenter;
    private final LoginUserDataAccessInterface userDataAccess;
    private final ViewProgressDataAccessInterface progressDataAccess;

    public SubmitTriviaAnswerInteractor(SubmitTriviaAnswerDataAccessInterface sessionDataAccess,
                                        SubmitTriviaAnswerOutputBoundary presenter,
                                        LoginUserDataAccessInterface userDataAccess,
                                        ViewProgressDataAccessInterface progressDataAccess) {
        this.sessionDataAccess = sessionDataAccess;
        this.presenter = presenter;
        this.userDataAccess = userDataAccess;
        this.progressDataAccess = progressDataAccess;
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
            String username = userDataAccess.getCurrentUsername();
            if (username != null && !username.isBlank()) {
                progressDataAccess.saveScoreRecord(new ScoreRecord(
                        username,
                        "Trivia",
                        session.getScore(),
                        TriviaSession.QUESTION_COUNT,
                        LocalDateTime.now()
                ));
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
