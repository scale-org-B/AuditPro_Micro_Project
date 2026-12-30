package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.CreateUserRequest;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
 
import java.util.List;
 
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
 
class AdminControllerTest extends BaseControllerTest {
 
    @MockBean
    private UserService userService;
 
    private User mockAdmin;
    private User mockEmployee;
 
    @BeforeEach
    void setUp() {
        mockAdmin = new User();
        mockAdmin.setId(1L);
        mockAdmin.setUsername("admin");
        mockAdmin.setRole(RoleType.ADMIN);
        mockAdmin.setActive(true);
 
        mockEmployee = new User();
        mockEmployee.setId(2L);
        mockEmployee.setUsername("emp1");
        mockEmployee.setEmail("emp1@test.com");
        mockEmployee.setRole(RoleType.EMPLOYEE);
        mockEmployee.setActive(true);
    }
 
    @Test
    @DisplayName("1. GET /users - admin gets all users")
    @WithMockUser(roles = "ADMIN")
    void getAllUsers_success() throws Exception {
        when(userService.getAllUsers()).thenReturn(List.of(mockAdmin, mockEmployee));
 
        mockMvc.perform(get("/api/admin/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
 
    @Test
    @DisplayName("2. POST /users - creates user with valid data")
    @WithMockUser(username = "admin", roles = "ADMIN")
    void createUser_success() throws Exception {
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("emp1");
        request.setEmail("emp1@test.com");
        request.setRole(RoleType.EMPLOYEE);
 
        when(userService.getByUsername("admin")).thenReturn(mockAdmin);
        when(userService.createUser(any(), any())).thenReturn(mockEmployee);
 
        mockMvc.perform(post("/api/admin/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("emp1"))
                .andExpect(jsonPath("$.role").value("EMPLOYEE"));
    }
 
    @Test
    @DisplayName("3. POST /users - 400 when email invalid")
    @WithMockUser(roles = "ADMIN")
    void createUser_invalidEmail_badRequest() throws Exception {
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("emp1");
        request.setEmail("not-an-email");   // ← @Email fails
        request.setRole(RoleType.EMPLOYEE);
 
        mockMvc.perform(post("/api/admin/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isBadRequest());
    }
 
    @Test
    @DisplayName("4. PATCH /users/{id}/status - deactivates user")
    @WithMockUser(username = "admin", roles = "ADMIN")
    void updateStatus_deactivate() throws Exception {
        mockEmployee.setActive(false);
        when(userService.getByUsername("admin")).thenReturn(mockAdmin);
        when(userService.updateStatus(eq(2L), eq(false), any())).thenReturn(mockEmployee);
 
        mockMvc.perform(patch("/api/admin/users/2/status")
                        .param("active", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(false));
    }
 
    @Test
    @DisplayName("5. GET /users - 403 for non-admin role")
    @WithMockUser(roles = "EMPLOYEE")
    void getAllUsers_forbidden() throws Exception {
        mockMvc.perform(get("/api/admin/users"))
                .andExpect(status().isForbidden());
    }
}
 