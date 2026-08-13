package usecase.port;

import usecase.model.CreateUserRequest;
import usecase.model.CreateUserResponse;

public interface UserGateway {
    CreateUserResponse createUser(CreateUserRequest request);
}
