package com.petcare.app.config;

import com.petcare.app.entity.User;
import com.petcare.app.entity.UserRole;
import com.petcare.app.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        createUserIfMissing("Maria", "Papadopoulou", "owner@petcare.test",
                "6900000001", "mariapap", "demo12345", UserRole.OWNER);
        createUserIfMissing("Nikos", "Georgiou", "vet@petcare.test",
                "6900000002", "nikos1", "demo12345", UserRole.VET);
    }

    private void createUserIfMissing(String firstName, String lastName, String email,
                                     String phoneNumber, String username, String rawPassword, UserRole role) {
        if (userRepository.existsByEmail(email)) {
            return; //υπάρχει ήδη, δεν το ξαναδημιουργούμε
        }
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        userRepository.save(user);
    }
}
