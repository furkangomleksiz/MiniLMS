package com.example.lms.common;

import com.example.lms.users.Role;
import com.example.lms.users.UserEntity;
import com.example.lms.users.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CurrentUser {

    private final UserRepository userRepository;

    public UserEntity get() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException("No authenticated user found");
        }
        
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }

    public UUID getId() {
        return get().getId();
    }

    public String getEmail() {
        return get().getEmail();
    }

    public Role getRole() {
        return get().getRole();
    }

    public boolean hasRole(Role role) {
        return get().getRole() == role;
    }

    public boolean isInstructor() {
        return hasRole(Role.INSTRUCTOR);
    }

    public boolean isStudent() {
        return hasRole(Role.STUDENT);
    }

    public boolean isAdmin() {
        return hasRole(Role.ADMIN);
    }
}


