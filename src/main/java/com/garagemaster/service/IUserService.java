package com.garagemaster.service;

import java.io.UnsupportedEncodingException;
import java.util.List;

import com.garagemaster.dto.LoginRequest;
import com.garagemaster.dto.LoginResponse;
import com.garagemaster.dto.UserDto;
import com.garagemaster.entity.Role;
import com.garagemaster.entity.User;  // ✅ NEW IMPORT
import com.garagemaster.exception.AccountInActiveException;

import jakarta.mail.MessagingException;

public interface IUserService {
    Boolean register(UserDto user) throws MessagingException, UnsupportedEncodingException;
    
    List<UserDto> getAllUsers();
    
    LoginResponse login(LoginRequest loginRequest) throws AccountInActiveException;
    
    List<Role> getAllRoles();
    
    boolean deleteUserById(Long userId);
    
    // ✅ NEW METHODS FOR FORGOT PASSWORD
    User findByEmail(String email);  // Find user by email
    
    void save(User user);            // Save user with reset token
    
    void sendPasswordResetEmail(String email, String token) throws MessagingException, UnsupportedEncodingException;  // Send reset email
}
