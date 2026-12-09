package data_access.trivia_data_access;

import entity.login_entity.User;
import org.junit.Test;
import use_case.login_use_case.login.LoginUserDataAccessInterface;
import entity.progress_tracker_entity.ScoreRecord;
import use_case.progress_tracker_use_case.ViewProgressDataAccessInterface;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class TriviaResultDataAccessObjectTest {

    private static class FakeUserStore implements LoginUserDataAccessInterface {
        private String currentUsername;

        FakeUserStore(String currentUsername) {
            this.currentUsername = currentUsername;
        }

        @Override
        public boolean existsByName(String username) {
            return false;
        }

        @Override
        public void save(User user) {
        }

        @Override
        public User get(String username) {
            return null;
        }

        @Override
        public void setCurrentUsername(String name) {
            this.currentUsername = name;
        }

        @Override
        public String getCurrentUsername() {
            return currentUsername;
        }
    }

    private static class FakeProgressStore implements ViewProgressDataAccessInterface {
        final List<ScoreRecord> savedRecords = new ArrayList<>();

        @Override
        public void saveScoreRecord(ScoreRecord record) {
            savedRecords.add(record);
        }

        @Override
        public List<ScoreRecord> getRecordsForUser(String username) {
            return List.of();
        }
    }

    @Test
    public void passesThroughTheLoggedInUsername() {
        TriviaResultDataAccessObject dao =
                new TriviaResultDataAccessObject(new FakeUserStore("Alice"), new FakeProgressStore());

        assertEquals("Alice", dao.getCurrentUsername());
    }

    @Test
    public void savesATriviaScoreRecord() {
        FakeProgressStore progress = new FakeProgressStore();
        TriviaResultDataAccessObject dao =
                new TriviaResultDataAccessObject(new FakeUserStore("Alice"), progress);

        dao.saveTriviaResult("Alice", 8, 10);

        assertEquals(1, progress.savedRecords.size());
        ScoreRecord record = progress.savedRecords.get(0);
        assertEquals("Alice", record.getUsername());
        assertEquals("Trivia", record.getGameName());
        assertEquals(8, record.getScore());
        assertEquals(10, record.getMaxScore());
        assertNotNull(record.getPlayedAt());
    }
}
