import adapter.persistence.InMemoryUserGateway;
import adapter.web.UserHttpHandler;
import usecase.model.CreateUserRequest;
import usecase.model.CreateUserResponse;
import usecase.service.UserService;

public class Main {
    public static void main(String[] args) {
        InMemoryUserGateway inMemoryUserGateway = new InMemoryUserGateway();
        UserService userService = new UserService(inMemoryUserGateway);
        UserHttpHandler userHttpHandler = new UserHttpHandler(userService);

        mockCreateUserHttpRequest(userHttpHandler);
    }

    private static void mockCreateUserHttpRequest(UserHttpHandler userHttpHandler) {
        CreateUserRequest mockRequest = new CreateUserRequest(
                "mock@mail.com",
                "mockUsername",
                "secret_pw_1234"
        );
        CreateUserResponse response = userHttpHandler.createUserRequest(mockRequest);
        System.out.printf("Finally, the application responds with the user with username %s (%s)", response.getUsername(), response.getEmail());
    }
}