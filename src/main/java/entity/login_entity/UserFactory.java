package entity.login_entity;

/**
 * Factory for creating CommonUser objects.
 */
public class UserFactory {

    /**
     * Creates a new user with a username and password.
     *
     * @param name the user's username
     * @param password the user's password
     * @return a newly initialized User object
     */
    public User create(String name, String password) {
        return new User(name, password);
    }
}
