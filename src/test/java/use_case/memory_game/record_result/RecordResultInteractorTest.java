
package use_case.memory_game.record_result;

import entity.memory_entity.Board;
import entity.memory_entity.Card;
import entity.memory_entity.Difficulty;
import entity.memory_entity.MemoryGame;
import entity.memory_entity.Progress;
import org.junit.Test;
import use_case.memory_use_case.record_result.RecordResultInputData;
import use_case.memory_use_case.record_result.RecordResultInteractor;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class RecordResultInteractorTest {

    private MemoryGame createGame() {
        List<Card> cards = new ArrayList<>();

        for (int pairId = 0; pairId < 6; pairId++) {
            cards.add(new Card(pairId, "/images/image" + pairId + ".png"));
            cards.add(new Card(pairId, "/images/image" + pairId + ".png"));
        }

        Board board = new Board(3, 4, cards);
        return new MemoryGame(Difficulty.EASY, board);
    }

    private void winGame(MemoryGame game) {
        for (int pairId = 0; pairId < 6; pairId++) {
            int firstIndex = pairId * 2;
            int secondIndex = firstIndex + 1;

            game.selectCard(firstIndex / 4, firstIndex % 4);
            game.selectCard(secondIndex / 4, secondIndex % 4);
        }
    }

    @Test
    public void recordingWinIncreasesGamesWon() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();
        winGame(game);

        interactor.execute(new RecordResultInputData(game));

        assertEquals(1, progress.getGamesWon(Difficulty.EASY));
    }

    @Test
    public void recordingWinIncreasesTotalScore() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();
        winGame(game);

        int expectedScore = 1 + game.getMistakesLeft();

        interactor.execute(new RecordResultInputData(game));

        assertEquals(expectedScore, progress.getTotalScore());
    }

    @Test
    public void recordingLossIncreasesGamesLost() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();
        game.endGame();

        interactor.execute(new RecordResultInputData(game));

        assertEquals(1, progress.getGamesLost(Difficulty.EASY));
    }

    @Test
    public void recordingLossDoesNotIncreaseTotalScore() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();
        game.endGame();

        interactor.execute(new RecordResultInputData(game));

        assertEquals(0, progress.getTotalScore());
    }

    @Test
    public void recordingResultUpdatesCorrectDifficulty() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();
        game.endGame();

        interactor.execute(new RecordResultInputData(game));

        assertEquals(1, progress.getGamesLost(Difficulty.EASY));
        assertEquals(0, progress.getGamesLost(Difficulty.MEDIUM));
        assertEquals(0, progress.getGamesLost(Difficulty.HARD));
    }

    @Test
    public void recordingSameGameTwiceDoesNotDuplicateResult() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();
        game.endGame();

        interactor.execute(new RecordResultInputData(game));
        interactor.execute(new RecordResultInputData(game));

        assertEquals(1, progress.getGamesLost(Difficulty.EASY));
    }

    @Test
    public void recordingUnfinishedGameThrowsException() {
        Progress progress = new Progress();
        RecordResultInteractor interactor =
                new RecordResultInteractor(progress);

        MemoryGame game = createGame();

        assertThrows(
                IllegalStateException.class,
                () -> interactor.execute(new RecordResultInputData(game))
        );

        assertEquals(0, progress.getGamesWon(Difficulty.EASY));
        assertEquals(0, progress.getGamesLost(Difficulty.EASY));
    }
}