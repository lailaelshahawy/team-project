
package view.memory_view;

import interface_adapter.memory_interface_adapter.create_game.CreateGameController;
import interface_adapter.memory_interface_adapter.create_game.CreateGameViewModel;
import interface_adapter.memory_interface_adapter.create_game.CreateGameViewModelListener;
import entity.memory_entity.Difficulty;
import entity.memory_entity.Progress;

import javax.swing.*;
import java.awt.*;

public class CreateGameView extends JPanel implements CreateGameViewModelListener {

    private final CreateGameController createGameController;
    private final CreateGameViewModel createGameViewModel;
    private final Progress progress;

    private Difficulty selectedDifficulty = Difficulty.EASY;

    private final JToggleButton easyButton;
    private final JToggleButton mediumButton;
    private final JToggleButton hardButton;

    private final JButton startButton;
    private final JButton backButton = new JButton("Back to Home");
    private final JLabel errorMessageLabel;
    private final JLabel totalScoreLabel;
    private final JPanel progressPanel;
    private final String instructions;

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

    public void setBackToHomeAction(Runnable backToHomeAction) {
        backButton.setVisible(true);
        backButton.addActionListener(e -> backToHomeAction.run());
    }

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

    @Override
    public void createGameViewModelChanged() {
        errorMessageLabel.setText(
                createGameViewModel.getErrorMessage()
        );
    }
}
