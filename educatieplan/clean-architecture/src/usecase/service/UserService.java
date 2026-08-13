package usecase.service;

import entity.User;
import usecase.model.CreateUserRequest;
import usecase.model.CreateUserResponse;
import usecase.port.UserGateway;

/**
 * The usecase layer consists of all application specific logic.
 * It orchestrates how data is handled to and from the entity layer.
 */
public class UserService {
    private final UserGateway userGateway;

    public UserService(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public CreateUserResponse createUser(CreateUserRequest request) {
        System.out.println("Then, the request is redirected and received in the service");
        User user = this.userGateway.createUser(toEntity(request));
        return toModel(user);
    }

    private User toEntity(CreateUserRequest request) {
        System.out.println("The service maps the request to a compliable form for our in memory database");
        return new User(
                (long)(Math.random() * 100),
                request.getEmail(),
                request.getUsername(),
                request.getPassword()
        );
    }

    private CreateUserResponse toModel(User user) {
        System.out.println("Similarly, the user is mapped to a response for the HttpHandler");
        return new CreateUserResponse(
                user.getUsername(),
                user.getEmail()
        );
    }
}
