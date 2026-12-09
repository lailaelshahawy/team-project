package interface_adapter.progress_tracker_interface_adapter;

import use_case.progress_tracker_use_case.ViewProgressOutputBoundary;
import use_case.progress_tracker_use_case.ViewProgressOutputData;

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
        state.setHistoryRows(outputData.getFormattedHistory());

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