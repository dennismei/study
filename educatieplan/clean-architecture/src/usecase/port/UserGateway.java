package usecase.port;

import entity.User;

/**
 * We define this interface in the usecase layer, so the outer
 * (adapter) layer can implement it and provide the actual
 * database — without the usecase or entity layer ever knowing
 * a database exists.
 */
public interface UserGateway {
    User createUser(User user);
}
