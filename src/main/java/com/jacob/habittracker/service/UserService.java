package com.jacob.habittracker.service;


import com.jacob.habittracker.dto.LoginRequest;
import com.jacob.habittracker.dto.LoginResponse;
import com.jacob.habittracker.dto.RegisterRequest;
import com.jacob.habittracker.entity.User;
import com.jacob.habittracker.repository.UserRepository;
import com.jacob.habittracker.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public User register(RegisterRequest request){

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User user = new User(request.getName(),request.getEmail()
                ,passwordEncoder.encode(request.getPassword()));

        return userRepository.save(user);

    }


    public LoginResponse login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if(!passwordEncoder.matches(
                request.getPassword(),user.getPassword()
        )){
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse("Login successful", token, user.getEmail());
    }


}
