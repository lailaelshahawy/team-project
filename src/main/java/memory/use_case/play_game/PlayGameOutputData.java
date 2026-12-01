package memory.use_case.play_game;

import memory.entity.MemoryGame;
import memory.entity.SelectionResult;

public class PlayGameOutputData {

    private final MemoryGame memoryGame;
    private final SelectionResult selectionResult;

    public PlayGameOutputData(
            MemoryGame memoryGame,
            SelectionResult selectionResult) {

        this.memoryGame = memoryGame;
        this.selectionResult = selectionResult;
    }

    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

    public SelectionResult getSelectionResult() {
        return selectionResult;
    }

    public boolean isGameOver() {
        return memoryGame.isGameOver();
    }

    public boolean isGameWon() {
        return memoryGame.isGameComplete();
    }

    public boolean isGameLost() {
        return memoryGame.isGameOver()
                && !memoryGame.isGameComplete()
                && memoryGame.getMistakesLeft() == 0;
    }
}