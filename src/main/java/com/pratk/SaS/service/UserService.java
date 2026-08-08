package com.pratk.SaS.service;

import com.pratk.SaS.dto.request.RegisterUserRequest;
import com.pratk.SaS.dto.response.UserResponse;

public interface UserService {

    UserResponse register(RegisterUserRequest request);

    UserResponse getUserByUserName(String userName);

}
