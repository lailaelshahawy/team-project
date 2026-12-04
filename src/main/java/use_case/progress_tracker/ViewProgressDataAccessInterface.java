package use_case.progress_tracker;

import java.util.List;

public interface ViewProgressDataAccessInterface {
    void saveScoreRecord(ScoreRecord record);

    List<ScoreRecord> getRecordsForUser(String username);
}