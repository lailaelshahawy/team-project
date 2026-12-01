
package memory.interface_adapter.play_game;

import memory.interface_adapter.memory_game.MemoryGameViewModel;
import memory.use_case.play_game.PlayGameOutputBoundary;
import memory.use_case.play_game.PlayGameOutputData;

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
