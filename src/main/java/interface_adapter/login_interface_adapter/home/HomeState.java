package interface_adapter.login_interface_adapter.home;

/**
 * The State information representing the logged-in user (homescreen).
 */
public class HomeState {
    private String username = "";

    /**
     * Constructs a copy of an existing Home State.
     *
     * @param copy the Home State to be copied
     */
    public HomeState(HomeState copy) {
        username = copy.username;
    }

    /**
     * Constructs a Home State with default values.
     */
    public HomeState() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}