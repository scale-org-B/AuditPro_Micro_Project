package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.EmployeeDto;
import com.example.auditdashboard.dto.IssueRequest;
import com.example.auditdashboard.dto.IssueResponse;
import com.example.auditdashboard.dto.ProjectRequest;
import com.example.auditdashboard.entity.Project;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.service.IssueService;
import com.example.auditdashboard.service.ProjectService;
import com.example.auditdashboard.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/manager")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {
 
    private final ProjectService projectService;
    private final IssueService   issueService;
    private final UserService    userService;
 
    public ManagerController(ProjectService projectService,
                              IssueService issueService,
                              UserService userService) {
        this.projectService = projectService;
        this.issueService   = issueService;
        this.userService    = userService;
    }
 
    // PROJECTS 
 
    @GetMapping("/projects")
    public List<Project> myProjects(Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return projectService.myProjects(manager);
    }
 
    @PostMapping("/projects")
    public Project createProject(
            @Valid @RequestBody ProjectRequest request,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return projectService.create(request, manager);
    }
 
    @PutMapping("/projects/{id}")
    public Project updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectRequest request,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return projectService.update(id, request, manager);
    }
 
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long id,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        projectService.delete(id, manager);
        return ResponseEntity.noContent().build();
    }
 
    // ISSUES 
 
    @GetMapping("/issues")
    public List<IssueResponse> getAllIssues(Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return issueService.getAllIssuesByManager(manager);
    }
 
    @PostMapping("/issues")
    public IssueResponse createIssue(
            @Valid @RequestBody IssueRequest request,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return issueService.create(request, manager);
    }
 
    @PutMapping("/issues/{id}")
    public IssueResponse updateIssue(
            @PathVariable Long id,
            @Valid @RequestBody IssueRequest request,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return issueService.update(id, request, manager);
    }
 
    @DeleteMapping("/issues/{id}")
    public ResponseEntity<Void> deleteIssue(
            @PathVariable Long id,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        issueService.deleteIssue(id, manager);
        return ResponseEntity.noContent().build();
    }
 
    @PatchMapping("/issues/{id}/assign")
    public IssueResponse assignEmployee(
            @PathVariable Long id,
            @RequestParam Long employeeId,
            Authentication authentication) {
        User manager = userService.getByUsername(authentication.getName());
        return issueService.assignEmployee(id, employeeId, manager);
    }
 
    // EMPLOYEES 
 
   
    @GetMapping("/employees")
    public List<EmployeeDto> getEmployees() {
        return userService.getEmployeesDto();
    }
}
 