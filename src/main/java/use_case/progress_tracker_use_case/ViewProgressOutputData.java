package use_case.progress_tracker_use_case;

import entity.progress_tracker_entity.ScoreRecord;

import java.util.List;
import java.util.Map;

public class ViewProgressOutputData {
    private final String selectedGame;
    private final Map<String, Integer> highScoresByGame;
    private final List<ScoreRecord> scoreHistory;

    public ViewProgressOutputData(String selectedGame,
                                  Map<String, Integer> highScoresByGame,
                                  List<ScoreRecord> scoreHistory) {
        this.selectedGame = selectedGame;
        this.highScoresByGame = highScoresByGame;
        this.scoreHistory = scoreHistory;
    }

    public String getSelectedGame() {
        return selectedGame;
    }

    public Map<String, Integer> getHighScoresByGame() {
        return highScoresByGame;
    }

    public List<ScoreRecord> getScoreHistory() {
        return scoreHistory;
    }
}