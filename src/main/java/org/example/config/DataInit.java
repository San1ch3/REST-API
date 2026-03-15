package org.example.config;

import org.example.model.Role;
import org.example.model.User;
import org.example.service.UserService;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInit implements ApplicationListener<ContextRefreshedEvent> {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private boolean initialized = false;

    public DataInit(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {

        if (initialized) return;
        initialized = true;

        Role adminRole = new Role("ROLE_ADMIN");
        Role userRole = new Role("ROLE_USER");

        User admin = new User("Alex", "Yun", 28, "alex@test.com", passwordEncoder.encode("100"));
        admin.setRoles(Set.of(adminRole));

        User user = new User("John", "Doe", 38, "john@test.com", passwordEncoder.encode("100"));
        user.setRoles(Set.of(userRole));

        userService.save(admin);
        userService.save(user);
    }
}