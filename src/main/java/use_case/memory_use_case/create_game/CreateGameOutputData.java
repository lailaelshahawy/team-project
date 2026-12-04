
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
     * The instructions for playing the memory game.
     */
    private final String instructions;

    /**
     * Constructs output data containing the created game and its
     * instructions.
     *
     * @param memoryGame the memory game that was created
     * @param instructions the instructions to display to the player
     */
    public CreateGameOutputData(MemoryGame memoryGame, String instructions) {
        this.game = memoryGame;
        this.instructions = instructions;
    }

    /**
     * Returns the created memory game.
     *
     * @return the created memory game
     */
    public MemoryGame getGame() {
        return game;
    }

    /**
     * Returns the instructions for playing the memory game.
     *
     * @return the memory game instructions
     */
    public String getInstructions() {
        return instructions;
    }
}