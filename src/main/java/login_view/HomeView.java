package login_view;

import login_interface_adapter.home.HomeViewModel;

import javax.swing.*;
        import java.awt.*;

public class HomeView extends JPanel {

    private final HomeViewModel homeViewModel;

    public HomeView(HomeViewModel homeViewModel) {
        this.homeViewModel = homeViewModel;

        JLabel title = new JLabel("Welcome to BrainMaxxing!");
        JLabel subtitle = new JLabel("What would you like to do today?");

        JButton triviaButton = new JButton("Trivia Game");
        JButton memoryButton = new JButton("Memory Game");
        JButton progressButton = new JButton("Progress Tracker");
        JButton achievementsButton = new JButton("Achievements");

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        triviaButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        memoryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        progressButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        achievementsButton.setAlignmentX(Component.CENTER_ALIGNMENT);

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
    }
}
