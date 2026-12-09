package data_access.progress_tracker_data_access;

import entity.progress_tracker_entity.ScoreRecord;
import use_case.progress_tracker_use_case.ViewProgressDataAccessInterface;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileProgressDataAccessObject implements ViewProgressDataAccessInterface {
    private static final String HEADER = "username,gameName,score,maxScore,playedAt";
    private final Path csvPath;

    public FileProgressDataAccessObject (String csvFilePath) {
        this.csvPath = Paths.get(csvFilePath);
        initializeFile();
    }

    private void initializeFile() {
        try {
            if (!Files.exists(csvPath)) {
                Files.writeString(csvPath, HEADER + System.lineSeparator());
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize scores file: " + csvPath, e);
        }
    }

    @Override
    public void saveScoreRecord(ScoreRecord record) {
        final String line = String.join(",",
                record.getUsername(),
                record.getGameName(),
                String.valueOf(record.getScore()),
                String.valueOf(record.getMaxScore()),
                record.getPlayedAt().toString());
        try {
            Files.writeString(csvPath, line + System.lineSeparator(), StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save score record", e);
        }
    }

    @Override
    public List<ScoreRecord> getRecordsForUser(String username) {
        final List<ScoreRecord> results = new ArrayList<>();
        try {
            final List<String> lines = Files.readAllLines(csvPath);
            for (int i = 1; i < lines.size(); i++) {
                final String line = lines.get(i).trim();
                if (line.isEmpty()) continue;
                final String[] parts = line.split(",");
                if (parts.length == 5 && parts[0].equals(username)) {
                    results.add(new ScoreRecord(
                            parts[0],
                            parts[1],
                            Integer.parseInt(parts[2]),
                            Integer.parseInt(parts[3]),
                            LocalDateTime.parse(parts[4])
                    ));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read score records", e);
        }
        return results;
    }
}