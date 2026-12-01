package memory.use_case.record_result;

import memory.entity.MemoryGame;

public class RecordResultInputData {
    private final MemoryGame memoryGame;

    public RecordResultInputData(MemoryGame memoryGame) {
        this.memoryGame = memoryGame;
    }

    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

}
