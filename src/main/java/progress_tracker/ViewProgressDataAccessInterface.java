package progress_tracker;

import progress_tracker.ScoreRecord;
import java.util.List;

public interface ViewProgressDataAccessInterface {
    void saveScoreRecord(ScoreRecord record);

    List<ScoreRecord> getRecordsForUser(String username);
}