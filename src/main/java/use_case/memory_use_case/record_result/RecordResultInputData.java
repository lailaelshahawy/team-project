package use_case.memory_use_case.record_result;

import entity.memory_entity.MemoryGame;

public class RecordResultInputData {
    private final MemoryGame memoryGame;

    public RecordResultInputData(MemoryGame memoryGame) {
        this.memoryGame = memoryGame;
    }

    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

}
