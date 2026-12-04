package use_case.progress_tracker;

public class ViewProgressController {
    private final ViewProgressInputBoundary interactor;

    public ViewProgressController(ViewProgressInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String username, String gameFilter) {
        interactor.execute(new ViewProgressInputData(username, gameFilter));
    }
}