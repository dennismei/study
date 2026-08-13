package adapter.persistence;

import entity.User;
import usecase.port.UserGateway;

import java.util.ArrayList;

public class InMemoryUserGateway implements UserGateway {
    private static final ArrayList<User> userDatabase = new ArrayList<>();

    @Override
    public User createUser(User user) {
        if (userDatabase.add(user)) {
            System.out.println("The user is saved to the database, and the response chain can be started");
            return user;
        }
        return null;
    }
}
