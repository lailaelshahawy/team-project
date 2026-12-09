package view.progress_tracker_view;

import interface_adapter.login_interface_adapter.ViewManagerModel;
import interface_adapter.login_interface_adapter.home.HomeViewModel;
import interface_adapter.progress_tracker_interface_adapter.ProgressState;
import interface_adapter.progress_tracker_interface_adapter.ProgressViewModel;
import interface_adapter.progress_tracker_interface_adapter.ViewProgressController;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Map;

public class ProgressView extends JPanel implements PropertyChangeListener {
    private final ProgressViewModel viewModel;
    private final ViewManagerModel viewManagerModel;
    private ViewProgressController controller;

    private final JComboBox<String> gameFilterBox = new JComboBox<>(new String[]{"ALL", "Trivia", "Memory"});
    private final JTextArea highScoreArea = new JTextArea(4, 35);
    private final DefaultListModel<String> historyListModel = new DefaultListModel<>();

    public ProgressView(ProgressViewModel viewModel, ViewManagerModel viewManagerModel) {
        this.viewModel = viewModel;
        this.viewManagerModel = viewManagerModel;
        this.viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Top bar: Title + Game filter
        final JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(new JLabel("Progress & High Scores"), BorderLayout.WEST);
        topPanel.add(gameFilterBox, BorderLayout.EAST);

        // Center: High scores summary + History list
        highScoreArea.setEditable(false);
        highScoreArea.setBorder(BorderFactory.createTitledBorder("High Scores by Game"));

        final JList<String> historyList = new JList<>(historyListModel);
        final JScrollPane historyScroll = new JScrollPane(historyList);
        historyScroll.setBorder(BorderFactory.createTitledBorder("Score History"));

        final JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.add(highScoreArea, BorderLayout.NORTH);
        centerPanel.add(historyScroll, BorderLayout.CENTER);

        // Bottom: Back button
        final JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            viewManagerModel.setState(HomeViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        gameFilterBox.addActionListener(e -> refreshProgress());

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);
    }

    public void setViewProgressController(ViewProgressController controller) {
        this.controller = controller;
    }

    public void refreshProgress() {
        if (controller != null) {
            final String user = viewModel.getState().getUsername();
            final String filter = (String) gameFilterBox.getSelectedItem();
            controller.execute(user, filter);
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        final ProgressState state = (ProgressState) evt.getNewValue();

        if (state.getErrorMessage() != null) {
            JOptionPane.showMessageDialog(this, state.getErrorMessage());
            return;
        }

        final StringBuilder sb = new StringBuilder();
        if (state.getHighScoresByGame().isEmpty()) {
            sb.append("No games played yet.");
        } else {
            for (Map.Entry<String, Integer> entry : state.getHighScoresByGame().entrySet()) {
                sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
        }
        highScoreArea.setText(sb.toString());

        historyListModel.clear();
        for (String row : state.getHistoryRows()) {
            historyListModel.addElement(row);
        }
    }
}
