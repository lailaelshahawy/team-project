package use_case.progress_tracker;

public interface ViewProgressOutputBoundary {
    void prepareSuccessView(ViewProgressOutputData outputData);

    void prepareFailView(String errorMessage);
}