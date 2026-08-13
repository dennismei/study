package usecase.port;

import usecase.model.CreateUserRequest;
import usecase.model.CreateUserResponse;

/**
 * We define this interface in the usecase layer, so the outer
 * (adapter) layer can implement it and provide the actual
 * database — without the usecase or entity layer ever knowing
 * a database exists.
 */
public interface UserGateway {
    CreateUserResponse createUser(CreateUserRequest request);
}
