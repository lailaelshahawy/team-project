package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;
import entity.memory_entity.SelectionResult;
import use_case.memory_use_case.record_result.RecordResultInputBoundary;
import use_case.memory_use_case.record_result.RecordResultInputData;

public class PlayGameInteractor implements PlayGameInputBoundary {

    private final PlayGameOutputBoundary playGamePresenter;
    private final RecordResultInputBoundary recordResultInteractor;

    public PlayGameInteractor(PlayGameOutputBoundary playGamePresenter, RecordResultInputBoundary recordResultInteractor) {
        this.playGamePresenter = playGamePresenter;
        this.recordResultInteractor = recordResultInteractor;
    }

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