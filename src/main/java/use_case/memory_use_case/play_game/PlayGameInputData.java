
package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;

/**
 * Holds the input data required to process a player's card selection.
 *
 * <p>Contains the current memory game and the row and column coordinates
 * of the card selected by the player.</p>
 */
public class PlayGameInputData {

    /**
     * The memory game in which the card is being selected.
     */
    private final MemoryGame memoryGame;

    /**
     * The row index of the selected card.
     */
    private final int row;

    /**
     * The column index of the selected card.
     */
    private final int column;

    /**
     * Constructs input data for a card selection.
     *
     * @param memoryGame the current memory game
     * @param row the row index of the selected card
     * @param column the column index of the selected card
     */
    public PlayGameInputData(MemoryGame memoryGame, int row, int column) {
        this.memoryGame = memoryGame;
        this.row = row;
        this.column = column;
    }

    /**
     * Returns the memory game associated with the card selection.
     *
     * @return the current memory game
     */
    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

    /**
     * Returns the row index of the selected card.
     *
     * @return the selected card's row index
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column index of the selected card.
     *
     * @return the selected card's column index
     */
    public int getColumn() {
        return column;
    }
}