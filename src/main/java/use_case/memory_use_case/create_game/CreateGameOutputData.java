package use_case.memory_use_case.create_game;

import entity.memory_entity.MemoryGame;

/**
 * Holds the information returned after creating a new game.
 */
public class CreateGameOutputData {
    private final MemoryGame game;
    private final String instructions;

    public CreateGameOutputData(MemoryGame memoryGame, String instructions) {
        this.game = memoryGame;
        this.instructions = instructions;
    }

    /**
     * A method that returns a Memory Game
     * @return the created Memory Game
     */
    public MemoryGame getGame() {
        return game;
    }

    public String getInstructions() {
        return instructions;
    }
}

