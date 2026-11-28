package com.example.librarymanagement.config;

import com.example.librarymanagement.entity.Role;
import com.example.librarymanagement.entity.User;
import com.example.librarymanagement.repository.UserRepository;
import com.example.librarymanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminCreator implements CommandLineRunner {
    private final UserService userService;
    @Override
    public void run(String... args) throws Exception {
        if (userService.findByUsername("admin").isEmpty()){
            User admin = User.builder()
                    .username("admin")
                    .password("admin")
                    .role(Role.ROLE_ADMIN)
                    .build();
            userService.save(admin);
        }
    }
}
