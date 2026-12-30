package com.example.auditdashboard.service.impl;
 
import com.example.auditdashboard.dto.IssueRequest;
import com.example.auditdashboard.dto.IssueResponse;
import com.example.auditdashboard.dto.IssueStatusUpdateRequest;
import com.example.auditdashboard.entity.Issue;
import com.example.auditdashboard.entity.Project;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.enums.IssueStatus;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.exception.BadRequestException;
import com.example.auditdashboard.exception.ResourceNotFoundException;
import com.example.auditdashboard.repository.IssueRepository;
import com.example.auditdashboard.repository.UserRepository;
import com.example.auditdashboard.service.AuditService;
import com.example.auditdashboard.service.IssueService;
import com.example.auditdashboard.service.ProjectService;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.stream.Collectors;
 
@Service
public class IssueServiceImpl implements IssueService {
 
    private final IssueRepository issueRepository;
    private final UserRepository  userRepository;
    private final ProjectService  projectService;
    private final AuditService    auditService;
 
    public IssueServiceImpl(IssueRepository issueRepository,
                             UserRepository userRepository,
                             ProjectService projectService,
                             AuditService auditService) {
        this.issueRepository = issueRepository;
        this.userRepository  = userRepository;
        this.projectService  = projectService;
        this.auditService    = auditService;
    }
 
    // Central mapping method
    private IssueResponse toResponse(Issue issue) {
        return IssueResponse.fromEntity(issue);
    }
 
    @Override
    public List<IssueResponse> getAllIssuesByManager(User manager) {
        return issueRepository.findByCreatedBy(manager)
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }
 
    @Override
    public List<IssueResponse> myIssues(User employee) {
        return issueRepository.findByAssignedEmployee(employee)
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }
 
    @Override
    public IssueResponse create(IssueRequest request, User manager) {
        Project project = projectService.getById(request.getProjectId());
 
        if (!project.getManager().getId().equals(manager.getId())) {
            throw new BadRequestException("Project does not belong to this manager");
        }
 
        User employee = null;
        if (request.getEmployeeId() != null) {
            employee = userRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
 
            if (employee.getRole() != RoleType.EMPLOYEE) {
                throw new BadRequestException("Assigned user must be an employee");
            }
            if (employee.getManager() != null &&
                !employee.getManager().getId().equals(manager.getId())) {
                throw new BadRequestException("Employee assigned to another manager");
            }
            employee.setManager(manager);
            userRepository.save(employee);
        }
 
        Issue issue = Issue.builder()
            .title(request.getTitle())
            .description(request.getDescription())
            .status(request.getStatus() != null
                ? request.getStatus() : IssueStatus.OPEN)
            .progressDetails(request.getProgressDetails())
            .currentTask(request.getCurrentTask())
            .project(project)
            .assignedEmployee(employee)
            .createdBy(manager)
            .build();
 
        Issue saved = issueRepository.save(issue);
        auditService.log(manager,
            employee != null ? ActionType.ASSIGN : ActionType.CREATE,
            "ISSUE", saved.getTitle(),
            employee != null ? "employee=" + employee.getUsername() : null);
 
        return toResponse(saved);
    }
 
    @Override
    public IssueResponse update(Long id, IssueRequest request, User manager) {
        Issue issue = issueRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));
 
        if (!issue.getCreatedBy().getId().equals(manager.getId())) {
            throw new BadRequestException("Issue does not belong to this manager");
        }
 
        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setCurrentTask(request.getCurrentTask());
        issue.setProgressDetails(request.getProgressDetails());
 
        if (request.getStatus() != null) {
            issue.setStatus(request.getStatus());
        }
 
        if (request.getEmployeeId() != null) {
            User employee = userRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
 
            if (employee.getRole() != RoleType.EMPLOYEE) {
                throw new BadRequestException("Assigned user must be an employee");
            }
            if (employee.getManager() != null &&
                !employee.getManager().getId().equals(manager.getId())) {
                throw new BadRequestException("Employee assigned to another manager");
            }
            employee.setManager(manager);
            userRepository.save(employee);
            issue.setAssignedEmployee(employee);
        }
 
        Issue updated = issueRepository.save(issue);
        auditService.log(manager, ActionType.UPDATE,
            "ISSUE", updated.getTitle(), null);
        return toResponse(updated);
    }
 
    @Override
    public IssueResponse assignEmployee(Long issueId, Long employeeId, User manager) {
        Issue issue = issueRepository.findById(issueId)
            .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));
 
        User employee = userRepository.findById(employeeId)
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
 
        if (employee.getRole() != RoleType.EMPLOYEE) {
            throw new BadRequestException("Assigned user must be an employee");
        }
 
        employee.setManager(manager);
        userRepository.save(employee);
        issue.setAssignedEmployee(employee);
 
        Issue updated = issueRepository.save(issue);
        auditService.log(manager, ActionType.ASSIGN, "ISSUE",
            updated.getTitle(), "Assigned to " + employee.getUsername());
        return toResponse(updated);
    }
 
    @Override
    public void deleteIssue(Long id, User manager) {
        Issue issue = issueRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));
 
        if (!issue.getCreatedBy().getId().equals(manager.getId())) {
            throw new BadRequestException("Issue does not belong to this manager");
        }
        issueRepository.delete(issue);
        auditService.log(manager, ActionType.DELETE,
            "ISSUE", issue.getTitle(), "Issue deleted");
    }
 
    @Override
    public IssueResponse updateStatus(Long id,
                                       IssueStatusUpdateRequest request,
                                       User employee) {
        Issue issue = issueRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));
 
        if (issue.getAssignedEmployee() == null ||
            !issue.getAssignedEmployee().getId().equals(employee.getId())) {
            throw new BadRequestException("Issue not assigned to this employee");
        }
 
        issue.setStatus(request.getStatus());
        issue.setProgressDetails(request.getProgressDetails());
        issue.setCurrentTask(request.getCurrentTask());
 
        Issue updated = issueRepository.save(issue);
        auditService.log(employee, ActionType.STATUS_UPDATE, "ISSUE",
            updated.getTitle(), "status=" + updated.getStatus());
        return toResponse(updated);
    }
}
 