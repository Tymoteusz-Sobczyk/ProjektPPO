package repositories;

import models.*;

import java.sql.Connection;

public interface IUserRepository extends IRepository<User, Integer> {

    public User login (String login, String password);
    void updateActive(int userId, boolean active);
    void updatePassword(int userId, String newPassword);
    void updateRole(int userId, UserRole newRole);
}
