package org.example.dao;

import org.example.model.User;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

public interface UserDao {

    List<User> findAll();

    User findById(Long id);

    void save(User user);

    void update(User user);

    void delete(Long id);

    @Repository
    class UserDaoImpl implements UserDao {

        @PersistenceContext
        private EntityManager entityManager;

        @Override
        public List<User> findAll() {
            return entityManager.createQuery("from User", User.class).getResultList();
        }

        @Override
        public User findById(Long id) {
            return entityManager.find(User.class, id);
        }

        @Override
        public void save(User user) {
            entityManager.persist(user);
        }

        @Override
        public void update(User user) {
            entityManager.merge(user);
        }

        @Override
        public void delete(Long id) {
            User user = findById(id);
            if (user != null) {
                entityManager.remove(user);
            }
        }
    }
}