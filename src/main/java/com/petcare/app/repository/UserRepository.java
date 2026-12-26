package com.petcare.app.repository;

import com.petcare.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Αναλαμβάνει την επικοινωνία με τη βάση δεδομένων
public interface UserRepository extends JpaRepository<User, Long> { // Long για το userId

    Optional<User> findByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email); // optional γιατί μπορεί να μην υπάρχει ο χρήστης
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}