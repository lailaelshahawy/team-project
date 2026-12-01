
package memory.interface_adapter.memory_game;

import memory.entity.MemoryGame;
import memory.entity.SelectionResult;
import memory.entity.SelectionResult;
import java.util.ArrayList;
import java.util.List;

public class MemoryGameViewModel {

    private final List<MemoryGameViewModelListener> listeners =
            new ArrayList<>();

    private MemoryGame memoryGame;
    private SelectionResult selectionResult;

    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

    /**
     * Returns the result of the most recent card selection.
     *
     * @return the selection result
     */
    public SelectionResult getSelectionResult() {
        return selectionResult;
    }

    public void setMemoryGame(MemoryGame memoryGame) {
        this.memoryGame = memoryGame;
        notifyListeners();
    }

    public void addListener(MemoryGameViewModelListener listener) {
        listeners.add(listener);
    }

    public SelectionResult selectCard(int row, int column) {
        if (memoryGame == null) {
            return SelectionResult.INVALID_SELECTION;
        }

        SelectionResult result = memoryGame.selectCard(row, column);
        notifyListeners();

        return result;
    }

    public void hideUnmatchedCards() {
        if (memoryGame == null) {
            return;
        }

        memoryGame.hideUnmatchedCards();
        notifyListeners();
    }

    public void endGame() {
        if (memoryGame == null) {
            return;
        }

        memoryGame.endGame();
        notifyListeners();
    }

    private void notifyListeners() {
        for (MemoryGameViewModelListener listener : listeners) {
            listener.memoryGameViewModelChanged();
        }
    }

    /**
     * Updates the current game state after a player action.
     *
     * @param memoryGame the current memory game
     * @param selectionResult the result of the player's card selection
     */
    public void setGameState(
            MemoryGame memoryGame,
            SelectionResult selectionResult
    ) {
        this.memoryGame = memoryGame;
        this.selectionResult = selectionResult;
        notifyListeners();
    }
}
