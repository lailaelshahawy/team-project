package use_case.memory_use_case.play_game;

import entity.memory_entity.MemoryGame;

public class PlayGameInputData {

    private final MemoryGame memoryGame;
    private final int row;
    private final int column;

    public PlayGameInputData(MemoryGame memoryGame, int row, int column) {
        this.memoryGame = memoryGame;
        this.row = row;
        this.column = column;
    }

    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}