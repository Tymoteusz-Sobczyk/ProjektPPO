package repositories;

import models.*;

import java.sql.Connection;

public interface IUserRepository {
    public User login (String login, String password);
}
