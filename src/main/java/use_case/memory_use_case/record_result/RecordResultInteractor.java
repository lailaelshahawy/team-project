package use_case.memory_use_case.record_result;
import entity.memory_entity.MemoryGame;
import entity.memory_entity.Progress;

import java.util.HashSet;
import java.util.Set;

public class RecordResultInteractor
        implements RecordResultInputBoundary {

    private final Progress progress;
    private final Set<String> recordedGameIds = new HashSet<>();

    public RecordResultInteractor(Progress progress){
        this.progress = progress;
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

        recordedGameIds.add(gameId);
    }

}

