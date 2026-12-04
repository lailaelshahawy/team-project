
package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.SelectionResult;
import use_case.memory_use_case.record_result.RecordResultInputBoundary;
import use_case.memory_use_case.record_result.RecordResultInputData;

/**
 * Interactor responsible for handling player actions during a memory game.
 *
 * <p>Processes card selections, hides unmatched cards, and ends games.
 * Delegates completed game results to the record result use case and
 * sends updated game states to the presenter.</p>
 */
public class PlayGameInteractor implements PlayGameInputBoundary {

    /**
     * The output boundary used to present updated game states.
     */
    private final PlayGameOutputBoundary playGamePresenter;

    /**
     * The input boundary used to record the results of completed games.
     */
    private final RecordResultInputBoundary recordResultInteractor;

    /**
     * Constructs a PlayGameInteractor with the required presenter and
     * record result input boundary.
     *
     * @param playGamePresenter the output boundary used to present game updates
     * @param recordResultInteractor the input boundary used to record game results
     */
    public PlayGameInteractor(PlayGameOutputBoundary playGamePresenter, RecordResultInputBoundary recordResultInteractor) {
        this.playGamePresenter = playGamePresenter;
        this.recordResultInteractor = recordResultInteractor;
    }

    /**
     * Processes a player's card selection.
     *
     * <p>Uses the row and column coordinates in the input data to select
     * a card in the memory game. If the selection causes the game to end,
     * delegates the game result to the record result use case. Finally,
     * sends the updated game state and selection result to the presenter.</p>
     *
     * @param inputData the input data containing the memory game and
     *                  selected card coordinates
     */
    @Override
    public void execute(PlayGameInputData inputData) {

        MemoryGame memoryGame = inputData.getMemoryGame();

        SelectionResult result = memoryGame.selectCard(
                inputData.getRow(),
                inputData.getColumn()
        );

        if (memoryGame.isGameOver()) {
            recordResultInteractor.execute(
                    new RecordResultInputData(memoryGame)
            );
        }

        PlayGameOutputData outputData =
                new PlayGameOutputData(memoryGame, result);

        playGamePresenter.prepareSuccessView(outputData);
    }

    /**
     * Hides unmatched cards in the specified memory game and presents
     * the updated game state.
     *
     * @param memoryGame the memory game whose unmatched cards should be hidden
     */
    @Override
    public void hideUnmatchedCards(MemoryGame memoryGame) {

        memoryGame.hideUnmatchedCards();

        PlayGameOutputData outputData =
                new PlayGameOutputData(
                        memoryGame,
                        SelectionResult.INVALID_SELECTION
                );

        playGamePresenter.prepareSuccessView(outputData);
    }

    /**
     * Ends the specified memory game and presents the updated game state.
     *
     * @param memoryGame the memory game to end
     */
    @Override
    public void endGame(MemoryGame memoryGame) {

        memoryGame.endGame();

        PlayGameOutputData outputData =
                new PlayGameOutputData(
                        memoryGame,
                        SelectionResult.INVALID_SELECTION
                );

        playGamePresenter.prepareSuccessView(outputData);
    }
}