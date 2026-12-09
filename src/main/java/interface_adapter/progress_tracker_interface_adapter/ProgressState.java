package interface_adapter.progress_tracker_interface_adapter;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProgressState {
    private String username = "";
    private String selectedGame = "ALL";
    private Map<String, Integer> highScoresByGame = new LinkedHashMap<>();
    private List<String> historyRows = new ArrayList<>();
    private String errorMessage = null;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSelectedGame() {
        return selectedGame;
    }

    public void setSelectedGame(String selectedGame) {
        this.selectedGame = selectedGame;
    }

    public Map<String, Integer> getHighScoresByGame() {
        return highScoresByGame;
    }

    public void setHighScoresByGame(Map<String, Integer> highScoresByGame) {
        this.highScoresByGame = highScoresByGame;
    }

    public List<String> getHistoryRows() {
        return historyRows;
    }

    public void setHistoryRows(List<String> historyRows) {
        this.historyRows = historyRows;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}