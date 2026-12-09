package use_case.progress_tracker_use_case;

public class ViewProgressInputData {
    private final String username;
    private final String gameFilter; // e.g., "ALL", "Trivia", "Memory"

    public ViewProgressInputData(String username, String gameFilter) {
        this.username = username;
        this.gameFilter = (gameFilter == null || gameFilter.isBlank()) ? "ALL" : gameFilter;
    }

    public String getUsername() {
        return username;
    }

    public String getGameFilter() {
        return gameFilter;
    }
}