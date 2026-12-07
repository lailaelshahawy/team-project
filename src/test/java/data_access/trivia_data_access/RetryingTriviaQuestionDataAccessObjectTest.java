package data_access.trivia_data_access;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import entity.trivia_entity.TriviaQuestion;
import java.util.List;
import org.junit.Test;
import use_case.trivia_use_case.TriviaTestData;
import use_case.trivia_use_case.start_trivia_quiz.StartTriviaQuizDataAccessInterface;

public class RetryingTriviaQuestionDataAccessObjectTest {

    /** Fake question source that fails a set number of times, then returns questions. */
    private static class FlakySource implements StartTriviaQuizDataAccessInterface {
        private final int failuresBeforeSuccess;
        private final List<TriviaQuestion> questions = TriviaTestData.questions(10);
        private int calls;
        private String lastCategory;
        private String lastDifficulty;

        FlakySource(int failuresBeforeSuccess) {
            this.failuresBeforeSuccess = failuresBeforeSuccess;
        }

        @Override
        public List<TriviaQuestion> fetchQuestions(String category, String difficulty) {
            calls++;
            lastCategory = category;
            lastDifficulty = difficulty;
            if (calls <= failuresBeforeSuccess) {
                throw new IllegalStateException("Failure " + calls);
            }
            return questions;
        }
    }

    @Test
    public void returnsQuestionsOnFirstTryWithoutRetrying() {
        FlakySource source = new FlakySource(0);

        List<TriviaQuestion> result =
                new RetryingTriviaQuestionDataAccessObject(source, 3, 0).fetchQuestions("science", "easy");

        assertSame(source.questions, result);
        assertEquals(1, source.calls);
        assertEquals("science", source.lastCategory);
        assertEquals("easy", source.lastDifficulty);
    }

    @Test
    public void retriesAfterFailuresAndReturnsQuestions() {
        FlakySource source = new FlakySource(2);

        List<TriviaQuestion> result =
                new RetryingTriviaQuestionDataAccessObject(source, 3, 0).fetchQuestions("history", "hard");

        assertSame(source.questions, result);
        assertEquals(3, source.calls);
    }

    @Test
    public void waitsBetweenAttemptsWhenDelayIsSet() {
        FlakySource source = new FlakySource(1);

        List<TriviaQuestion> result =
                new RetryingTriviaQuestionDataAccessObject(source, 2, 1).fetchQuestions("music", "medium");

        assertSame(source.questions, result);
        assertEquals(2, source.calls);
    }

    @Test
    public void givesUpAfterMaxAttemptsAndThrowsLastError() {
        FlakySource source = new FlakySource(Integer.MAX_VALUE);

        try {
            new RetryingTriviaQuestionDataAccessObject(source, 3, 0).fetchQuestions("science", "easy");
            fail("Expected an IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Failure 3", ex.getMessage());
        }
        assertEquals(3, source.calls);
    }

    @Test
    public void stopsRetryingWhenInterrupted() {
        FlakySource source = new FlakySource(Integer.MAX_VALUE);
        Thread.currentThread().interrupt();

        try {
            new RetryingTriviaQuestionDataAccessObject(source, 3, 1).fetchQuestions("science", "easy");
            fail("Expected an IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Question request interrupted.", ex.getMessage());
            assertTrue(Thread.interrupted());
        }
        assertEquals(1, source.calls);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsFewerThanOneAttempt() {
        new RetryingTriviaQuestionDataAccessObject(new FlakySource(0), 0, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsNegativeDelay() {
        new RetryingTriviaQuestionDataAccessObject(new FlakySource(0), 3, -1);
    }
}
