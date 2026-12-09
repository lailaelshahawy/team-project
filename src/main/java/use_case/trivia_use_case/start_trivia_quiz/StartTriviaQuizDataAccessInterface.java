package use_case.trivia_use_case.start_trivia_quiz;

import entity.trivia_entity.TriviaQuestion;
import java.util.List;

/**
 * Where the Start Trivia Quiz use case gets its questions from.
 */
public interface StartTriviaQuizDataAccessInterface {
    /**
     * Returns quiz questions for the given category and difficulty.
     */
    List<TriviaQuestion> fetchQuestions(String category, String difficulty);
}
