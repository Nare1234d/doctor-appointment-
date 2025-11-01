package com.practo.controller;

import com.practo.payload.JwtDto;
import com.practo.payload.LoginDto;
import com.practo.payload.UserDto;
import com.practo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register/doctor")
    public ResponseEntity<UserDto> registerDoctor(@RequestBody UserDto dto){
        UserDto registeredDoctor = userService.registerDoctor(dto);
        return new ResponseEntity<>(registeredDoctor, HttpStatus.CREATED);
    }

    @PostMapping("/register/patient")
    public ResponseEntity<UserDto> registerPatient(@RequestBody UserDto dto){
        UserDto registeredPatient = userService.registerPatient(dto);
        return new ResponseEntity<>(registeredPatient, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> verifyLogin(@RequestBody LoginDto dto){
        JwtDto token = userService.verifyLogin(dto);
        if (token!=null){
            return new ResponseEntity<>(token,HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Invalid email/mobile",HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> generateRefreshToken(@RequestBody String refreshToken){
        JwtDto token = userService.generateRefreshToken(refreshToken);
        if (token!=null){
            return new ResponseEntity<>(token,HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Invalid email/mobile",HttpStatus.BAD_REQUEST);
        }
    }

}
