
package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.SelectionResult;

/**
 * Holds the output data produced after a player performs an action
 * during a memory game.
 *
 * <p>Contains the updated memory game and the result of the player's
 * card selection. Also provides methods to check whether the game
 * is over, won, or lost.</p>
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

    /**
     * Checks whether the memory game has ended.
     *
     * @return {@code true} if the game is over, and {@code false} otherwise
     */
    public boolean isGameOver() {
        return memoryGame.isGameOver();
    }

    /**
     * Checks whether the player has successfully matched all card pairs.
     *
     * @return {@code true} if the game is complete, and {@code false} otherwise
     */
    public boolean isGameWon() {
        return memoryGame.isGameComplete();
    }

    /**
     * Checks whether the player has lost by using all available mistakes.
     *
     * @return {@code true} if the game is over, incomplete, and has no
     *         mistakes remaining; {@code false} otherwise
     */
    public boolean isGameLost() {
        return memoryGame.isGameOver()
                && !memoryGame.isGameComplete()
                && memoryGame.getMistakesLeft() == 0;
    }
}