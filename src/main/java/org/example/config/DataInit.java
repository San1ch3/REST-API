package org.example.config;

import org.example.dao.UserDao;
import org.example.model.Role;
import org.example.model.User;
import org.example.service.UserService;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInit implements ApplicationListener<ContextRefreshedEvent> {

    private final UserService userService;
    private final UserDao userDao;
    private boolean initialized = false;

    public DataInit(UserService userService, UserDao userDao) {
        this.userService = userService;
        this.userDao = userDao;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (initialized) return;
        initialized = true;

        Role adminRole = userDao.findRoleByName("ROLE_ADMIN");
        if (adminRole == null) {
            adminRole = new Role("ROLE_ADMIN");
            userService.saveRole(adminRole);
        }

        Role userRole = userDao.findRoleByName("ROLE_USER");
        if (userRole == null) {
            userRole = new Role("ROLE_USER");
            userService.saveRole(userRole);
        }

        User admin = new User("Alex", "Yun", 28, "alex@test.com", "100");
        admin.setRoles(Set.of(adminRole));

        User user = new User("John", "Doe", 38, "john@test.com", "100");
        user.setRoles(Set.of(userRole));

        userService.save(admin);
        userService.save(user);
    }
}