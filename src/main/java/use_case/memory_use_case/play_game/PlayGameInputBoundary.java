package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;

public interface PlayGameInputBoundary {

    void execute(PlayGameInputData inputData);

    void hideUnmatchedCards(MemoryGame memoryGame);

    void endGame(MemoryGame memoryGame);
}