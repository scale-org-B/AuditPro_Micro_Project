package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.CreateUserRequest;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
 
    private final UserService userService;
 
    public AdminController(UserService userService) {
        this.userService = userService;
    }
 
    // GET all users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
 
    //  POST create user
    @PostMapping("/users")
    public User createUser(
            @Valid @RequestBody CreateUserRequest request,
            Authentication authentication) {
        User admin = userService.getByUsername(authentication.getName());
        return userService.createUser(request, admin);
    }
 
    // PATCH toggle status
    @PatchMapping("/users/{id}/status")
    public User updateStatus(
            @PathVariable Long id,
            @RequestParam boolean active,
            Authentication authentication) {
        User admin = userService.getByUsername(authentication.getName());
        return userService.updateStatus(id, active, admin);
    }
 
    //  DELETE user
    @DeleteMapping("/users/{id}")
    public void deleteUser(
            @PathVariable Long id,
            Authentication authentication) {
        User admin = userService.getByUsername(authentication.getName());
        userService.deleteUser(id, admin);
    }
 
    // GET users by role
    @GetMapping("/roles")
    public List<User> getUsersByRole(
            @RequestParam(required = false) String role) {
        if (role != null) {
            return userService.getUsersByRole(role);
        }
        return userService.getAllUsers();
    }
}
 