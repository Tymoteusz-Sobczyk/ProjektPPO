package services;

import exceptions.InvalidCredentialsException;
import models.User;
import repositories.IUserRepository;

public class AuthService implements IAuthService {

    private final IUserRepository userRepository;

    public AuthService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String login, String password) {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            throw new InvalidCredentialsException("Login i hasło nie mogą być puste.");
        }

        User user = userRepository.login(login, password);
        if (user == null) {
            throw new InvalidCredentialsException("Nieprawidłowy login lub hasło.");
        }

        if (!user.isActive()) {
            throw new InvalidCredentialsException("Twoje konto jest zablokowane.");
        }

        return user;
    }
}
