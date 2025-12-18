package com.pdv.api.controller;

import com.pdv.api.config.TokenConfig;
import com.pdv.api.dto.request.LoginRequest;
import com.pdv.api.dto.request.ResgisteUserRequest;
import com.pdv.api.dto.response.LoginResponse;
import com.pdv.api.dto.response.RegisterUserResponse;
import com.pdv.api.model.Role;
import com.pdv.api.model.User;
import com.pdv.api.repository.RoleRepository;
import com.pdv.api.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenConfig tokenConfig;
    private final RoleRepository roleRepository;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, TokenConfig tokenConfig, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenConfig = tokenConfig;
        this.roleRepository = roleRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        UsernamePasswordAuthenticationToken useAndPass = new UsernamePasswordAuthenticationToken(request.email(),
                request.password());
        Authentication authentication = authenticationManager.authenticate(useAndPass);

        User user = (User) authentication.getPrincipal();
        String token = tokenConfig.generateToken(user);

        return ResponseEntity.ok(new LoginResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> register(
            @Valid @RequestBody ResgisteUserRequest request) {
        List<Role> userRoles = roleRepository.findByNameIn(request.roles());
        User newUser = new User();
        newUser.setName(request.name());
        newUser.setPassword(passwordEncoder.encode(request.password()));
        newUser.setEmail(request.email());
        newUser.setRoles(userRoles);
        userRepository.save(newUser);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RegisterUserResponse(newUser.getName(), newUser.getEmail()));
    }
}
