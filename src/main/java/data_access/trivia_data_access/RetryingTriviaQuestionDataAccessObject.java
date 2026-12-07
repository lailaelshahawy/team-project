package data_access.trivia_data_access;

import entity.trivia_entity.TriviaQuestion;
import java.util.List;
import use_case.trivia_use_case.start_trivia_quiz.StartTriviaQuizDataAccessInterface;

/**
 * Decorator that adds automatic retries to another trivia question source.
 *
 * <p>It implements the same interface as the source it wraps, so the Start Trivia Quiz
 * interactor cannot tell the difference. If a request fails (for example, a brief network
 * problem), it waits and tries again, up to a maximum number of attempts. If every attempt
 * fails, it throws the last error, so the player still sees the usual error message.</p>
 */
public class RetryingTriviaQuestionDataAccessObject implements StartTriviaQuizDataAccessInterface {
    private final StartTriviaQuizDataAccessInterface wrapped;
    private final int maxAttempts;
    private final long delayMillis;

    /**
     * Wraps a question source with retries.
     *
     * @param wrapped the question source to decorate, such as the Trivia API data access object
     * @param maxAttempts how many times to try in total; must be at least 1
     * @param delayMillis how long to wait between attempts, in milliseconds; must not be negative
     * @throws IllegalArgumentException if maxAttempts is less than 1 or delayMillis is negative
     */
    public RetryingTriviaQuestionDataAccessObject(StartTriviaQuizDataAccessInterface wrapped,
                                                  int maxAttempts, long delayMillis) {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be at least 1.");
        }
        if (delayMillis < 0) {
            throw new IllegalArgumentException("delayMillis must not be negative.");
        }
        this.wrapped = wrapped;
        this.maxAttempts = maxAttempts;
        this.delayMillis = delayMillis;
    }

    @Override
    public List<TriviaQuestion> fetchQuestions(String category, String difficulty) {
        int attempt = 1;
        while (true) {
            try {
                return wrapped.fetchQuestions(category, difficulty);
            } catch (IllegalStateException ex) {
                if (attempt >= maxAttempts) {
                    // Out of attempts: pass the last error on so the player sees it.
                    throw ex;
                }
                attempt++;
                waitBeforeRetry();
            }
        }
    }

    private void waitBeforeRetry() {
        if (delayMillis == 0) {
            return;
        }
        try {
            Thread.sleep(delayMillis);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Question request interrupted.", ex);
        }
    }
}
