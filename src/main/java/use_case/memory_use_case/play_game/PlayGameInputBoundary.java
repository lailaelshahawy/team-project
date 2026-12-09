
package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;

/**
 * Defines the input operations available for the play game use case.
 * Provides methods for processing card selections, hiding unmatched
 * cards, and ending the current memory game.
 */
public interface PlayGameInputBoundary {

    /**
     * Processes a player's card selection.
     *
     * @param inputData the input data containing the memory game and
     *                  the coordinates of the selected card
     */
    void execute(PlayGameInputData inputData);

    /**
     * Hides the unmatched cards in the specified memory game.
     *
     * @param memoryGame the memory game whose unmatched cards should be hidden
     */
    void hideUnmatchedCards(MemoryGame memoryGame);

    /**
     * Ends the specified memory game.
     *
     * @param memoryGame the memory game to end
     */
    void endGame(MemoryGame memoryGame);
}