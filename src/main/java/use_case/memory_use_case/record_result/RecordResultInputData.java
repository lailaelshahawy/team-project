
package use_case.memory_use_case.record_result;

import entity.memory_entity.MemoryGame;

/**
 * Holds the input data required to record the result of a memory game.
 *
 * <p>Contains the memory game whose outcome and details will be
 * processed by the record result use case.</p>
 */
public class RecordResultInputData {

    /**
     * The memory game whose result is being recorded.
     */
    private final MemoryGame memoryGame;

    /**
     * Constructs input data for recording a memory game result.
     *
     * @param memoryGame the memory game whose result should be recorded
     */
    public RecordResultInputData(MemoryGame memoryGame) {
        this.memoryGame = memoryGame;
    }

    /**
     * Returns the memory game whose result is being recorded.
     *
     * @return the memory game
     */
    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

}