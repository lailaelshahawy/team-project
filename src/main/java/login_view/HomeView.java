package login_view;

import login_interface_adapter.home.HomeViewModel;
import login_interface_adapter.logout.LogoutController;

import javax.swing.*;
        import java.awt.*;

public class HomeView extends JPanel {

    private final HomeViewModel homeViewModel;
    private LogoutController logoutController;

    public HomeView(HomeViewModel homeViewModel) {
        this.homeViewModel = homeViewModel;

        JLabel title = new JLabel("Welcome to BrainMaxxing!");
        JLabel subtitle = new JLabel("What would you like to do today?");

        JButton triviaButton = new JButton("Trivia Game");
        JButton memoryButton = new JButton("Memory Game");
        JButton progressButton = new JButton("Progress Tracker");
        JButton achievementsButton = new JButton("Achievements");
        JButton logoutButton = new JButton("Log Out");
        logoutButton.addActionListener(evt -> {
            this.logoutController.execute();
        });

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        triviaButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        memoryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        progressButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        achievementsButton.setAlignmentX(Component.CENTER_ALIGNMENT);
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
        this.add(achievementsButton);
        this.add(Box.createVerticalStrut(30));
        this.add(logoutButton);
    }
    public void setLogoutController(LogoutController logoutController) {
        this.logoutController = logoutController;
    }
}
