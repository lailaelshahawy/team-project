package interface_adapter.memory_interface_adapter.create_game;

import entity.memory_entity.Difficulty;
import use_case.memory_use_case.create_game.CreateGameInputBoundary;
import use_case.memory_use_case.create_game.CreateGameInputData;
import use_case.memory_use_case.create_game.CreateGameInteractor;

/**
 * The controller for the Create Game Use Case.
 */
public class CreateGameController {

    private final CreateGameInputBoundary createGameUseCaseInteractor;

    public CreateGameController(CreateGameInteractor createGameUseCaseInteractor) {
        this.createGameUseCaseInteractor = createGameUseCaseInteractor;
    }

    /**
     * Executes the Create Game Use Case.
     * @param difficulty the difficulty the user selects for a game
     */
    public void execute(Difficulty difficulty) {
        final CreateGameInputData createGameInputData =
            new CreateGameInputData(difficulty);

        createGameUseCaseInteractor.execute(createGameInputData);
    }
}
