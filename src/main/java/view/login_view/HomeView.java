package view.login_view;

import interface_adapter.login_interface_adapter.ViewManagerModel;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordViewModel;
import interface_adapter.login_interface_adapter.home.HomeViewModel;
import interface_adapter.login_interface_adapter.home.HomeViewModelListener;
import interface_adapter.login_interface_adapter.logout.LogoutController;
import interface_adapter.trivia_interface_adapter.TriviaViewModel;
import java.awt.*;
import javax.swing.*;
import use_case.progress_tracker.ProgressView;
import use_case.progress_tracker.ProgressViewModel;

/**
 * The view for the Home Screen.
 * Displays the available application features and responds to state changes
 * in the Home View Model.
 */
public class HomeView extends JPanel implements HomeViewModelListener {

    private final HomeViewModel homeViewModel;
    private final ViewManagerModel viewManagerModel;
    private LogoutController logoutController;
    private ProgressViewModel progressViewModel;
    private ProgressView progressView;
    private ChangePasswordViewModel changePasswordViewModel;
    private final JButton changePasswordButton = new JButton("Change Password");

    /**
     * Constructs the Home View.
     *
     * @param homeViewModel the view model for the Home View
     * @param viewManagerModel the model responsible for managing view navigation
     */
    public HomeView(HomeViewModel homeViewModel,
                    ViewManagerModel viewManagerModel) {
        this.homeViewModel = homeViewModel;
        this.viewManagerModel = viewManagerModel;
        this.homeViewModel.addListener(this);

        changePasswordButton.addActionListener(evt -> {
            String activeUser = homeViewModel.getState().getUsername();

            changePasswordViewModel.getState().setUsername(activeUser);
            changePasswordViewModel.getState().setPassword("");
            changePasswordViewModel.getState().setPasswordError(null);
            changePasswordViewModel.notifyStateChanged();

            viewManagerModel.setState(ChangePasswordViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        final JLabel title = new JLabel("Welcome to NeuroArcade!");
        final JLabel subtitle = new JLabel("What would you like to do today?");

        final JButton triviaButton = new JButton("Trivia Game");
        final JButton memoryButton = new JButton("Memory Game");
        final JButton progressButton = new JButton("Progress Tracker");
        final JButton logoutButton = new JButton("Log Out");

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


        this.add(Box.createVerticalStrut(30));
        this.add(accountButtons);
        this.add(Box.createVerticalGlue());
    }

    public void setLogoutController(LogoutController logoutController) {
        this.logoutController = logoutController;

    }

    public void setProgressViewModel(ProgressViewModel progressViewModel) {
        this.progressViewModel = progressViewModel;
    }

    public void setProgressView(ProgressView progressView) {
        this.progressView = progressView;
    }

    @Override
    public void stateChanged() {
    }

    public void setChangePasswordViewModel(
            ChangePasswordViewModel changePasswordViewModel) {
        this.changePasswordViewModel = changePasswordViewModel;
    }
}
