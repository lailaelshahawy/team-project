package use_case.progress_tracker_use_case;

import java.util.List;
import java.util.Map;

public class ViewProgressOutputData {
    private final String selectedGame;
    private final Map<String, Integer> highScoresByGame;
    private final List<String> formattedHistory;

    public ViewProgressOutputData(String selectedGame,
                                  Map<String, Integer> highScoresByGame,
                                  List<String> formattedHistory) {
        this.selectedGame = selectedGame;
        this.highScoresByGame = highScoresByGame;
        this.formattedHistory = formattedHistory;
    }

    public String getSelectedGame() {
        return selectedGame;
    }

    public Map<String, Integer> getHighScoresByGame() {
        return highScoresByGame;
    }

    public List<String> getFormattedHistory() {
        return formattedHistory;
    }
}