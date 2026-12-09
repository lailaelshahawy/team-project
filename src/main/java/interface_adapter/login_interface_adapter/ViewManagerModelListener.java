package interface_adapter.login_interface_adapter;

/**
 * Listener interface for receiving view change notifications
 * from the View Manager Model.
 */
public interface ViewManagerModelListener {

  /**
   * Update which view is currently being displayed.
   */
  void viewChanged();
}
