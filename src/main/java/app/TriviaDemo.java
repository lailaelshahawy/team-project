package app;

import interface_adapter.trivia.TriviaViewModel;

import javax.swing.*;

/**
 * Development launcher that opens the Trivia Challenge screen directly.
 * All wiring is done by AppBuilder; this class only shows the window.
 * Can be removed once the main menu can navigate to the trivia screen.
 */
public class TriviaDemo {
    public static void main(String[] args) {
        JFrame application = new AppBuilder()
                .addTriviaView()
                .addStartTriviaQuizUseCase()
                .addSubmitTriviaAnswerUseCase()
                .addReviewTriviaResultsUseCase()
                .build(TriviaViewModel.VIEW_NAME);

        application.pack();
        application.setLocationRelativeTo(null);
        application.setVisible(true);
    }
}
