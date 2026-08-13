package adapter.web;

import usecase.model.CreateUserRequest;
import usecase.model.CreateUserResponse;
import usecase.service.UserService;

public class UserHttpHandler {
    private final UserService userService;

    public UserHttpHandler(UserService userService) {
        this.userService = userService;
    }

    public CreateUserResponse createUserRequest(CreateUserRequest request) {
        System.out.println("First, the request is received in the HttpHandler");
        return this.userService.createUser(request);
    }
}
