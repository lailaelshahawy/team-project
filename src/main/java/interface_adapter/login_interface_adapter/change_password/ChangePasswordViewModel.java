package interface_adapter.login_interface_adapter.change_password;



import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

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

    public void addListener(ChangePasswordViewModelListener listener) {
        listeners.add(listener);
    }

    public void notifyStateChanged() {
        for (ChangePasswordViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
