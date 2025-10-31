package modul_5.controllers;

import java.util.List;

import modul_5.models.User;
import modul_5.repository.UserRepository;

public class UserController {
    private UserRepository userRepository;

    public UserController() {
        this.userRepository = new UserRepository();
    }

    public List<User> getAllUsers(String name) {
        return this.userRepository.findUserByName(name);
    }
}
