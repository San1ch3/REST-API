package org.example.service;

import org.example.model.Role;
import org.example.model.User;

import java.util.List;

public interface UserService {

    List<User> findAll();

    User findById(Long id);

    void save(User user);

    void update(User user);

    void delete(Long id);

    void saveRole(Role role);
}