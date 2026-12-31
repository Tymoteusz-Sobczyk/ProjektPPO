package services;

import models.User;
import models.UserRole;

import java.util.List;

public interface IUserService {
    List<User> getAllUsers ();
    void toggleUserActive(int userId);
    void changeUserRole(int userId, UserRole newRole);
    void changeUserPassword(int userId, String newPassword);
}
