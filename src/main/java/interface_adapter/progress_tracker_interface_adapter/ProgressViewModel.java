package interface_adapter.progress_tracker_interface_adapter;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class ProgressViewModel {
    public static final String VIEW_NAME = "progress";

    private ProgressState state = new ProgressState();
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public ProgressState getState() {
        return state;
    }

    public void setState(ProgressState state) {
        this.state = state;
    }

    public void firePropertyChanged() {
        support.firePropertyChange("state", null, this.state);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}