
package use_case.memory_game.create_game;

import use_case.memory_use_case.create_game.ImageDataAccessInterface;
import entity.memory_entity.Card;
import entity.memory_entity.Difficulty;
import entity.memory_entity.MemoryGame;
import org.junit.Test;
import use_case.memory_use_case.create_game.CreateGameInputData;
import use_case.memory_use_case.create_game.CreateGameInteractor;
import use_case.memory_use_case.create_game.CreateGameOutputBoundary;
import use_case.memory_use_case.create_game.CreateGameOutputData;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class CreateGameInteractorTest {

    private static class RecordingPresenter implements CreateGameOutputBoundary {
        CreateGameOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(CreateGameOutputData output) {
            success = output;
        }

        @Override
        public void prepareFailView(String message) {
            failure = message;
        }
    }

    private static class FakeImageDataAccess implements ImageDataAccessInterface {

        @Override
        public List<String> getImages() {
            List<String> images = new ArrayList<>();

            for (int i = 0; i < 12; i++) {
                images.add("/images/image" + i + ".png");
            }

            return images;
        }

        @Override
        public String getBackCard() {
            return "/images/back_of_card.png";
        }
    }

    @Test
    public void createsEasyGameWithCorrectDimensions() {
        RecordingPresenter presenter = new RecordingPresenter();

        CreateGameInteractor interactor = new CreateGameInteractor(
                presenter,
                new FakeImageDataAccess()
        );

        interactor.execute(new CreateGameInputData(Difficulty.EASY));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);

        MemoryGame game = presenter.success.getGame();

        assertEquals(3, game.getDifficulty().getRows());
        assertEquals(4, game.getDifficulty().getColumns());
        assertEquals(12, countCards(game));
    }

    @Test
    public void createsMediumGameWithCorrectDimensions() {
        RecordingPresenter presenter = new RecordingPresenter();

        CreateGameInteractor interactor = new CreateGameInteractor(
                presenter,
                new FakeImageDataAccess()
        );

        interactor.execute(new CreateGameInputData(Difficulty.MEDIUM));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);

        MemoryGame game = presenter.success.getGame();

        assertEquals(4, game.getDifficulty().getRows());
        assertEquals(4, game.getDifficulty().getColumns());
        assertEquals(16, countCards(game));
    }

    @Test
    public void createsHardGameWithCorrectDimensions() {
        RecordingPresenter presenter = new RecordingPresenter();

        CreateGameInteractor interactor = new CreateGameInteractor(
                presenter,
                new FakeImageDataAccess()
        );

        interactor.execute(new CreateGameInputData(Difficulty.HARD));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);

        MemoryGame game = presenter.success.getGame();

        assertEquals(4, game.getDifficulty().getRows());
        assertEquals(6, game.getDifficulty().getColumns());
        assertEquals(24, countCards(game));
    }

    @Test
    public void createsMatchingPairsOfCards() {
        RecordingPresenter presenter = new RecordingPresenter();

        CreateGameInteractor interactor = new CreateGameInteractor(
                presenter,
                new FakeImageDataAccess()
        );

        interactor.execute(new CreateGameInputData(Difficulty.EASY));

        assertNotNull(presenter.success);

        MemoryGame game = presenter.success.getGame();
        List<Card> cards = getAllCards(game);

        for (int pairId = 0; pairId < 6; pairId++) {
            final int currentPairId = pairId;

            long occurrences = cards.stream()
                    .filter(card -> card.getPairId() == currentPairId)
                    .count();

            assertEquals(2, occurrences);
        }
    }

    @Test
    public void newlyCreatedCardsAreFaceDownAndUnmatched() {
        RecordingPresenter presenter = new RecordingPresenter();

        CreateGameInteractor interactor = new CreateGameInteractor(
                presenter,
                new FakeImageDataAccess()
        );

        interactor.execute(new CreateGameInputData(Difficulty.EASY));

        List<Card> cards = getAllCards(presenter.success.getGame());

        for (Card card : cards) {
            assertFalse(card.isFaceUp());
            assertFalse(card.isMatched());
        }
    }

    private int countCards(MemoryGame game) {
        return getAllCards(game).size();
    }

    private List<Card> getAllCards(MemoryGame game) {
        List<Card> cards = new ArrayList<>();

        for (List<Card> row : game.getBoard().getLayout()) {
            cards.addAll(row);
        }

        return cards;
    }
}