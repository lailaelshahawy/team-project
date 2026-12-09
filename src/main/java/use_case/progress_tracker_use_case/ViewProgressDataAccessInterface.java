package use_case.progress_tracker_use_case;

import entity.progress_tracker_entity.ScoreRecord;

import java.util.List;

public interface ViewProgressDataAccessInterface {
    void saveScoreRecord(ScoreRecord record);

    List<ScoreRecord> getRecordsForUser(String username);
}