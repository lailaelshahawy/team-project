
package interface_adapter.memory_interface_adapter.play_game;

import interface_adapter.memory_interface_adapter.memory_game.MemoryGameViewModel;
import use_case.memory_use_case.play_game.PlayGameOutputBoundary;
import use_case.memory_use_case.play_game.PlayGameOutputData;

public class PlayGamePresenter implements PlayGameOutputBoundary {

    private final MemoryGameViewModel memoryGameViewModel;

    public PlayGamePresenter(MemoryGameViewModel memoryGameViewModel) {
        this.memoryGameViewModel = memoryGameViewModel;
    }

    @Override
    public void prepareSuccessView(PlayGameOutputData outputData) {

        memoryGameViewModel.setGameState(
                outputData.getMemoryGame(),
                outputData.getSelectionResult()
        );
    }
}
