package com.petcare.app.entity;

import jakarta.persistence.*;

@Entity // λέει στο Spring/JPA ότι αυτή η κλάση αντιστοιχεί σε πίνακα της βάσης
@Table(name = "users") // ορίζει το όνομα του πίνακα

// Αναπαριστά τον χρήστη που θα αποθηκευτεί στη βάση δεδομένων
public class User {

    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // αφήνει τη MySQL να δημιουργεί αυτόματα το ID
    @Column(name = "userId")
    private Long userId;

    @Column(name = "firstName", nullable = false, length = 50)
    private String firstName;

    @Column(name = "lastName", nullable = false, length = 50)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "phoneNumber", nullable = false, length = 20)
    private String phoneNumber;

    @Column (name = "username", nullable = false, unique = true, length = 30)
    private String username;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Enumerated(EnumType.STRING) // αποθηκεύει το OWNER ή VET ως κείμενο στη MySQL
    @Column(name = "role", nullable = false, length = 10)
    private UserRole role;

    // Default constructor required by JPA
    public User() {
    }

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}