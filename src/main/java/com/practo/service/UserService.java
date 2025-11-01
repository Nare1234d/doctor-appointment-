package com.practo.service;

import com.practo.payload.JwtDto;
import com.practo.payload.LoginDto;
import com.practo.payload.UserDto;

public interface UserService {
    UserDto registerDoctor(UserDto dto);

    UserDto registerPatient(UserDto dto);

    JwtDto verifyLogin(LoginDto dto);

    JwtDto generateRefreshToken(String refreshToken);
}
