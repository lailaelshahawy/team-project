
package use_case.memory_game.play_game;

import entity.memory_entity.Board;
import entity.memory_entity.Card;
import entity.memory_entity.Difficulty;
import entity.memory_entity.MemoryGame;
import entity.memory_entity.SelectionResult;
import org.junit.Test;
import use_case.memory_use_case.play_game.PlayGameInputData;
import use_case.memory_use_case.play_game.PlayGameInteractor;
import use_case.memory_use_case.play_game.PlayGameOutputBoundary;
import use_case.memory_use_case.play_game.PlayGameOutputData;
import use_case.memory_use_case.record_result.RecordResultInputBoundary;
import use_case.memory_use_case.record_result.RecordResultInputData;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class PlayGameInteractorTest {

    private static class RecordingPresenter implements PlayGameOutputBoundary {
        PlayGameOutputData success;

        @Override
        public void prepareSuccessView(PlayGameOutputData output) {
            success = output;
        }
    }

    private static class RecordingResultInteractor implements RecordResultInputBoundary {
        RecordResultInputData recordedResult;
        int numberOfCalls = 0;

        @Override
        public void execute(RecordResultInputData inputData) {
            recordedResult = inputData;
            numberOfCalls++;
        }
    }

    private MemoryGame createGame() {
        List<Card> cards = new ArrayList<>();

        for (int pairId = 0; pairId < 6; pairId++) {
            cards.add(new Card(pairId, "/images/image" + pairId + ".png"));
            cards.add(new Card(pairId, "/images/image" + pairId + ".png"));
        }

        Board board = new Board(3, 4, cards);
        return new MemoryGame(Difficulty.EASY, board);
    }

    @Test
    public void selectingFirstCardReturnsFirstCardSelected() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.execute(new PlayGameInputData(game, 0, 0));

        assertNotNull(presenter.success);
        assertEquals(
                SelectionResult.FIRST_CARD_SELECTED,
                presenter.success.getSelectionResult()
        );
    }

    @Test
    public void selectingMatchingCardsReturnsMatch() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.execute(new PlayGameInputData(game, 0, 0));
        interactor.execute(new PlayGameInputData(game, 0, 1));

        assertEquals(
                SelectionResult.MATCH,
                presenter.success.getSelectionResult()
        );

        assertTrue(game.getBoard().getLayout().get(0).get(0).isMatched());
        assertTrue(game.getBoard().getLayout().get(0).get(1).isMatched());
    }

    @Test
    public void selectingNonMatchingCardsReturnsMismatch() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.execute(new PlayGameInputData(game, 0, 0));
        interactor.execute(new PlayGameInputData(game, 0, 2));

        assertEquals(
                SelectionResult.MISMATCH,
                presenter.success.getSelectionResult()
        );

        assertEquals(9, game.getMistakesLeft());
    }

    @Test
    public void selectingAlreadyFaceUpCardReturnsInvalidSelection() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.execute(new PlayGameInputData(game, 0, 0));
        interactor.execute(new PlayGameInputData(game, 0, 0));

        assertEquals(
                SelectionResult.INVALID_SELECTION,
                presenter.success.getSelectionResult()
        );
    }

    @Test
    public void selectingMatchedCardReturnsInvalidSelection() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.execute(new PlayGameInputData(game, 0, 0));
        interactor.execute(new PlayGameInputData(game, 0, 1));

        interactor.execute(new PlayGameInputData(game, 0, 0));

        assertEquals(
                SelectionResult.INVALID_SELECTION,
                presenter.success.getSelectionResult()
        );
    }

    @Test
    public void hidingUnmatchedCardsTurnsThemFaceDown() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.execute(new PlayGameInputData(game, 0, 0));
        interactor.execute(new PlayGameInputData(game, 0, 2));

        assertTrue(game.getBoard().getLayout().get(0).get(0).isFaceUp());
        assertTrue(game.getBoard().getLayout().get(0).get(2).isFaceUp());

        interactor.hideUnmatchedCards(game);

        assertFalse(game.getBoard().getLayout().get(0).get(0).isFaceUp());
        assertFalse(game.getBoard().getLayout().get(0).get(2).isFaceUp());
    }

    @Test
    public void endingGameMarksItAsOver() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        interactor.endGame(game);

        assertTrue(game.isGameOver());
    }

    @Test
    public void completingGameRecordsResult() {
        RecordingPresenter presenter = new RecordingPresenter();
        RecordingResultInteractor recorder = new RecordingResultInteractor();
        MemoryGame game = createGame();

        PlayGameInteractor interactor =
                new PlayGameInteractor(presenter, recorder);

        for (int pairId = 0; pairId < 6; pairId++) {
            int firstIndex = pairId * 2;
            int secondIndex = firstIndex + 1;

            interactor.execute(new PlayGameInputData(
                    game, firstIndex / 4, firstIndex % 4
            ));

            interactor.execute(new PlayGameInputData(
                    game, secondIndex / 4, secondIndex % 4
            ));
        }

        assertTrue(game.isGameComplete());
        assertEquals(1, recorder.numberOfCalls);
    }
}