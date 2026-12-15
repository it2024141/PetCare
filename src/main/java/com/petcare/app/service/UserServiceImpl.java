package com.petcare.app.service;

import com.petcare.app.dto.RegisterRequest;
import com.petcare.app.entity.User;
import com.petcare.app.entity.UserRole;
import com.petcare.app.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(RegisterRequest request, UserRole role) {

        // Check if the email already exists
        String email = request.getEmail().trim().toLowerCase();

        // Check if the username already exists
        String username = request.getUsername().trim().toLowerCase();

        if (userRepository.existsByEmail(email) || userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Email/Username is already registered");
        }

        // Check if passwords match
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        // Create a new User
        User user = new User();

        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(email);
        user.setPhoneNumber(request.getPhoneNumber().trim());
        user.setUsername(username);

        // Encrypt the password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Set the user's role
        user.setRole(role);

        // Save the user in the database
        return userRepository.save(user);
    }
}
