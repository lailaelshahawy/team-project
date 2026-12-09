package interface_adapter.progress_tracker_interface_adapter;

import entity.progress_tracker_entity.ScoreRecord;
import use_case.progress_tracker_use_case.ViewProgressOutputData;
import use_case.progress_tracker_use_case.ViewProgressOutputBoundary;

import java.util.ArrayList;
import java.util.List;

public class ViewProgressPresenter implements ViewProgressOutputBoundary {
    private final ProgressViewModel viewModel;

    public ViewProgressPresenter(ProgressViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(ViewProgressOutputData outputData) {
        final ProgressState state = viewModel.getState();
        state.setSelectedGame(outputData.getSelectedGame());
        state.setHighScoresByGame(outputData.getHighScoresByGame());
        state.setErrorMessage(null);

        final List<String> formattedRows = new ArrayList<>();
        for (ScoreRecord record : outputData.getScoreHistory()) {
            formattedRows.add(String.format("%s | %s: %d / %d",
                    record.getFormattedDate(),
                    record.getGameName(),
                    record.getScore(),
                    record.getMaxScore()));
        }
        state.setHistoryRows(formattedRows);

        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        final ProgressState state = viewModel.getState();
        state.setErrorMessage(errorMessage);
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }
}