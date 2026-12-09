
package use_case.memory_use_case.create_game;

import entity.memory_entity.MemoryGame;

/**
 * Holds the output data produced after successfully creating a new
 * memory game.
 *
 * <p>Contains the created MemoryGame and the instructions to be
 * displayed to the player.</p>
 */
public class CreateGameOutputData {

    /**
     * The memory game created by the use case.
     */
    private final MemoryGame game;

    /**
     * Constructs output data containing the created game and its
     * instructions.
     *
     * @param memoryGame the memory game that was created
     */
    public CreateGameOutputData(MemoryGame memoryGame) {
        this.game = memoryGame;
    }

    /**
     * Returns the created memory game.
     *
     * @return the created memory game
     */
    public MemoryGame getGame() {
        return game;
    }
}