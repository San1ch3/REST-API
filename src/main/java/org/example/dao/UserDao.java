package org.example.dao;

import org.example.model.User;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public interface UserDao {

    List<User> findAll();

    User findById(Long id);

    User findByEmail(String email);

    void save(User user);

    void update(User user);

    void delete(Long id);
}