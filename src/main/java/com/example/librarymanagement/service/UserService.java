package com.example.librarymanagement.service;

import com.example.librarymanagement.dto.AuthRequest;
import com.example.librarymanagement.entity.User;

import java.util.Collection;
import java.util.Optional;

public interface UserService extends BaseService<User, Long> {
    String loginAndGenerateToken(AuthRequest authRequest);
    Optional<User> findByUsername(String username);
}
