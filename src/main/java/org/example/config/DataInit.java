package org.example.config;

import org.example.model.User;
import org.example.service.UserService;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

@Component
public class DataInit implements ApplicationListener<ContextRefreshedEvent> {

    private final UserService userService;
    private boolean initialized = false;

    public DataInit(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if (initialized) return;
        initialized = true;

        userService.save(new User("Alex", "Yun", "alex@test.com"));
        userService.save(new User("John", "Doe", "john@test.com"));
    }
}