package use_case.memory_use_case.record_result;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.Progress;
import entity.progress_tracker_entity.ScoreRecord;
import use_case.progress_tracker_use_case.ViewProgressDataAccessInterface;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

public class RecordResultInteractor
        implements RecordResultInputBoundary {

    private final Progress progress;
    private final ViewProgressDataAccessInterface progressDataAccess;
    private final Supplier<String> currentUsernameSupplier;
    private final Set<String> recordedGameIds = new HashSet<>();

    public RecordResultInteractor(Progress progress) {
        this(progress, null, null);
    }

    public RecordResultInteractor(Progress progress,
                                  ViewProgressDataAccessInterface progressDataAccess,
                                  Supplier<String> currentUsernameSupplier) {
        this.progress = progress;
        this.progressDataAccess = progressDataAccess;
        this.currentUsernameSupplier = currentUsernameSupplier;
    }

    @Override
    public void execute(RecordResultInputData inputData) {

        MemoryGame memoryGame = inputData.getMemoryGame();

        if (!memoryGame.isGameOver()) {
            throw new IllegalStateException(
                    "Cannot record a game that has not ended."
            );
        }

        String gameId = memoryGame.getGameId();

        // Prevent recording the same game more than once.
        if (recordedGameIds.contains(gameId)) {
            return;
        }

        boolean gameWon = memoryGame.isGameComplete();

        if (gameWon) {
            progress.recordWin(
                    memoryGame.getDifficulty(),
                    memoryGame.getMistakesLeft()
            );
        } else {
            // A loss or quitting the game counts as a loss.
            progress.recordLoss(memoryGame.getDifficulty());
        }

        String username = currentUsernameSupplier != null ? currentUsernameSupplier.get() : null;
        if (username != null && !username.isBlank() && progressDataAccess != null) {
            int gameScore = gameWon ? (1 + memoryGame.getMistakesLeft()) : 0;
            int maxScore = 11; // 1 win point + up to 10 mistakesLeft
            progressDataAccess.saveScoreRecord(new ScoreRecord(
                    username,
                    "Memory",
                    gameScore,
                    maxScore,
                    LocalDateTime.now()
            ));
        }

        recordedGameIds.add(gameId);
    }
}