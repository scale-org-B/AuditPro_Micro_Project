package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.IssueResponse;
import com.example.auditdashboard.dto.IssueStatusUpdateRequest;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.service.IssueService;
import com.example.auditdashboard.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/employee")
@PreAuthorize("hasRole('EMPLOYEE')")
public class EmployeeController {
 
    private final IssueService issueService;
    private final UserService  userService;
 
    public EmployeeController(IssueService issueService,
                               UserService userService) {
        this.issueService = issueService;
        this.userService  = userService;
    }
 
    @GetMapping("/issues")
    public List<IssueResponse> myIssues(Authentication authentication) {
        User employee = userService.getByUsername(authentication.getName());
        return issueService.myIssues(employee);
    }
 
    @PatchMapping("/issues/{id}/status")
    public IssueResponse updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody IssueStatusUpdateRequest request,
            Authentication authentication) {
        User employee = userService.getByUsername(authentication.getName());
        return issueService.updateStatus(id, request, employee);
    }
}
 