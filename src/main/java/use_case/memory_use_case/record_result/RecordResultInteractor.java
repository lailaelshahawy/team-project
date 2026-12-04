
package use_case.memory_use_case.record_result;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.Progress;

import java.util.HashSet;
import java.util.Set;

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
     * The IDs of games whose results have already been recorded.
     */
    private final Set<String> recordedGameIds = new HashSet<>();

    /**
     * Constructs a RecordResultInteractor with the progress entity
     * that will be updated when game results are recorded.
     *
     * @param progress the progress entity to update
     */
    public RecordResultInteractor(Progress progress){
        this.progress = progress;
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

        recordedGameIds.add(gameId);
    }

}