package view_progress_interactor;

import entity.progress_tracker_entity.ScoreRecord;
import org.junit.Test;
import use_case.progress_tracker_use_case.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class ViewProgressInteractorTest {

    private static class FakeProgressDataAccess implements ViewProgressDataAccessInterface {
        private final List<ScoreRecord> records;

        FakeProgressDataAccess(List<ScoreRecord> records) {
            this.records = records;
        }

        @Override
        public void saveScoreRecord(ScoreRecord record) {
        }

        @Override
        public List<ScoreRecord> getRecordsForUser(String username) {
            return records;
        }
    }

    private static class RecordingPresenter implements ViewProgressOutputBoundary {
        ViewProgressOutputData successOutput;
        String failureMessage;

        @Override
        public void prepareSuccessView(ViewProgressOutputData outputData) {
            this.successOutput = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            this.failureMessage = errorMessage;
        }
    }

    @Test
    public void computesHighScoresAndFiltersHistoryNewestFirst() {
        ScoreRecord olderTrivia = new ScoreRecord(
                "Alice", "Trivia", 6, 10, LocalDateTime.of(2026, 12, 1, 10, 0));
        ScoreRecord newerTrivia = new ScoreRecord(
                "Alice", "Trivia", 9, 10, LocalDateTime.of(2026, 12, 5, 14, 30));
        ScoreRecord memoryScore = new ScoreRecord(
                "Alice", "Memory", 8, 11, LocalDateTime.of(2026, 12, 3, 12, 0));

        ViewProgressDataAccessInterface dao = new FakeProgressDataAccess(
                List.of(olderTrivia, newerTrivia, memoryScore));
        RecordingPresenter presenter = new RecordingPresenter();
        ViewProgressInputBoundary interactor = new ViewProgressInteractor(dao, presenter);

        interactor.execute(new ViewProgressInputData("Alice", "Trivia"));

        assertNull(presenter.failureMessage);
        assertNotNull(presenter.successOutput);
        assertEquals("Trivia", presenter.successOutput.getSelectedGame());

        // High scores are computed across all saved records for the user
        Map<String, Integer> highScores = presenter.successOutput.getHighScoresByGame();
        assertEquals(Integer.valueOf(9), highScores.get("Trivia"));
        assertEquals(Integer.valueOf(8), highScores.get("Memory"));

        // History is filtered to "Trivia", sorted newest first, and formatted as strings
        List<String> history = presenter.successOutput.getFormattedHistory();
        assertEquals(2, history.size());
        assertTrue(history.get(0).contains("Trivia"));
        assertTrue(history.get(0).contains("9 / 10"));
        assertTrue(history.get(1).contains("Trivia"));
        assertTrue(history.get(1).contains("6 / 10"));
    }

    @Test
    public void failsWhenUsernameIsBlank() {
        ViewProgressDataAccessInterface dao = new FakeProgressDataAccess(List.of());
        RecordingPresenter presenter = new RecordingPresenter();
        ViewProgressInputBoundary interactor = new ViewProgressInteractor(dao, presenter);

        interactor.execute(new ViewProgressInputData("   ", "ALL"));

        assertEquals("No active user found.", presenter.failureMessage);
        assertNull(presenter.successOutput);
    }
}