package use_case.progress_tracker_use_case;

public interface ViewProgressOutputBoundary {
    void prepareSuccessView(ViewProgressOutputData outputData);

    void prepareFailView(String errorMessage);
}