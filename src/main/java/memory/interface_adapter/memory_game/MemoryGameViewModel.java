package memory.interface_adapter.memory_game;

import memory.entity.MemoryGame;
import java.util.ArrayList;
import java.util.List;

public class MemoryGameViewModel {

    private final List<MemoryGameViewModelListener> listeners =
            new ArrayList<>();

    private MemoryGame memoryGame;

    public MemoryGame getMemoryGame() {
        return memoryGame;
    }

    public void setMemoryGame(MemoryGame memoryGame) {
        this.memoryGame = memoryGame;
        notifyListeners();
    }

    public void addListener(MemoryGameViewModelListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (MemoryGameViewModelListener listener : listeners) {
            listener.memoryGameViewModelChanged();
        }
    }
}