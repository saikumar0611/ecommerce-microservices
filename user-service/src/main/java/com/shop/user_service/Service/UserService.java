package com.shop.user_service.Service;

import com.shop.user_service.DTO.UserLoginRequest;
import com.shop.user_service.DTO.UserRegistrationRequest;
import com.shop.user_service.DTO.UserResponse;
import com.shop.user_service.Entity.User;
import com.shop.user_service.Exception.EmailAlreadyExistsException;
import com.shop.user_service.Exception.InvalidCredentialsException;
import com.shop.user_service.Repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private  final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;


    }

    public UserResponse registerUser(UserRegistrationRequest request) {

        String email = request.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email is already registered");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        UserResponse userResponse = new UserResponse();
        userResponse.setId(savedUser.getId());
        userResponse.setName(savedUser.getName());
        userResponse.setEmail(savedUser.getEmail());
        return  userResponse;
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email).orElse(null);
    }

    public Boolean emailExists(String email){
        return userRepository.existsByEmail(email);
    }


    public UserResponse loginUser(@Valid UserLoginRequest request) {

        String email = request.getEmail().trim().toLowerCase();

        User user = userRepository.findByEmail(email).orElseThrow(()->new IllegalArgumentException("Invalid Email id"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {

            throw new InvalidCredentialsException("Invalid email or password");
        }



        return new UserResponse(user.getId(),user.getEmail(),user.getName());
    }
}
