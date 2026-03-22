package org.example.dao;

import org.example.model.Role;
import org.example.model.User;

import java.util.List;

public interface UserDao {

    List<User> findAll();

    User findById(Long id);

    User findByEmail(String email);

    Role findRoleByName(String name);

    void saveRole(Role role);

    void save(User user);

    void update(User user);

    void delete(Long id);
}