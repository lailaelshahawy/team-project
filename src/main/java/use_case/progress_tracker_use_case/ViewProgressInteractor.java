package use_case.progress_tracker_use_case;

import entity.progress_tracker_entity.ScoreRecord;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ViewProgressInteractor implements ViewProgressInputBoundary {
    private final ViewProgressDataAccessInterface progressDataAccess;
    private final ViewProgressOutputBoundary presenter;

    public ViewProgressInteractor(ViewProgressDataAccessInterface progressDataAccess,
                                  ViewProgressOutputBoundary presenter) {
        this.progressDataAccess = progressDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(ViewProgressInputData inputData) {
        final String username = inputData.getUsername();
        if (username == null || username.isBlank()) {
            presenter.prepareFailView("No active user found.");
            return;
        }

        final List<ScoreRecord> allRecords = progressDataAccess.getRecordsForUser(username);

        // Compute highest score achieved per game
        final Map<String, Integer> highScoresByGame = new LinkedHashMap<>();
        for (ScoreRecord record : allRecords) {
            highScoresByGame.merge(record.getGameName(), record.getScore(), Math::max);
        }

        // Filter history by selected game (or keep all), sort newest first, and format as strings
        final String filter = inputData.getGameFilter();
        final List<String> formattedHistory = allRecords.stream()
                .filter(r -> "ALL".equalsIgnoreCase(filter) || r.getGameName().equalsIgnoreCase(filter))
                .sorted(Comparator.comparing(ScoreRecord::getPlayedAt).reversed())
                .map(record -> String.format("%s | %s: %d / %d",
                        record.getFormattedDate(),
                        record.getGameName(),
                        record.getScore(),
                        record.getMaxScore()))
                .collect(Collectors.toList());

        presenter.prepareSuccessView(
                new ViewProgressOutputData(filter, highScoresByGame, formattedHistory)
        );
    }
}