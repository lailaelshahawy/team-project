package interface_adapter.login_interface_adapter.signup;

/**
 * Listener interface for receiving state change notifications
 * from the Signup View Model.
 */
public interface SignupViewModelListener {

  /**
   * The signup state was updated.
   */
  void stateChanged();

}
