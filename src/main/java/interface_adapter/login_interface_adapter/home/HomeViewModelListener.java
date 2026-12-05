package interface_adapter.login_interface_adapter.home;

public interface HomeViewModelListener {

    /**
     * The logged-in home state was updated.
     */
    void stateChanged();

    /**
     * A password change attempt occurred.
     */
    void passwordChanged();
}