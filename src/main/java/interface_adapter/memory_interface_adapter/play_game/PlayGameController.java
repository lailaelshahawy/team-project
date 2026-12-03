
package interface_adapter.memory_interface_adapter.play_game;

import entity.memory_entity.MemoryGame;
import use_case.memory_use_case.play_game.PlayGameInputBoundary;
import use_case.memory_use_case.play_game.PlayGameInputData;

public class PlayGameController {

    private final PlayGameInputBoundary playGameInteractor;

    public PlayGameController(PlayGameInputBoundary playGameInteractor) {
        this.playGameInteractor = playGameInteractor;
    }

    /**
     * Processes a player's card selection.
     *
     * @param memoryGame the current memory game
     * @param row the row of the selected card
     * @param column the column of the selected card
     */
    public void execute(MemoryGame memoryGame, int row, int column) {

        PlayGameInputData inputData =
                new PlayGameInputData(memoryGame, row, column);

        playGameInteractor.execute(inputData);
    }

    /**
     * Hides the two unmatched cards after the display delay.
     *
     * @param memoryGame the current memory game
     */
    public void hideUnmatchedCards(MemoryGame memoryGame) {
        playGameInteractor.hideUnmatchedCards(memoryGame);
    }

    /**
     * Ends the current game when the player quits.
     *
     * @param memoryGame the current memory game
     */
    public void endGame(MemoryGame memoryGame) {
        playGameInteractor.endGame(memoryGame);
    }
}
