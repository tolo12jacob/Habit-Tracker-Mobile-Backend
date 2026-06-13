package com.jacob.habittracker.controller;


import com.jacob.habittracker.dto.LoginRequest;
import com.jacob.habittracker.dto.LoginResponse;
import com.jacob.habittracker.dto.RegisterRequest;
import com.jacob.habittracker.entity.User;
import com.jacob.habittracker.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }


    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request){
        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){

        return userService.login(request);


    }

}
