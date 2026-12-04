
package use_case.memory_use_case.play_game;

/**
 * Defines the output operation for the play game use case.
 *
 * <p>Provides a method for passing the results of a player action to
 * the presenter.</p>
 */
public interface PlayGameOutputBoundary {

    /**
     * Presents the updated memory game state and the result of the
     * player's action.
     *
     * @param outputData the output data containing the updated memory game
     *                   and the card selection result
     */
    void prepareSuccessView(PlayGameOutputData outputData);
}