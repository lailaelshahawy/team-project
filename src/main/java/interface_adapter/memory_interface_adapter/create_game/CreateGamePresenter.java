package interface_adapter.memory_interface_adapter.create_game;

import entity.memory_entity.MemoryGame;
import interface_adapter.memory_interface_adapter.memory_game.MemoryGameViewModel;
import use_case.memory_use_case.create_game.CreateGameOutputBoundary;
import use_case.memory_use_case.create_game.CreateGameOutputData;
import interface_adapter.memory_interface_adapter.ViewManagerModel;

/**
 * The presenter for the Create Game Use Case.
 */
public class CreateGamePresenter implements CreateGameOutputBoundary {

    private final CreateGameViewModel createGameViewModel;
    private final MemoryGameViewModel memoryGameViewModel;
    private final ViewManagerModel viewManagerModel;

    public CreateGamePresenter(CreateGameViewModel createGameViewModel, MemoryGameViewModel memoryGameViewModel, ViewManagerModel viewManagerModel) {
        this.createGameViewModel = createGameViewModel;
        this.memoryGameViewModel = memoryGameViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(CreateGameOutputData outputData) {
        final MemoryGame memoryGame = outputData.getGame();
        createGameViewModel.setErrorMessage("");
        memoryGameViewModel.setMemoryGame(memoryGame);

        viewManagerModel.setState("MEMORY_GAME");
    }

    @Override
    public void prepareFailView(String errorMessage) {
        createGameViewModel.setErrorMessage(errorMessage);
    }
}
