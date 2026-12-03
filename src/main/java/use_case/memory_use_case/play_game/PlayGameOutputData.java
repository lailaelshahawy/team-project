package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.SelectionResult;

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