package interface_adapter.login_interface_adapter.home;

/**
 * Listener interface for receiving state change notifications
 * from the Home View Model.
 */
public interface HomeViewModelListener {

    /**
     * The logged-in home state was updated.
     */
    void stateChanged();

}