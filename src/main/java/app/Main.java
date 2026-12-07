package app;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AppBuilder appBuilder = new AppBuilder();
        JFrame application = appBuilder
                .addLoginView()
                .addSignupView()
                .addHomeView()
                .addChangePasswordView()
                .addProgressView()
                .addSignupUseCase()
                .addLoginUseCase()
                .addLogoutUseCase()
                .addChangePasswordUseCase()
                .addViewProgressUseCase()
                .addTriviaView()
                .addMemoryGameView()
                .addStartTriviaQuizUseCase()
                .addSubmitTriviaAnswerUseCase()
                .addReviewTriviaResultsUseCase()
                .build();

        application.pack();
        application.setLocationRelativeTo(null);
        application.setVisible(true);
    }
}
