package com.petcare.app.service;

import com.petcare.app.dto.RegisterRequest;
import com.petcare.app.entity.User;
import com.petcare.app.entity.UserRole;
import com.petcare.app.repository.UserRepository;

import java.util.Locale;
import java.util.UUID;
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

        // Ίδια μορφή email στην εγγραφή και στη σύνδεση.
        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered");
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
        // Η υπάρχουσα βάση απαιτεί μοναδικό username έως 30 χαρακτήρες.
        // Δημιουργείται εσωτερικά και δεν χρησιμοποιείται στο login.
        user.setUsername(UUID.randomUUID().toString().replace("-", "").substring(0, 30));

        // Αποθήκευση του BCrypt hash του κωδικού
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Set the user's role
        user.setRole(role);

        // Save the user in the database
        return userRepository.save(user);
    }
}