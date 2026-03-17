package com.ravemaster.socialmediabackend.services;

import com.ravemaster.socialmediabackend.domain.dto.UserDto;
import com.ravemaster.socialmediabackend.domain.entity.User;
import com.ravemaster.socialmediabackend.domain.request.RegisterRequest;
import com.ravemaster.socialmediabackend.domain.request.UpdateUserRequest;

import java.util.List;
import java.util.UUID;

public interface UserService{
    User createUser(RegisterRequest registerRequest);
    User getUserById(UUID id);
    User getUserByEmail(String email);
    User getUserByName(String name);
    User updateUser(UUID id, UpdateUserRequest user);
    void deleteUser(UUID id);
    List<UserDto> getAllUsers();
}
