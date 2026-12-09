
package app;

import data_access.memory_data_access.MemoryGameImageDataAccessObject;
import data_access.progress_tracker_data_access.FileProgressDataAccessObject;
import entity.memory_entity.MemoryGame;
import entity.memory_entity.Progress;

import interface_adapter.memory_interface_adapter.ViewManager;
import interface_adapter.memory_interface_adapter.ViewManagerModel;
import interface_adapter.memory_interface_adapter.create_game.CreateGameController;
import interface_adapter.memory_interface_adapter.create_game.CreateGamePresenter;
import interface_adapter.memory_interface_adapter.create_game.CreateGameViewModel;
import interface_adapter.memory_interface_adapter.memory_game.MemoryGameViewModel;
import interface_adapter.memory_interface_adapter.play_game.PlayGameController;
import interface_adapter.memory_interface_adapter.play_game.PlayGamePresenter;

import use_case.memory_use_case.create_game.CreateGameInteractor;
import use_case.memory_use_case.play_game.PlayGameInteractor;
import use_case.memory_use_case.record_result.RecordResultInteractor;

import view.memory_view.CreateGameView;
import view.memory_view.MemoryGameView;

import javax.swing.JFrame;
import java.util.function.Supplier;

/**
 * Builds the components required to run the memory game.
 */
public class MemoryGameBuilder {

    private static final String CREATE_GAME_VIEW = "CREATE_GAME";
    private static final String MEMORY_GAME_VIEW = "MEMORY_GAME";

    /**
     * Builds and configures the memory game panel.
     *
     * @param backToHomeAction the action to perform when returning home
     * @param progressDataAccess the data access object for saving progress
     * @param currentUsernameSupplier supplies the current player's username
     * @return the configured view manager
     */
    public ViewManager buildPanel(
            Runnable backToHomeAction,
            FileProgressDataAccessObject progressDataAccess,
            Supplier<String> currentUsernameSupplier) {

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

        // Create the image data access object.
        MemoryGameImageDataAccessObject imageDataAccessObject =
                new MemoryGameImageDataAccessObject();

        // Create the result interactor.
        RecordResultInteractor recordResultInteractor =
                new RecordResultInteractor(
                        progress,
                        progressDataAccess,
                        currentUsernameSupplier
                );

        // Create the Create Game interactor.
        CreateGameInteractor createGameInteractor =
                new CreateGameInteractor(
                        createGamePresenter,
                        imageDataAccessObject
                );

        // Create the Create Game controller.
        CreateGameController createGameController =
                new CreateGameController(createGameInteractor);

        // Create the Play Game controller.
        PlayGameController playGameController =
                createPlayGameController(
                        memoryGameViewModel,
                        recordResultInteractor
                );

        // Create the Create Game view.
        CreateGameView createGameView =
                new CreateGameView(
                        createGameController,
                        createGameViewModel,
                        progress
                );

        if (backToHomeAction != null) {
            createGameView.setBackToHomeAction(backToHomeAction);
        }

        // Create the Memory Game view.
        MemoryGameView memoryGameView =
                new MemoryGameView(
                        memoryGameViewModel,
                        viewManagerModel,
                        playGameController,
                        imageDataAccessObject
                );

        // Register the views.
        viewManager.addView(CREATE_GAME_VIEW, createGameView);
        viewManager.addView(MEMORY_GAME_VIEW, memoryGameView);

        // Display the initial screen.
        viewManagerModel.setState(CREATE_GAME_VIEW);

        return viewManager;
    }

    /**
     * Creates the controller and supporting components for the Play Game use case.
     *
     * @param memoryGameViewModel the ViewModel for the memory game screen
     * @param recordResultInteractor the interactor responsible for recording game results
     * @return the configured Play Game controller
     */
    private PlayGameController createPlayGameController(
            MemoryGameViewModel memoryGameViewModel,
            RecordResultInteractor recordResultInteractor) {

        // Create the Play Game presenter.
        PlayGamePresenter playGamePresenter =
                new PlayGamePresenter(memoryGameViewModel);

        // Create the Play Game interactor.
        PlayGameInteractor playGameInteractor =
                new PlayGameInteractor(
                        playGamePresenter,
                        recordResultInteractor
                );

        return new PlayGameController(playGameInteractor);
    }

    /**
     * Builds the application window.
     *
     * @return the configured memory game window
     */
    public JFrame build() {
        JFrame frame = new JFrame("Memory Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(buildPanel(null, null, null));
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);

        return frame;
    }
}