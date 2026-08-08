package com.pratk.SaS.service.impl;

import com.pratk.SaS.dto.request.RegisterUserRequest;
import com.pratk.SaS.dto.response.UserResponse;
import com.pratk.SaS.entity.Role;
import com.pratk.SaS.entity.User;
import com.pratk.SaS.exception.UserAlreadyExistsException;
import com.pratk.SaS.mapper.UserMapper;
import com.pratk.SaS.repository.RoleRepository;
import com.pratk.SaS.repository.UserRepository;
import com.pratk.SaS.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository ;
    private final RoleRepository roleRepository ;
    private final PasswordEncoder passwordEncoder;
    @Override
    public UserResponse register(RegisterUserRequest request){

        if (userRepository.existsByUserName(request.getUserName())){
            throw new UserAlreadyExistsException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByRoleName("USER").orElseThrow(()-> new RuntimeException("Role not found"));

        User user = UserMapper.toEntity(request);
        user.setEnabled(true);
        user.setRoles(Set.of(role));
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);

    }

    @Override
    public UserResponse getUserByUserName(String userName) {

        User user = userRepository.findByUserName(userName).orElseThrow(()-> new RuntimeException("Username is not present"));

        return UserMapper.toResponse(user);
    }

}
