
package use_case.memory_use_case.create_game;

import entity.memory_entity.Board;
import entity.memory_entity.Card;
import entity.memory_entity.Difficulty;
import entity.memory_entity.MemoryGame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Interactor responsible for creating a new memory game.
 *
 * <p>Uses the selected difficulty to determine the board dimensions and
 * number of card pairs, retrieves the required images, creates and
 * shuffles the cards, and constructs the game. Sends the result to the
 * presenter through the output boundary.</p>
 */
public class CreateGameInteractor implements CreateGameInputBoundary {

    /**
     * The output boundary used to present the result of game creation.
     */
    private final CreateGameOutputBoundary gamePresenter;

    /**
     * The data access interface used to retrieve card images.
     */
    private final ImageDataAccessInterface imageDataAccessObject;

    /**
     * Constructs a CreateGameInteractor with the required output boundary
     * and image data access interface.
     *
     * @param gamePresenter the output boundary used to present the result
     *                      of game creation
     * @param imageDataAccessObject the data access interface used to
     *                              retrieve card images
     */
    public CreateGameInteractor(CreateGameOutputBoundary gamePresenter, ImageDataAccessInterface imageDataAccessObject){
        this.gamePresenter = gamePresenter;
        this.imageDataAccessObject = imageDataAccessObject;
    }

    /**
     * Creates a new memory game using the difficulty specified in the
     * input data.
     *
     * <p>Retrieves enough images to create the required number of pairs,
     * creates two cards for each image, shuffles the cards, and constructs
     * the game board and memory game. If there are not enough images
     * available, reports a failure through the presenter.</p>
     *
     * @param createGameInputData the input data containing the selected
     *                            game difficulty
     */
    @Override
    public void execute(CreateGameInputData createGameInputData){
        final Difficulty difficulty = createGameInputData.getDifficulty();
        final int rows = difficulty.getRows();
        final int columns = difficulty.getColumns();
        final int totalPairs = (rows * columns) / 2;
        final List<String> images = imageDataAccessObject.getImages();

        if (images == null || images.size() < totalPairs) {
            gamePresenter.prepareFailView(
                    "Not enough images available for the selected difficulty."
            );
            return;
        }
        final List<Card> cards = new ArrayList<>();

        for (int i = 0; i < totalPairs; i++) {
            final String imagePath = images.get(i);

            cards.add(new Card(i, imagePath));
            cards.add(new Card(i, imagePath));
        }

        /*
        Shuffles the cards so that their position on each board is different
         */
        Collections.shuffle(cards);

        /*
        Create a new game board using the shuffled list of cards
         */
        Board board = new Board(rows, columns, cards);

        /*
         * Create a new memory game
         */
        MemoryGame memoryGame = new MemoryGame(difficulty, board);

        /*
        Get memory game instructions
         */
        String instructions = MemoryGame.getInstructions();

        final CreateGameOutputData createGameOutputData =
                new CreateGameOutputData(
                        memoryGame,
                        instructions
                );

        gamePresenter.prepareSuccessView(createGameOutputData);

    }
}