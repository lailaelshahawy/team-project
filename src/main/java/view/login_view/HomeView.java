package view.login_view;

import interface_adapter.login_interface_adapter.home.HomeViewModel;
import interface_adapter.login_interface_adapter.home.HomeState;
import interface_adapter.login_interface_adapter.home.ChangePasswordController;
import interface_adapter.login_interface_adapter.logout.LogoutController;
import interface_adapter.login_interface_adapter.home.HomeViewModelListener;
import interface_adapter.login_interface_adapter.ViewManagerModel;
import interface_adapter.trivia_interface_adapter.TriviaViewModel;
import use_case.progress_tracker.ProgressView;
import use_case.progress_tracker.ProgressViewModel;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.*;
import java.awt.*;

public class HomeView extends JPanel implements HomeViewModelListener {

    private final HomeViewModel homeViewModel;
    private final ViewManagerModel viewManagerModel;
    private LogoutController logoutController;
    private ChangePasswordController changePasswordController;
    private ProgressViewModel progressViewModel;
    private ProgressView progressView;
    private final JLabel passwordErrorField = new JLabel();
    private final JTextField passwordInputField = new JTextField(15);
    private final JButton changePasswordButton = new JButton("Change Password");

    public HomeView(HomeViewModel homeViewModel,
                    ViewManagerModel viewManagerModel) {
        this.homeViewModel = homeViewModel;
        this.viewManagerModel = viewManagerModel;
        this.homeViewModel.addListener(this);
        passwordInputField.setMaximumSize(passwordInputField.getPreferredSize());
        passwordInputField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final HomeState currentState = homeViewModel.getState();
                currentState.setPassword(passwordInputField.getText());
                homeViewModel.setState(currentState);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                documentListenerHelper();
            }
        });

        changePasswordButton.addActionListener(evt -> {
            final HomeState currentState = homeViewModel.getState();

            this.changePasswordController.execute(
                    currentState.getPassword(),
                    currentState.getUsername()
            );
        });

        JLabel title = new JLabel("Welcome to NeuroArcade!");
        JLabel subtitle = new JLabel("What would you like to do today?");

        JButton triviaButton = new JButton("Trivia Game");
        JButton memoryButton = new JButton("Memory Game");
        JButton progressButton = new JButton("Progress Tracker");
        JButton logoutButton = new JButton("Log Out");

        Dimension smallButtonSize = new Dimension(120, 20);
        changePasswordButton.setPreferredSize(smallButtonSize);
        logoutButton.setPreferredSize(smallButtonSize);

        JPanel accountButtons = new JPanel();
        accountButtons.add(changePasswordButton);
        accountButtons.add(logoutButton);
        logoutButton.addActionListener(evt -> {
            this.logoutController.execute();
        });

        triviaButton.addActionListener(e -> {
            viewManagerModel.setState(TriviaViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        memoryButton.addActionListener(e -> {
            viewManagerModel.setState(HomeViewModel.MEMORY_VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        progressButton.addActionListener(evt -> {
            if (progressViewModel != null && viewManagerModel != null) {
                String activeUser = homeViewModel.getState().getUsername();
                progressViewModel.getState().setUsername(activeUser);
                viewManagerModel.setState(ProgressViewModel.VIEW_NAME);
                viewManagerModel.notifyViewChanged();
                if (progressView != null) {
                    progressView.refreshProgress();
                }
            }
        });

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(Box.createVerticalGlue());

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        triviaButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        memoryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        progressButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(Box.createVerticalStrut(40));
        this.add(title);
        this.add(Box.createVerticalStrut(15));
        this.add(subtitle);
        this.add(Box.createVerticalStrut(30));
        this.add(triviaButton);
        this.add(Box.createVerticalStrut(15));
        this.add(memoryButton);
        this.add(Box.createVerticalStrut(15));
        this.add(progressButton);
        this.add(Box.createVerticalStrut(15));

        JLabel passwordLabel = new JLabel("Enter your new password:");
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordLabel.setHorizontalAlignment(SwingConstants.CENTER);

        this.add(passwordLabel);
        this.add(passwordInputField);
        this.add(passwordErrorField);
        this.add(Box.createVerticalStrut(30));
        this.add(accountButtons);
        this.add(Box.createVerticalGlue());
    }
    public void setLogoutController(LogoutController logoutController) {
        this.logoutController = logoutController;

    }
    public void setChangePasswordController(ChangePasswordController changePasswordController) {
        this.changePasswordController = changePasswordController;
    }

    public void setProgressViewModel(ProgressViewModel progressViewModel) {
        this.progressViewModel = progressViewModel;
    }

    public void setProgressView(ProgressView progressView) {
        this.progressView = progressView;
    }

    @Override
    public void stateChanged() {
        passwordInputField.setText(homeViewModel.getState().getPassword());
    }

    @Override
    public void passwordChanged() {
        HomeState state = homeViewModel.getState();

        if (state.getPasswordError() == null) {
            JOptionPane.showMessageDialog(this,
                    "Password updated for " + state.getUsername());
            passwordInputField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, state.getPasswordError());
        }
    }
}
