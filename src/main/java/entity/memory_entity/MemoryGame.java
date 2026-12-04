
package entity.memory_entity;

import java.util.List;
import java.util.UUID;

/**
 * An entity representing a memory game. Memory games have a game id,
 * difficulty, mistakes and board.
 */
public class MemoryGame {

    private final String gameId;
    private final Difficulty difficulty;
    private final Board board;
    private int mistakesLeft;
    private Card firstSelectedCard;
    private Card secondSelectedCard;
    private boolean waitingForMismatch;
    private boolean gameOver;
    private static final String INSTRUCTIONS =
            "Match all the card pairs to win. "
                    + "You have 10 chances to make mistakes, and any unused "
                    + "chances will be added to your score. "
                    + "All cards will be briefly revealed at the beginning "
                    + "of the game.";


    public MemoryGame(Difficulty difficulty, Board board) {
        this.gameId = UUID.randomUUID().toString();
        this.difficulty = difficulty;
        this.mistakesLeft = 10;
        this.board = board;
        this.gameOver = false;
        this.waitingForMismatch = false;
    }

    public int getMistakesLeft() {
        return this.mistakesLeft;
    }

    public Board getBoard() {
        return this.board;
    }

    public Difficulty getDifficulty() {
        return this.difficulty;
    }

    public String getGameId() {
        return this.gameId;
    }

    /**
     * Selects a card and determines whether it matches the first card.
     */
    public SelectionResult selectCard(int row, int column) {

        if (gameOver || waitingForMismatch) {
            return SelectionResult.INVALID_SELECTION;
        }

        Card selectedCard = board.getLayout().get(row).get(column);

        if (selectedCard.isFaceUp() || selectedCard.isMatched()) {
            return SelectionResult.INVALID_SELECTION;
        }

        selectedCard.setFaceUp(true);

        if (firstSelectedCard == null) {
            firstSelectedCard = selectedCard;
            return SelectionResult.FIRST_CARD_SELECTED;
        }

        secondSelectedCard = selectedCard;

        if (firstSelectedCard.checkMatch(secondSelectedCard)) {
            firstSelectedCard.setMatched(true);
            secondSelectedCard.setMatched(true);

            firstSelectedCard = null;
            secondSelectedCard = null;

            if (isGameComplete()) {
                gameOver = true;
            }

            return SelectionResult.MATCH;
        }

        mistakesLeft--;
        waitingForMismatch = true;

        if (mistakesLeft == 0) {
            gameOver = true;
        }

        return SelectionResult.MISMATCH;
    }
    public static String getInstructions() {
        return INSTRUCTIONS;
    }

    /**
     * Hides the two cards after an unsuccessful match.
     */
    public void hideUnmatchedCards() {

        if (firstSelectedCard != null) {
            firstSelectedCard.setFaceUp(false);
        }

        if (secondSelectedCard != null) {
            secondSelectedCard.setFaceUp(false);
        }

        firstSelectedCard = null;
        secondSelectedCard = null;
        waitingForMismatch = false;
    }

    /**
     * Checks whether every card on the board has been matched.
     */
    public boolean isGameComplete() {

        for (List<Card> row : board.getLayout()) {
            for (Card card : row) {
                if (!card.isMatched()) {
                    return false;
                }
            }
        }

        return true;
    }

    public void endGame() {
        gameOver = true;
    }

    public boolean isGameOver() {
        return gameOver;
    }

}
