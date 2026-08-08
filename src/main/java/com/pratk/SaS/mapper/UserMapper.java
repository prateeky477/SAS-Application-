package com.pratk.SaS.mapper;

import com.pratk.SaS.dto.request.RegisterUserRequest;
import com.pratk.SaS.dto.response.UserResponse;
import com.pratk.SaS.entity.User;

import java.util.Set;

public class UserMapper {

    public static User toEntity(RegisterUserRequest request){
        User user = new User();
        user.setUserName(request.getUserName());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());

        return user;
    }

    public static UserResponse toResponse(User user){
        UserResponse response = new UserResponse();

        response.setUserName(user.getUserName());
        response.setEmail(user.getEmail());
        response.setEnabled(user.getEnabled());

        return response;
    }
}
