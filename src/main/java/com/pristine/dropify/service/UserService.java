package com.pristine.dropify.service;

import com.pristine.dropify.dto.request.RegisterRequest;
import com.pristine.dropify.dto.response.CommonResponse;
import com.pristine.dropify.dto.request.LoginRequest;
import com.pristine.dropify.entity.User;

public interface UserService {

    CommonResponse<String> login(LoginRequest loginRequest);
    CommonResponse<User> register(RegisterRequest registerRequest);
    CommonResponse<User> updateUser(RegisterRequest registerRequest);
    CommonResponse<User> getUser(Long userId);

}
