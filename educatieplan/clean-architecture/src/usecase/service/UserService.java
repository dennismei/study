package usecase.service;

import usecase.model.CreateUserRequest;
import usecase.model.CreateUserResponse;
import usecase.port.UserGateway;

public class UserService {
    private final UserGateway userGateway;

    public UserService(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public CreateUserResponse createUser(CreateUserRequest request) {
        return this.userGateway.createUser(request);
    }
}
