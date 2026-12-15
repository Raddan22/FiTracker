package com.fitracker.config;

import com.fitracker.entity.Role;
import com.fitracker.entity.User;
import com.fitracker.repository.UserRepository;
import com.fitracker.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final UserService userService;

    public AdminInitializer(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @Override
    public void run(String... args) {
        String adminEmail = "adminfitracker@gmail.com";

        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = User.builder()
                    .email(adminEmail)
                    .password("Aquan152673$*")
                    .firstName("Admin")
                    .role(Role.ADMIN)
                    .build();

            userService.createUser(admin);

            System.out.println("ADMIN CREATED");
            System.out.println("Email: " + adminEmail);
        }
    }
}