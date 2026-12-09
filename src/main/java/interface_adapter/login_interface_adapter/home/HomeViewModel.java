package interface_adapter.login_interface_adapter.home;

import java.util.ArrayList;
import java.util.List;

/**
 * View model for the Home View.
 * Manages the home state and notifies listeners of state changes.
 */
public class HomeViewModel {

    public static final String VIEW_NAME = "home";
    public static final String MEMORY_VIEW_NAME = "memory";

    private final List<HomeViewModelListener> listeners = new ArrayList<>();

    private HomeState state = new HomeState();

    public HomeState getState() {
        return this.state;
    }

    /**
     * Updates the state of the Home View Model.
     *
     * @param state the new home state
     */
    public void setState(HomeState state) {
        this.state = state;
    }

    /**
     * Registers a listener to receive notifications of state changes.
     *
     * @param listener the listener to be registered
     */
    public void addListener(HomeViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all registered listeners that the Home View Model's state has changed.
     */
    public void notifyStateChanged() {
        for (HomeViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}