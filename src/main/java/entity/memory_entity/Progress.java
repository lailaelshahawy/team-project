
package entity.memory_entity;

import java.util.EnumMap;
import java.util.Map;

public class Progress {

    private int totalScore;

    private final Map<Difficulty, Integer> gamesWon;
    private final Map<Difficulty, Integer> gamesLost;

    public Progress() {
        totalScore = 0;

        gamesWon = new EnumMap<>(Difficulty.class);
        gamesLost = new EnumMap<>(Difficulty.class);

        for (Difficulty difficulty : Difficulty.values()) {
            gamesWon.put(difficulty, 0);
            gamesLost.put(difficulty, 0);
        }
    }

    public void recordWin(Difficulty difficulty, int mistakesLeft) {
        int gameScore = 1 + mistakesLeft;

        totalScore += gameScore;
        gamesWon.put(difficulty, gamesWon.get(difficulty) + 1);
    }

    public void recordLoss(Difficulty difficulty) {
        gamesLost.put(difficulty, gamesLost.get(difficulty) + 1);
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getGamesWon(Difficulty difficulty) {
        return gamesWon.get(difficulty);
    }

    public int getGamesLost(Difficulty difficulty) {
        return gamesLost.get(difficulty);
    }
}
