package entity;

/**
 * Entities are the business object of an application,
 * they are the least likely to change when an external change happens.
 */
public class User {
    public static final int MIN_USERNAME_LENGTH = 5;
    public static final int MAX_USERNAME_LENGTH = 20;
    public static final int MIN_PASSWORD_LENGTH = 10;
    public static final int MAX_PASSWORD_LENGTH = 100;

    private Long id;
    private String email;
    private String username;
    private String password;

    public User(Long id, String email, String username, String password) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    /**
     * Entities encapsulate the highest level business rules
     */
    public boolean validUsername(String username) {
        return this.username.length() > MIN_USERNAME_LENGTH && this.username.length() < MAX_USERNAME_LENGTH;
    }

    public boolean validPassword() {
        return this.password.length() > MIN_PASSWORD_LENGTH && this.password.length() < MAX_PASSWORD_LENGTH;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
