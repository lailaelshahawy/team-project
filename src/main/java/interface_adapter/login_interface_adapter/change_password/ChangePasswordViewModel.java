package interface_adapter.login_interface_adapter.change_password;


import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * View model for the Change Password View.
 * Manages the view's state and notifies listeners of state changes.
 */
public class ChangePasswordViewModel {
    public static final String VIEW_NAME = "change password";

    private ChangePasswordState state = new ChangePasswordState();
    private final List<ChangePasswordViewModelListener> listeners = new ArrayList<>();

    public ChangePasswordState getState() {
        return state;
    }

    public void setState(ChangePasswordState state) {
        this.state = state;
    }

    /**
     * Registers a listener to receive notifications of state changes.
     *
     * @param listener the listener to be registered
     */
    public void addListener(ChangePasswordViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all registered listeners that the view model's state has changed.
     */
    public void notifyStateChanged() {
        for (ChangePasswordViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
