package com.pratk.SaS.config;

import com.pratk.SaS.entity.Role;
import com.pratk.SaS.entity.User;
import com.pratk.SaS.repository.RoleRepository;
import com.pratk.SaS.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    public void run(@NonNull ApplicationArguments args) {
        if (userRepository.findByUserName("admin").isEmpty()) {
            User admin = new User();
            admin.setUserName("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@gmail.com");
            Role role = roleRepository.findByRoleName("ADMIN").orElseThrow(()-> new RuntimeException("Role not found"));
            admin.setRoles(Set.of(role));
            admin.setEnabled(true);
            userRepository.save(admin);
        }
    }
}