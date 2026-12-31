package services;

import exceptions.ResourceNotFoundException;
import models.User;
import models.UserRole;
import repositories.IUserRepository;

import java.util.List;

public class UserService implements IUserService {
    private final IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers (){
        return userRepository.findAll();
    }

    @Override
    public void toggleUserActive(int userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono użytkownika o ID: " + userId));

        userRepository.updateActive(userId, !user.isActive());
    }

    public void changeUserRole(int userId, UserRole newRole){

    }
    public void changeUserPassword(int userId, String newPassword){

    }

}
