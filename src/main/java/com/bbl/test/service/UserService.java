package com.bbl.test.service;

import com.bbl.test.exception.ResourceNotFoundException;
import com.bbl.test.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final List<User> users = new ArrayList<>();

    @PostConstruct
    public void init() {
        users.add(new User(1L, "Leanne Graham", "Bret", "Sincere@april.biz", "1-770-736-8031 x56442", "hildegard.org"));
        users.add(new User(2L, "Ervin Howell", "Antonette", "Shanna@melissa.tv", "90566-7771", "anastasia.net"));
    }

    public List<User> getUserList() {
        return users;
    }

    public User getUserById(Long id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public User createUser(User user) {
        boolean exist = users.stream().anyMatch(u -> u.getUsername().equals(user.getUsername()));

        if (exist) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        long nextId = users.stream().map(User::getId).max(Long::compareTo).orElse(0L) + 1;
        user.setId(nextId);
        users.add(user);

        return user;
    }

    public User updateUser(Long id, User updatedUser) {
        User existingUser = users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        existingUser.setName(updatedUser.getName());
        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhone(updatedUser.getPhone());
        existingUser.setWebsite(updatedUser.getWebsite());

        return existingUser;
    }

    public void deleteUser(Long id) {
        User existingUser = users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        users.remove(existingUser);
    }

}
