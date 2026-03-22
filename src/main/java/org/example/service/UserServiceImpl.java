package org.example.service;

import org.example.dao.UserDao;
import org.example.model.Role;
import org.example.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserDao userDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userDao.findById(id);
    }

    @Override
    @Transactional
    public void save(User user) {
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new RuntimeException("Password is empty");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Set<Role> roles = user.getRoles().stream()
                .map(role -> {
                    String roleName = role.getName().startsWith("ROLE_")
                            ? role.getName()
                            : "ROLE_" + role.getName();

                    Role dbRole = userDao.findRoleByName(roleName);

                    if (dbRole == null) {
                        dbRole = new Role(roleName);
                        userDao.saveRole(dbRole);
                    }

                    return dbRole;
                })
                .collect(Collectors.toSet());

        user.setRoles(roles);

        userDao.save(user);
    }

    @Override
    @Transactional
    public void update(User user) {
        User existingUser = userDao.findById(user.getId());

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            user.setPassword(existingUser.getPassword());
        } else if (!user.getPassword().startsWith("$2a$") &&
                !user.getPassword().startsWith("$2b$") &&
                !user.getPassword().startsWith("$2y$")) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        Set<Role> roles = user.getRoles().stream()
                .map(role -> {
                    String roleName = role.getName().startsWith("ROLE_")
                            ? role.getName()
                            : "ROLE_" + role.getName();

                    Role dbRole = userDao.findRoleByName(roleName);

                    if (dbRole == null) {
                        dbRole = new Role(roleName);
                        userDao.saveRole(dbRole);
                    }

                    return dbRole;
                })
                .collect(Collectors.toSet());

        user.setRoles(roles);

        userDao.update(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userDao.delete(id);
    }

    @Override
    @Transactional
    public void saveRole(Role role) {
        userDao.saveRole(role);
    }
}