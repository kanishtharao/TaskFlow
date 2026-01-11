package com.taskflow.todoWebApp.service.impl;

import com.taskflow.todoWebApp.dto.LoginDto;
import com.taskflow.todoWebApp.dto.LoginResponseDto;
import com.taskflow.todoWebApp.entity.User;
import com.taskflow.todoWebApp.mapper.UserMapper;
import com.taskflow.todoWebApp.repository.UserRepository;
import com.taskflow.todoWebApp.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public LoginResponseDto login(LoginDto loginDto) {
        User user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(()-> new RuntimeException("Invalid email or password"));

        if(!user.getPassword().equals(loginDto.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        LoginResponseDto response = new LoginResponseDto("Login successful",
                UserMapper.mapToUserDto(user));
        return response;
    }
}
