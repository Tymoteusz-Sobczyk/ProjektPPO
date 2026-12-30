package services;

import models.*;
import repositories.IUserRepository;

public class AuthService implements IAuthService {

    private final IUserRepository userRepository;

    public AuthService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String login, String password) {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return null;
        }
        else {
            return userRepository.login(login, password);
        }
    }
}