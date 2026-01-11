package com.taskflow.todoWebApp.service;

import com.taskflow.todoWebApp.dto.LoginDto;
import com.taskflow.todoWebApp.dto.LoginResponseDto;

public interface AuthService {

    LoginResponseDto login(LoginDto loginDto);
}
