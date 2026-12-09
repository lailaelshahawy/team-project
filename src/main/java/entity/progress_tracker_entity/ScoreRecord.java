package entity.progress_tracker_entity;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScoreRecord {
    /**
     * Stores a single completed game entry
     */
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final String username;
    private final String gameName;
    private final int score;
    private final int maxScore;
    private final LocalDateTime playedAt;

    public ScoreRecord(String username, String gameName, int score, int maxScore, LocalDateTime playedAt) {
        this.username = username;
        this.gameName = gameName;
        this.score = score;
        this.maxScore = maxScore;
        this.playedAt = playedAt;
    }
    public String getUsername() {
        return username;
    }

    public String getGameName() {
        return gameName;
    }

    public int getScore() {
        return score;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public LocalDateTime getPlayedAt() {
        return playedAt;
    }

    public String getFormattedDate() {
        return playedAt.format(FORMATTER);
    }
}
