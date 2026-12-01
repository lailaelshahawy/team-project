package memory.use_case.play_game;

import memory.entity.MemoryGame;
import memory.entity.SelectionResult;
import memory.use_case.record_result.RecordResultInputBoundary;

public class PlayGameInteractor implements PlayGameInputBoundary {

    private final PlayGameOutputBoundary playGamePresenter;

    public PlayGameInteractor(PlayGameOutputBoundary playGamePresenter, RecordResultInputBoundary recordGameResultInteractor) {
        this.playGamePresenter = playGamePresenter;
    }

    @Override
    public void execute(PlayGameInputData inputData) {

        MemoryGame memoryGame = inputData.getMemoryGame();

        SelectionResult result = memoryGame.selectCard(
                inputData.getRow(),
                inputData.getColumn()
        );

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