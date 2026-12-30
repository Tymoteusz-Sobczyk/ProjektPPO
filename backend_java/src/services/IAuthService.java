package services;

import models.*;

public interface IAuthService {
    User login(String login, String password);
}