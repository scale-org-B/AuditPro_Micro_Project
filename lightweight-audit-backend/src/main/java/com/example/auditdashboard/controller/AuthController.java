package com.example.auditdashboard.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.auditdashboard.dto.AuthResponse;
import com.example.auditdashboard.dto.LoginRequest;
import com.example.auditdashboard.dto.ResetPasswordRequest;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.security.JwtService;
import com.example.auditdashboard.service.AuditService;
import com.example.auditdashboard.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtService jwtService;
    private final AuditService auditService;

    
    public AuthController(AuthenticationManager authenticationManager, UserService userService, JwtService jwtService,
			AuditService auditService) {
		super();
		this.authenticationManager = authenticationManager;
		this.userService = userService;
		this.jwtService = jwtService;
		this.auditService = auditService;
	}

	@PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userService.getByUsername(request.getUsername());
        auditService.log(user, ActionType.LOGIN, "AUTH", user.getUsername(), null);

        var principal = org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities("ROLE_" + user.getRole().name())
                .build();

        String token = jwtService.generateToken(principal, user.getRole().name());
        return new AuthResponse(token, user.isFirstLogin(), user.getRole().name());
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String username, @Valid @RequestBody ResetPasswordRequest request) {
        User user = userService.getByUsername(username);
        userService.resetPassword(user, request.getNewPassword());
        auditService.log(user, ActionType.PASSWORD_RESET, "USER", user.getUsername(), null);
        return "Password reset successful";
    }
}
