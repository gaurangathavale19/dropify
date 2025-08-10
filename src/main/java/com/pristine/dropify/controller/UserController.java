package com.pristine.dropify.controller;

import com.pristine.dropify.dto.request.RegisterRequest;
import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.dto.request.LoginRequest;
import com.pristine.dropify.entity.Car;
import com.pristine.dropify.entity.User;
import com.pristine.dropify.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<CommonResponse<String>> login(@RequestBody LoginRequest loginRequest){
        CommonResponse<String> response = userService.login(loginRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<CommonResponse<User>> register(@RequestBody RegisterRequest registerRequest){
        CommonResponse<User> response = userService.register(registerRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/update")
    public ResponseEntity<CommonResponse<User>> updateUser(@RequestBody RegisterRequest registerRequest){
        CommonResponse<User> response = userService.updateUser(registerRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getUser")
    public ResponseEntity<CommonResponse<User>> getUser(@RequestParam("userId") Long userId){
        CommonResponse<User> response = userService.getUser(userId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
