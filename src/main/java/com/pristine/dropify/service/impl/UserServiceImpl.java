package com.pristine.dropify.service.impl;

import com.pristine.dropify.dto.request.RegisterRequest;
import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.dto.request.LoginRequest;
import com.pristine.dropify.entity.Car;
import com.pristine.dropify.entity.User;
import com.pristine.dropify.exception.CommonException;
import com.pristine.dropify.repository.UserRepository;
import com.pristine.dropify.service.UserService;
import com.pristine.dropify.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Override
    public CommonResponse<String> login(LoginRequest loginRequest) {
        User user = userRepository.findByFlatNo(loginRequest.getFlatNo());

        if (!user.getPassword().equals(jwtUtil.hashPassword(loginRequest.getPassword()))) {
            throw new RuntimeException("Invalid credentials");
        }

        return new CommonResponse<>(true, "Login Successful", jwtUtil.generateToken(user.getFlatNo()), HttpStatus.OK);
    }

    @Override
    public CommonResponse<User> register(RegisterRequest registerRequest) {
        if (userRepository.findByFlatNo(registerRequest.getFlatNo()) != null) {
            throw new RuntimeException("Mobile already registered");
        }
        User user = new User();
        user.setFlatNo(registerRequest.getFlatNo());
        user.setEmail(registerRequest.getEmail());
        user.setMobileNo(registerRequest.getMobileNo());
        user.setPassword(jwtUtil.hashPassword(registerRequest.getPassword())); // Store encrypted in real apps
        user.setSurname(registerRequest.getSurname());
        user = userRepository.save(user);
        return new CommonResponse<>(true, "Registration successful", user, HttpStatus.CREATED);
    }

    @Override
    public CommonResponse<User> updateUser(RegisterRequest registerRequest) {
        User user = userRepository.findById(Long.valueOf(registerRequest.getUserId())).orElseThrow(() -> {
            return new CommonException("User not found");
        });

        user.setEmail(registerRequest.getEmail());
        user.setMobileNo(registerRequest.getMobileNo());
        user.setPassword(jwtUtil.hashPassword(registerRequest.getPassword())); // Store encrypted in real apps
        user = userRepository.save(user);

        return new CommonResponse<>(true, "User updated successfully", user, HttpStatus.CREATED);
    }

    @Override
    public CommonResponse<User> getUser(Long userId) {
        User user = userRepository.findUser(userId);

        return new CommonResponse<>(true, "Retrieved user successfully", user, HttpStatus.OK);
    }
}
