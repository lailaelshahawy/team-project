package interface_adapter.progress_tracker_interface_adapter;

import use_case.progress_tracker_use_case.ViewProgressInputBoundary;
import use_case.progress_tracker_use_case.ViewProgressInputData;

public class ViewProgressController {
    private final ViewProgressInputBoundary interactor;

    public ViewProgressController(ViewProgressInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String username, String gameFilter) {
        interactor.execute(new ViewProgressInputData(username, gameFilter));
    }
}