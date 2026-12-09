
package use_case.memory_use_case.record_result;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.Progress;
import entity.progress_tracker_entity.ScoreRecord;
import use_case.progress_tracker_use_case.ViewProgressDataAccessInterface;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;


/**
 * Interactor responsible for recording the results of completed memory games.
 *
 * <p>Updates the player's progress based on whether a game was won or
 * lost. Ensures that each game result is recorded only once by tracking
 * previously recorded game IDs.</p>
 */
public class RecordResultInteractor
        implements RecordResultInputBoundary {

    /**
     * The progress entity that stores the player's cumulative score
     * and game results.
     */
    private final Progress progress;

    /**
     * The data access object used to save score records.
     */
    private final ViewProgressDataAccessInterface progressDataAccess;

    /**
     * Supplies the username of the current player.
     */
    private final Supplier<String> currentUsernameSupplier;

    /**
     * The IDs of games whose results have already been recorded.
     */
    private final Set<String> recordedGameIds = new HashSet<>();

    /**
     * Constructs a RecordResultInteractor with the given progress entity.
     *
     * @param progress the progress entity to update
     */
    public RecordResultInteractor(Progress progress) {
        this(progress, null, null);
    }

    /**
     * Constructs a RecordResultInteractor with progress tracking
     * and data access dependencies.
     *
     * @param progress the progress entity to update
     * @param progressDataAccess the data access object used to save score records
     * @param currentUsernameSupplier supplies the current player's username
     */
    public RecordResultInteractor(
            Progress progress,
            ViewProgressDataAccessInterface progressDataAccess,
            Supplier<String> currentUsernameSupplier) {
        this.progress = progress;
        this.progressDataAccess = progressDataAccess;
        this.currentUsernameSupplier = currentUsernameSupplier;
    }

    /**
     * Records the result of a completed memory game.
     *
     * <p>Checks that the game has ended and that its result has not
     * already been recorded. If the player won, updates the player's
     * score and win count. Otherwise, records a loss.</p>
     *
     * @param inputData the input data containing the memory game
     *                  whose result should be recorded
     * @throws IllegalStateException if the memory game has not ended
     */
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