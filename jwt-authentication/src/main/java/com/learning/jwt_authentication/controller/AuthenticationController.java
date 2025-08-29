package com.learning.jwt_authentication.controller;

import com.learning.jwt_authentication.config.JwtUtil;
import com.learning.jwt_authentication.entity.User;
import com.learning.jwt_authentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) throws Exception {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new Exception("Invalid credentials", e);
        }

        User dbUser = userRepository.findById(user.getUserName())
                .orElseThrow(() -> new Exception("User not found"));

        // Fetch roles from user entity
        List<String> roles = dbUser.getRole().stream()
                .map(role -> role.getRoleName()) // Assuming roleName is stored as "ROLE_Admin", "ROLE_User", etc.
                .collect(Collectors.toList());

        String token = jwtUtil.generateToken(user.getUserName(), roles);

        // Return the token in JSON format
        return Map.of("token", token);
    }
}
