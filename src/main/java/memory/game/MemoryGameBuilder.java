
package memory.game;

import memory.data_access.ImageDataAccessObject;
import memory.entity.Progress;

import memory.interface_adapter.ViewManager;
import memory.interface_adapter.ViewManagerModel;

import memory.interface_adapter.create_game.CreateGameController;
import memory.interface_adapter.create_game.CreateGamePresenter;
import memory.interface_adapter.create_game.CreateGameViewModel;

import memory.interface_adapter.memory_game.MemoryGameViewModel;
import memory.interface_adapter.play_game.PlayGameController;
import memory.interface_adapter.play_game.PlayGamePresenter;

import memory.use_case.create_game.CreateGameInteractor;
import memory.use_case.play_game.PlayGameInteractor;
import memory.use_case.record_result.RecordResultInteractor;

import memory.view.CreateGameView;
import memory.view.MemoryGameView;
import memory.entity.MemoryGame;

import javax.swing.JFrame;

public class MemoryGameBuilder {

    private static final String CREATE_GAME_VIEW = "CREATE_GAME";
    private static final String MEMORY_GAME_VIEW = "MEMORY_GAME";

    public JFrame build() {

        // Create the shared Progress object.
        Progress progress = new Progress();

        // Create the ViewModels.
        CreateGameViewModel createGameViewModel =
                new CreateGameViewModel(MemoryGame.getInstructions());

        MemoryGameViewModel memoryGameViewModel =
                new MemoryGameViewModel();

        // Create the navigation components.
        ViewManagerModel viewManagerModel =
                new ViewManagerModel();

        ViewManager viewManager =
                new ViewManager(viewManagerModel);

        // Create the Create Game presenter.
        CreateGamePresenter createGamePresenter =
                new CreateGamePresenter(
                        createGameViewModel,
                        memoryGameViewModel,
                        viewManagerModel
                );

        // Create the data access object.
        ImageDataAccessObject imageDataAccessObject =
                new ImageDataAccessObject();

        // Create the result interactor.
        RecordResultInteractor recordResultInteractor =
                new RecordResultInteractor(progress);

        // Create the Create Game interactor.
        CreateGameInteractor createGameInteractor =
                new CreateGameInteractor(
                        createGamePresenter,
                        imageDataAccessObject
                );

        // Create the Create Game controller.
        CreateGameController createGameController =
                new CreateGameController(createGameInteractor);

        // Create the Play Game presenter.
        PlayGamePresenter playGamePresenter =
                new PlayGamePresenter(memoryGameViewModel);

        // Create the Play Game interactor.
        PlayGameInteractor playGameInteractor =
                new PlayGameInteractor(
                        playGamePresenter,
                        recordResultInteractor
                );

        // Create the Play Game controller.
        PlayGameController playGameController =
                new PlayGameController(playGameInteractor);

        // Create the Create Game view.
        CreateGameView createGameView =
                new CreateGameView(
                        createGameController,
                        createGameViewModel,
                        progress
                );

        // Create the Memory Game view.
        MemoryGameView memoryGameView =
                new MemoryGameView(
                        memoryGameViewModel,
                        viewManagerModel,
                        playGameController
                );

        // Register the views.
        viewManager.addView(CREATE_GAME_VIEW, createGameView);
        viewManager.addView(MEMORY_GAME_VIEW, memoryGameView);

        // Display the initial screen.
        viewManagerModel.setState(CREATE_GAME_VIEW);

        // Create the application window.
        JFrame frame = new JFrame("Memory Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(viewManager);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);

        return frame;
    }
}
