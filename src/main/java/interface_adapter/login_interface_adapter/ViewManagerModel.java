package interface_adapter.login_interface_adapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Model for the View Manager. Its state is the name of the View which
 * is currently active. An initial state of "" is used.
 */
public class ViewManagerModel {

    private final List<ViewManagerModelListener> listeners = new ArrayList<>();

    private String currentViewName = "";

    public String getCurrentViewName() {
        return this.currentViewName;
    }

    public void setState(String currentViewName) {
        this.currentViewName = currentViewName;
    }

    /**
     * Registers a listener to receive notifications of view changes.
     *
     * @param listener the listener to be registered
     */
    public void addListener(ViewManagerModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all registered listeners that the active view has changed.
     */
    public void notifyViewChanged() {
        for (ViewManagerModelListener listener : listeners) {
            listener.viewChanged();
        }
    }

}
