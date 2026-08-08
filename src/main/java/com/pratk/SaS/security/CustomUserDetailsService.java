package com.pratk.SaS.security;

import com.pratk.SaS.entity.User;
import com.pratk.SaS.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;


    public UserDetails loadUserByUsername(String username){
        User user  = userRepository.findByUserName(username).orElseThrow(()->new UsernameNotFoundException("User Not found"));
        return new CustomUserDetails(user);
    }
}
