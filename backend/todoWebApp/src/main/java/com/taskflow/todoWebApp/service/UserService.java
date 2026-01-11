package com.taskflow.todoWebApp.service;

import com.taskflow.todoWebApp.dto.UserDto;
import com.taskflow.todoWebApp.entity.User;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto getUserById(Long userId);

    List<UserDto> getAllUsers();

    UserDto updateUser(Long userId, UserDto userDto);

    void deleteUser(Long userId);
}
