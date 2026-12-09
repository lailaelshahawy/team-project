
package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.SelectionResult;

/**
 * Holds the output data produced after a player performs an action
 * during a memory game.
 *
 * <p>Contains the updated memory game and the result of the player's
 * card selection.</p>
 */
public class PlayGameOutputData {

    /**
     * The memory game after the player's action has been processed.
     */
    private final MemoryGame memoryGame;

    /**
     * The result of the player's card selection.
     */
    private final SelectionResult selectionResult;

    /**
     * Constructs output data containing the updated game state and
     * the result of the player's action.
     *
     * @param memoryGame the memory game after the action
     * @param selectionResult the result of the card selection
     */
    public PlayGameOutputData(
            MemoryGame memoryGame,
            SelectionResult selectionResult) {

        this.memoryGame = memoryGame;
        this.selectionResult = selectionResult;
    }

    /**
     * Returns the memory game associated with this output data.
     *
     * @return the updated memory game
     */
    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

    /**
     * Returns the result of the player's card selection.
     *
     * @return the card selection result
     */
    public SelectionResult getSelectionResult() {
        return selectionResult;
    }

}