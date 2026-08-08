package com.pratk.SaS.dto.response;

import com.pratk.SaS.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private Long userId;
    private String userName;
    private String email;
    private boolean enabled;
    private Set<String> roles;
}
