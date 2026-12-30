package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.IssueResponse;
import com.example.auditdashboard.dto.IssueStatusUpdateRequest;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.IssueStatus;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.service.IssueService;
import com.example.auditdashboard.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
 
import java.util.List;
 
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
 
class EmployeeControllerTest extends BaseControllerTest {
 
    @MockBean private IssueService issueService;
    @MockBean private UserService  userService;
 
    private User          mockEmployee;
    private IssueResponse mockIssue;
 
    @BeforeEach
    void setUp() {
        mockEmployee = new User();
        mockEmployee.setId(2L);
        mockEmployee.setUsername("emp1");
        mockEmployee.setRole(RoleType.EMPLOYEE);
 
        mockIssue = new IssueResponse(
            1L, "Bug Fix", "Fix login",
            IssueStatus.IN_PROGRESS.name(),
            "Working", "Write tests",
            1L, "Test Project",
            2L, "emp1", 1L, "manager1"
        );
    }
 
    @Test
    @DisplayName("1. GET /issues - employee sees their issues")
    @WithMockUser(username = "emp1", roles = "EMPLOYEE")
    void myIssues_success() throws Exception {
        when(userService.getByUsername("emp1")).thenReturn(mockEmployee);
        when(issueService.myIssues(mockEmployee)).thenReturn(List.of(mockIssue));
 
        mockMvc.perform(get("/api/employee/issues"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Bug Fix"));
    }
 
    @Test
    @DisplayName("2. PATCH /issues/{id}/status - updates to RESOLVED")
    @WithMockUser(username = "emp1", roles = "EMPLOYEE")
    void updateStatus_resolved_success() throws Exception {
        IssueStatusUpdateRequest request = new IssueStatusUpdateRequest();
        request.setStatus(IssueStatus.RESOLVED);
        request.setProgressDetails("Done");
        request.setCurrentTask("Completed");
 
        IssueResponse resolved = new IssueResponse(
            1L, "Bug Fix", "Fix login",
            IssueStatus.RESOLVED.name(),
            "Done", "Completed",
            1L, "Test Project",
            2L, "emp1", 1L, "manager1"
        );
 
        when(userService.getByUsername("emp1")).thenReturn(mockEmployee);
        when(issueService.updateStatus(eq(1L), any(), any())).thenReturn(resolved);
 
        mockMvc.perform(patch("/api/employee/issues/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("RESOLVED"));
    }
 
    @Test
    @DisplayName("3. GET /issues - 403 for manager role")
    @WithMockUser(roles = "MANAGER")
    void myIssues_forbiddenForManager() throws Exception {
        mockMvc.perform(get("/api/employee/issues"))
                .andExpect(status().isForbidden());
    }
 
    @Test
    @DisplayName("4. GET /issues - 401 without authentication")
    void myIssues_unauthorized() throws Exception {
        mockMvc.perform(get("/api/employee/issues"))
                .andExpect(status().isUnauthorized());
    }
 
  
}
 