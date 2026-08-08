package com.pratk.SaS.repository;

import com.pratk.SaS.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    @EntityGraph(attributePaths = {"roles", "roles.permissions"})
    Optional<User> findByUserName (String username);

    Optional<User> findByEmail( String email);

    boolean existsByUserName(String username);

    boolean existsByEmail(String email);

}
