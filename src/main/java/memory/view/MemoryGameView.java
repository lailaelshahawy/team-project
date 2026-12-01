
package memory.view;

import memory.entity.Card;
import memory.entity.MemoryGame;
import memory.entity.SelectionResult;
import memory.interface_adapter.ViewManagerModel;
import memory.interface_adapter.memory_game.MemoryGameViewModel;
import memory.interface_adapter.memory_game.MemoryGameViewModelListener;
import memory.interface_adapter.play_game.PlayGameController;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.List;

public class MemoryGameView extends JPanel
        implements MemoryGameViewModelListener {

    private final MemoryGameViewModel memoryGameViewModel;
    private final ViewManagerModel viewManagerModel;
    private final PlayGameController playGameController;

    private final JPanel boardPanel;
    private final JLabel mistakesLeftLabel;
    private final JButton endGameButton;

    private MemoryGame previousGame;
    private boolean gameOverMessageShown = false;

    /**
     * Creates the view for an active memory game.
     *
     * @param memoryGameViewModel the view model for the memory game
     * @param viewManagerModel the model responsible for switching views
     * @param playGameController the controller for gameplay actions
     */
    public MemoryGameView(
            MemoryGameViewModel memoryGameViewModel,
            ViewManagerModel viewManagerModel,
            PlayGameController playGameController) {

        this.memoryGameViewModel = memoryGameViewModel;
        this.viewManagerModel = viewManagerModel;
        this.playGameController = playGameController;

        this.boardPanel = new JPanel();
        this.mistakesLeftLabel = new JLabel("Mistakes Left: 10");
        this.endGameButton = new JButton("Quit Game");

        memoryGameViewModel.addListener(this);

        initializeView();
    }

    /**
     * Initializes the layout and components of the game view.
     */
    private void initializeView() {

        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(
                "Memory Game",
                SwingConstants.CENTER
        );

        add(titleLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(mistakesLeftLabel);
        bottomPanel.add(endGameButton);

        add(bottomPanel, BorderLayout.SOUTH);

        endGameButton.addActionListener(e -> {

            MemoryGame memoryGame =
                    memoryGameViewModel.getMemoryGame();

            if (memoryGame != null && !memoryGame.isGameOver()) {
                playGameController.endGame(memoryGame);
            }
        });
    }

    /**
     * Displays the cards belonging to the current memory game.
     *
     * @param memoryGame the current memory game
     */
    private void displayBoard(MemoryGame memoryGame) {

        boardPanel.removeAll();

        int rows = memoryGame.getDifficulty().getRows();
        int columns = memoryGame.getDifficulty().getColumns();

        boardPanel.setLayout(
                new GridLayout(rows, columns, 10, 10)
        );

        List<List<Card>> layout = memoryGame.getBoard().getLayout();

        for (int rowIndex = 0; rowIndex < layout.size(); rowIndex++) {

            List<Card> row = layout.get(rowIndex);

            for (int columnIndex = 0;
                 columnIndex < row.size();
                 columnIndex++) {

                Card card = row.get(columnIndex);

                JButton cardButton = new JButton();
                cardButton.setPreferredSize(
                        new Dimension(100, 120)
                );

                updateCardButton(cardButton, card);

                final int rowPosition = rowIndex;
                final int columnPosition = columnIndex;

                cardButton.addActionListener(e -> {

                    MemoryGame currentGame =
                            memoryGameViewModel.getMemoryGame();

                    if (currentGame == null || currentGame.isGameOver()) {
                        return;
                    }

                    playGameController.execute(
                            currentGame,
                            rowPosition,
                            columnPosition
                    );

                    if (memoryGameViewModel.getSelectionResult()
                            == SelectionResult.MISMATCH) {

                        Timer timer = new Timer(1000, event ->
                                playGameController.hideUnmatchedCards(
                                        currentGame
                                )
                        );

                        timer.setRepeats(false);
                        timer.start();
                    }
                });

                boardPanel.add(cardButton);
            }
        }

        mistakesLeftLabel.setText(
                "Mistakes Left: " + memoryGame.getMistakesLeft()
        );

        endGameButton.setEnabled(!memoryGame.isGameOver());

        revalidate();
        repaint();
    }

    /**
     * Updates the view whenever the view model changes.
     */
    @Override
    public void memoryGameViewModelChanged() {

        MemoryGame memoryGame =
                memoryGameViewModel.getMemoryGame();

        if (memoryGame == null) {
            return;
        }

        // Reset the message flag when a new game is created.
        if (memoryGame != previousGame) {
            previousGame = memoryGame;
            gameOverMessageShown = false;
        }

        displayBoard(memoryGame);

        SelectionResult selectionResult =
                memoryGameViewModel.getSelectionResult();

        // Wait until the mismatch cards are hidden before showing
        // the loss message after the final mistake.
        if (memoryGame.isGameOver()
                && selectionResult == SelectionResult.MISMATCH) {
            return;
        }

        if (memoryGame.isGameOver() && !gameOverMessageShown) {

            gameOverMessageShown = true;

            if (memoryGame.isGameComplete()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Congratulations! You won!"
                );

            } else if (memoryGame.getMistakesLeft() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Game Over! You ran out of mistakes."
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "You ended the game. Better luck next time!"
                );
            }

            viewManagerModel.setState("CREATE_GAME");
        }
    }

    /**
     * Updates a card button to show either its image or its hidden state.
     *
     * @param button the button representing the card
     * @param card the card being displayed
     */
    private void updateCardButton(JButton button, Card card) {

        String imagePath;

        if (card.isFaceUp() || card.isMatched()) {
            imagePath = card.getImagePath();
        } else {
            imagePath = "/images/back_of_card.png";
        }

        URL imageURL = getClass().getResource(imagePath);

            if (imageURL == null) {
                throw new IllegalArgumentException(
                        "Image not found: " + card.getImagePath()
                );
            }

            ImageIcon imageIcon = new ImageIcon(imageURL);

            Image image = imageIcon.getImage().getScaledInstance(
                    100,
                    120,
                    Image.SCALE_SMOOTH
            );

            button.setIcon(new ImageIcon(image));
            button.setText("");

        }
    }

