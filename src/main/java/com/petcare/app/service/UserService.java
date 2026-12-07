package com.petcare.app.service;

import com.petcare.app.dto.RegisterRequest;
import com.petcare.app.entity.User;
import com.petcare.app.entity.UserRole;

public interface UserService {
    User registerUser(RegisterRequest request, UserRole role);
}

