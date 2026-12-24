package com.example.userapi;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) { this.repo = repo; }

    public List<User> all() { return repo.findAll(); }

    public User get(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public User create(User input) {
        User user = new User();   // ignores any id sent by the client
        copy(input, user);
        return repo.save(user);
    }

    public User update(Long id, User input) {
        User user = get(id);
        copy(input, user);
        return repo.save(user);
    }

    public void delete(Long id) { repo.delete(get(id)); }

    private void copy(User from, User to) {
        to.setName(from.getName());
        to.setEmail(from.getEmail());
    }
}