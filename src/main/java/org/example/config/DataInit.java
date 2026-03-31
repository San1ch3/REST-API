package org.example.config;

import org.example.model.Role;
import org.example.model.User;
import org.example.repository.RoleRepository;
import org.example.repository.UserRepository;
import org.example.service.UserService;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInit implements ApplicationListener<ContextRefreshedEvent> {

    private final UserService userService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private boolean initialized = false;

    public DataInit(UserService userService,
                    UserRepository userRepository,
                    RoleRepository roleRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (initialized) return;
        initialized = true;

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

        if (userRepository.findByEmail("alex@test.com").isEmpty()) {
            User admin = new User("Alex", "Yun", 25, "alex@test.com", "100");
            admin.setRoles(Set.of(adminRole));
            userService.save(admin);
        }

        if (userRepository.findByEmail("john@test.com").isEmpty()) {
            User user = new User("John", "Doe", 38, "john@test.com", "100");
            user.setRoles(Set.of(userRole));
            userService.save(user);
        }
    }
}