
package view.memory_view;

import interface_adapter.memory_interface_adapter.create_game.CreateGameController;
import interface_adapter.memory_interface_adapter.create_game.CreateGameViewModel;
import interface_adapter.memory_interface_adapter.create_game.CreateGameViewModelListener;
import entity.memory_entity.Difficulty;
import entity.memory_entity.Progress;

import javax.swing.*;
import java.awt.*;

/**
 * Displays the screen where players can select a difficulty and start
 * a new memory game.
 *
 * <p>Also displays the player's total score, games won and lost for
 * each difficulty, error messages, and game instructions. Listens for
 * changes to the CreateGameViewModel and updates the displayed error
 * message accordingly.</p>
 */
public class CreateGameView extends JPanel implements CreateGameViewModelListener {

    /**
     * Controller used to request the creation of a new memory game.
     */
    private final CreateGameController createGameController;

    /**
     * View model containing the state associated with the create game view.
     */
    private final CreateGameViewModel createGameViewModel;

    /**
     * Entity containing the player's cumulative score and game statistics.
     */
    private final Progress progress;

    /**
     * The difficulty currently selected by the player.
     */
    private Difficulty selectedDifficulty = Difficulty.EASY;

    /**
     * Button used to select the easy difficulty.
     */
    private final JToggleButton easyButton;

    /**
     * Button used to select the medium difficulty.
     */
    private final JToggleButton mediumButton;

    /**
     * Button used to select the hard difficulty.
     */
    private final JToggleButton hardButton;

    /**
     * Button used to start a new memory game.
     */
    private final JButton startButton;

    /**
    * Button used to return to home
    */
    private final JButton backButton = new JButton("Back to Home");

    /**
     * Label used to display game creation error messages.
     */
    private final JLabel errorMessageLabel;

    /**
     * Label used to display the player's total score.
     */
    private final JLabel totalScoreLabel;

    /**
     * Panel containing the player's game statistics for each difficulty.
     */
    private final JPanel progressPanel;

    /**
     * Instructions displayed to the player on the create game screen.
     */
    private final String instructions;

    /**
     * Constructs the create game view with its controller, view model,
     * and progress entity.
     *
     * <p>Initializes the difficulty buttons, game controls, progress
     * display, and instructions. Registers this view as a listener
     * to the view model and refreshes the progress statistics when
     * the screen becomes visible.</p>
     *
     * @param createGameController the controller used to request game creation
     * @param createGameViewModel the view model containing create game state
     * @param progress the entity containing the player's game statistics
     */
    public CreateGameView(
            CreateGameController createGameController,
            CreateGameViewModel createGameViewModel,
            Progress progress) {

        this.createGameController = createGameController;
        this.createGameViewModel = createGameViewModel;
        this.progress = progress;

        this.easyButton = new JToggleButton("Easy (3 × 4)");
        this.mediumButton = new JToggleButton("Medium (4 × 4)");
        this.hardButton = new JToggleButton("Hard (4 × 6)");

        this.startButton = new JButton("Start Game");
        this.errorMessageLabel = new JLabel(" ");
        this.totalScoreLabel = new JLabel();
        this.progressPanel = new JPanel();
        this.instructions = createGameViewModel.getInstructions();

        createGameViewModel.addListener(this);

        initializeView();
        initializeButtonListeners();
        updateProgress();

        // Refresh statistics whenever this screen becomes visible again.
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                updateProgress();
            }
        });
    }
    
  /**
  * Sets the action to perform when the back button is clicked.
  *
  * @param backToHomeAction the action to execute when returning to the home screen
  */
   public void setBackToHomeAction(Runnable backToHomeAction) {
        backButton.setVisible(true);
        backButton.addActionListener(e -> backToHomeAction.run());
    }

    /**
     * Initializes the layout and visual components of the create game screen.
     *
     * <p>Arranges the title, score, progress statistics, difficulty
     * selection buttons, start button, error message, and instructions
     * vertically.</p>
     */
    private void initializeView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Memory Game");
        JLabel difficultyLabel = new JLabel("Select a difficulty:");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        totalScoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        difficultyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        easyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        mediumButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        hardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setVisible(false);
        errorMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instructionsLabel = new JLabel(instructions);
        instructionsLabel.setAlignmentX(CENTER_ALIGNMENT);
        instructionsLabel.setFont(new Font("Arial", Font.BOLD, 12));

        // Group difficulty buttons so only one can be selected.
        ButtonGroup difficultyGroup = new ButtonGroup();
        difficultyGroup.add(easyButton);
        difficultyGroup.add(mediumButton);
        difficultyGroup.add(hardButton);

        easyButton.setSelected(true);

        // Progress statistics.
        progressPanel.setLayout(new GridLayout(0, 3, 15, 8));
        progressPanel.setMaximumSize(new Dimension(500, 150));
        progressPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Box.createVerticalStrut(25));
        add(titleLabel);
        add(Box.createVerticalStrut(15));
        add(totalScoreLabel);
        add(Box.createVerticalStrut(10));
        add(progressPanel);
        add(Box.createVerticalStrut(25));

        add(difficultyLabel);
        add(Box.createVerticalStrut(15));
        add(easyButton);
        add(Box.createVerticalStrut(10));
        add(mediumButton);
        add(Box.createVerticalStrut(10));
        add(hardButton);
        add(Box.createVerticalStrut(25));
        add(startButton);
        add(Box.createVerticalStrut(15));
        add(Box.createVerticalStrut(10));
        add(backButton);
        add(errorMessageLabel);
        add(Box.createVerticalStrut(25));
        add(instructionsLabel);
    }

    /**
     * Registers action listeners for the difficulty selection buttons
     * and the start button.
     *
     * <p>Updates the selected difficulty when a difficulty button is
     * clicked and requests game creation when the start button is clicked.</p>
     */
    private void initializeButtonListeners() {

        easyButton.addActionListener(e ->
                selectedDifficulty = Difficulty.EASY
        );

        mediumButton.addActionListener(e ->
                selectedDifficulty = Difficulty.MEDIUM
        );

        hardButton.addActionListener(e ->
                selectedDifficulty = Difficulty.HARD
        );

        startButton.addActionListener(e ->
                createGameController.execute(selectedDifficulty)
        );
    }

    /**
     * Refreshes the progress display with the player's current total
     * score and the number of games won and lost at each difficulty.
     *
     * <p>Rebuilds the progress panel using the values stored in the
     * Progress entity, then refreshes the panel layout.</p>
     */
    private void updateProgress() {
        totalScoreLabel.setText(
                "Total Score: " + progress.getTotalScore()
        );

        progressPanel.removeAll();

        progressPanel.add(new JLabel("Difficulty"));
        progressPanel.add(new JLabel("Games Won"));
        progressPanel.add(new JLabel("Games Lost"));

        for (Difficulty difficulty : Difficulty.values()) {
            progressPanel.add(new JLabel(difficulty.toString()));

            progressPanel.add(new JLabel(
                    String.valueOf(progress.getGamesWon(difficulty))
            ));

            progressPanel.add(new JLabel(
                    String.valueOf(progress.getGamesLost(difficulty))
            ));
        }

        revalidate();
        repaint();
    }

    /**
     * Updates the error message displayed on the create game screen
     * when the CreateGameViewModel changes.
     */
    @Override
    public void createGameViewModelChanged() {
        errorMessageLabel.setText(
                createGameViewModel.getErrorMessage()
        );
    }
}