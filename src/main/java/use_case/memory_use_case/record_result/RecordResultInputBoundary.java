
package use_case.memory_use_case.record_result;

/**
 * Defines the input operation for the record result use case.
 *
 * <p>Provides a method for processing and recording the result of a
 * completed memory game.</p>
 */
public interface RecordResultInputBoundary {

    /**
     * Processes the result of a memory game.
     *
     * @param inputData the input data containing the memory game result
     */
    void execute(RecordResultInputData inputData);
}