package memory.use_case.play_game;

import memory.entity.MemoryGame;

public interface PlayGameInputBoundary {

    void execute(PlayGameInputData inputData);

    void hideUnmatchedCards(MemoryGame memoryGame);

    void endGame(MemoryGame memoryGame);
}