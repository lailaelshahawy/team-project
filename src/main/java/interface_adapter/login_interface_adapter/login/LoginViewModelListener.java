package interface_adapter.login_interface_adapter.login;

/**
 * Listener interface for receiving state change notifications
 * from the Login View Model.
 */
public interface LoginViewModelListener {

  /**
   * The login state was updated.
   */
  void stateChanged();

}
