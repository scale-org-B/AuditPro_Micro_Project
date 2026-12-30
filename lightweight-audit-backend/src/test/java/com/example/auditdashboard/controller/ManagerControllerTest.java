package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.*;
import com.example.auditdashboard.entity.Project;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.IssueStatus;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.service.IssueService;
import com.example.auditdashboard.service.ProjectService;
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
 
class ManagerControllerTest extends BaseControllerTest {
 
    @MockBean private ProjectService projectService;
    @MockBean private IssueService   issueService;
    @MockBean private UserService    userService;
 
    private User          mockManager;
    private Project       mockProject;
    private IssueResponse mockIssue;
 
    @BeforeEach
    void setUp() {
        mockManager = new User();
        mockManager.setId(1L);
        mockManager.setUsername("manager1");
        mockManager.setRole(RoleType.MANAGER);
 
        mockProject = new Project();
        mockProject.setId(1L);
        mockProject.setName("Test Project");
 
        mockIssue = new IssueResponse(
            1L, "Bug Fix", "Desc",
            IssueStatus.OPEN.name(), "", "Task",
            1L, "Test Project",
            null, null, 1L, "manager1"
        );
    }
 
    @Test
    @DisplayName("1. GET /projects - returns manager's projects")
    @WithMockUser(username = "manager1", roles = "MANAGER")
    void getProjects_success() throws Exception {
        when(userService.getByUsername("manager1")).thenReturn(mockManager);
        when(projectService.myProjects(mockManager)).thenReturn(List.of(mockProject));
 
        mockMvc.perform(get("/api/manager/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Test Project"));
    }
 
    @Test
    @DisplayName("2. POST /issues - creates issue successfully")
    @WithMockUser(username = "manager1", roles = "MANAGER")
    void createIssue_success() throws Exception {
        IssueRequest request = new IssueRequest();
        request.setTitle("Bug Fix");
        request.setProjectId(1L);
        request.setStatus(IssueStatus.OPEN);
 
        when(userService.getByUsername("manager1")).thenReturn(mockManager);
        when(issueService.create(any(), any())).thenReturn(mockIssue);
 
        mockMvc.perform(post("/api/manager/issues")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Bug Fix"))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }
 
    @Test
    @DisplayName("3. POST /issues - 400 when title blank")
    @WithMockUser(roles = "MANAGER")
    void createIssue_blankTitle_badRequest() throws Exception {
        IssueRequest request = new IssueRequest();
        request.setTitle("");               // ← @NotBlank fails
        request.setProjectId(1L);
 
        mockMvc.perform(post("/api/manager/issues")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(request)))
                .andExpect(status().isBadRequest());
    }
 
    @Test
    @DisplayName("4. DELETE /issues/{id} - deletes issue")
    @WithMockUser(username = "manager1", roles = "MANAGER")
    void deleteIssue_success() throws Exception {
        when(userService.getByUsername("manager1")).thenReturn(mockManager);
 
        mockMvc.perform(delete("/api/manager/issues/1"))
                .andExpect(status().isNoContent());
    }
 
    @Test
    @DisplayName("5. GET /issues - 403 for non-manager")
    @WithMockUser(roles = "EMPLOYEE")
    void getIssues_forbidden() throws Exception {
        mockMvc.perform(get("/api/manager/issues"))
                .andExpect(status().isForbidden());
    }
}
 