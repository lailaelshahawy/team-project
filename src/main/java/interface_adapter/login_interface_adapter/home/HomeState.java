package interface_adapter.login_interface_adapter.home;

/**
 * The State information representing the logged-in user (homescreen).
 */
public class HomeState {
    private String username = "";

    public HomeState(HomeState copy) {
        username = copy.username;
    }

    public HomeState() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}