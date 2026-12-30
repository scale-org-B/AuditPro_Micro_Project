package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.LoginRequest;
import com.example.auditdashboard.dto.ResetPasswordRequest;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.security.JwtService;
import com.example.auditdashboard.service.AuditService;
import com.example.auditdashboard.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
 
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
 
class AuthControllerTest extends BaseControllerTest {
 
    @MockBean private AuthenticationManager authenticationManager;
    @MockBean private UserService           userService;
    @MockBean private JwtService            jwtService;
    @MockBean private AuditService          auditService;
 
    private User mockUser;
 
    @BeforeEach
    void setUp() {
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("manager1");
        mockUser.setPassword("$2a$10$encoded");
        mockUser.setRole(RoleType.MANAGER);
        mockUser.setFirstLogin(false);
        mockUser.setActive(true);
    }
 
    @Test
    @DisplayName("1. POST /login - success returns JWT token")
    void login_success_returnsToken() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("manager1");
        request.setPassword("pass123");
 
        when(userService.getByUsername("manager1")).thenReturn(mockUser);
        when(jwtService.generateToken(any(), eq("MANAGER"))).thenReturn("mock.jwt.token");
 
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("mock.jwt.token"))
                .andExpect(jsonPath("$.role").value("MANAGER"));
 
        verify(auditService).log(eq(mockUser), eq(ActionType.LOGIN),
                eq("AUTH"), any(), isNull());
    }
 
    @Test
    @DisplayName("2. POST /login - 401 on wrong password")
    void login_wrongPassword_unauthorized() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("manager1");
        request.setPassword("wrongpass");
 
        when(authenticationManager.authenticate(any()))
                .thenThrow(new BadCredentialsException("Bad credentials"));
 
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isUnauthorized());
    }
 
    @Test
    @DisplayName("3. POST /login - 400 when username blank")
    void login_blankUsername_badRequest() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("");            // ← @NotBlank fails
        request.setPassword("pass123");
 
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isBadRequest());
    }
 
    @Test
    @DisplayName("4. POST /reset-password - success")
    void resetPassword_success() throws Exception {
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setNewPassword("NewPass@123");
 
        when(userService.getByUsername("manager1")).thenReturn(mockUser);
 
        mockMvc.perform(post("/api/auth/reset-password")
                        .param("username", "manager1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Password reset successful"));
 
        verify(userService).resetPassword(eq(mockUser), eq("NewPass@123"));
    }
 
    @Test
    @DisplayName("5. POST /login - firstLogin flag returned correctly")
    void login_firstLogin_flagReturned() throws Exception {
        mockUser.setFirstLogin(true);
 
        LoginRequest request = new LoginRequest();
        request.setUsername("manager1");
        request.setPassword("pass123");
 
        when(userService.getByUsername("manager1")).thenReturn(mockUser);
        when(jwtService.generateToken(any(), any())).thenReturn("token");
 
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstLogin").value(true));
    }
}
 