package com.example.auditdashboard.service.impl;
 
import com.example.auditdashboard.dto.CreateUserRequest;
import com.example.auditdashboard.dto.EmployeeDto;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.exception.BadRequestException;
import com.example.auditdashboard.exception.ResourceNotFoundException;
import com.example.auditdashboard.repository.UserRepository;
import com.example.auditdashboard.service.AuditService;
import com.example.auditdashboard.service.EmailService;
import com.example.auditdashboard.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
 
@Service
public class UserServiceImpl implements UserService {
 
    private final UserRepository  userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditService    auditService;
    private final EmailService    emailService;
 
    public UserServiceImpl(UserRepository userRepository,
                            PasswordEncoder passwordEncoder,
                            AuditService auditService,
                            EmailService emailService) {
        this.userRepository  = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditService    = auditService;
        this.emailService    = emailService;
    }
 
    // Returns flat DTO — no Hibernate proxy crash
    @Override
    public List<EmployeeDto> getEmployeesDto() {
        return userRepository.findByRole(RoleType.EMPLOYEE)
            .stream()
            .map(EmployeeDto::fromEntity)
            .collect(Collectors.toList());
    }
 
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
 
    @Override
    public List<User> getUsersByRole(String role) {
        try {
            RoleType roleType = RoleType.valueOf(role.toUpperCase());
            return userRepository.findByRole(roleType);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid role: " + role);
        }
    }
 
    @Override
    public List<User> getEmployees() {
        return userRepository.findByRole(RoleType.EMPLOYEE);
    }
 
    @Override
    public void deleteUser(Long id, User adminActor) {
        User user = getById(id);
        userRepository.delete(user);
        auditService.log(adminActor, ActionType.DELETE,
            "USER", user.getUsername(), "User deleted");
    }
 
    @Override
    public User createUser(CreateUserRequest request, User adminActor) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
 
        String tempPassword = UUID.randomUUID()
            .toString().substring(0, 8);
 
        User user = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .password(passwordEncoder.encode(tempPassword))
            .role(request.getRole())
            .active(true)
            .firstLogin(true)
            .build();
 
        User saved = userRepository.save(user);
        emailService.sendTemporaryPassword(
            saved.getEmail(), saved.getUsername(), tempPassword);
        auditService.log(adminActor, ActionType.CREATE,
            "USER", saved.getUsername(), "User created");
        return saved;
    }
 
    @Override
    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
            .orElseThrow(() ->
                new ResourceNotFoundException("User not found"));
    }
 
    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("User not found"));
    }
 
    @Override
    public User resetPassword(User user, String newPassword) {
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setFirstLogin(false);
        return userRepository.save(user);
    }
 
    @Override
    public User updateStatus(Long id, boolean active, User adminActor) {
        User user = getById(id);
        user.setActive(active);
        User updated = userRepository.save(user);
        auditService.log(adminActor,
            active ? ActionType.ACTIVATE : ActionType.DEACTIVATE,
            "USER", updated.getUsername(), null);
        return updated;
    }
}
 