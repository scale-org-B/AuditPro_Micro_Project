package com.example.auditdashboard.dto;
 
import com.example.auditdashboard.entity.Issue;
 
public class IssueResponse {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String progressDetails;
    private String currentTask;
    private Long projectId;
    private String projectName;
    private Long employeeId;
    private String employeeUsername;
    private Long createdById;
    private String createdByUsername;
 
    public IssueResponse() {}
 
    public IssueResponse(Long id, String title, String description, String status, String progressDetails, String currentTask, Long projectId, String projectName, Long employeeId, String employeeUsername, Long createdById, String createdByUsername) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.progressDetails = progressDetails;
        this.currentTask = currentTask;
        this.projectId = projectId;
        this.projectName = projectName;
        this.employeeId = employeeId;
        this.employeeUsername = employeeUsername;
        this.createdById = createdById;
        this.createdByUsername = createdByUsername;
    }
 
    public static IssueResponse fromEntity(Issue issue) {
        return new IssueResponse(
                issue.getId(),
                issue.getTitle(),
                issue.getDescription(),
                issue.getStatus() != null ? issue.getStatus().name() : null,
                issue.getProgressDetails(),
                issue.getCurrentTask(),
                issue.getProject() != null ? issue.getProject().getId() : null,
                issue.getProject() != null ? issue.getProject().getName() : null,
                issue.getAssignedEmployee() != null ? issue.getAssignedEmployee().getId() : null,
                issue.getAssignedEmployee() != null ? issue.getAssignedEmployee().getUsername() : null,
                issue.getCreatedBy() != null ? issue.getCreatedBy().getId() : null,
                issue.getCreatedBy() != null ? issue.getCreatedBy().getUsername() : null
        );
    }
 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getProgressDetails() { return progressDetails; }
    public void setProgressDetails(String progressDetails) { this.progressDetails = progressDetails; }
    public String getCurrentTask() { return currentTask; }
    public void setCurrentTask(String currentTask) { this.currentTask = currentTask; }
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public String getEmployeeUsername() { return employeeUsername; }
    public void setEmployeeUsername(String employeeUsername) { this.employeeUsername = employeeUsername; }
    public Long getCreatedById() { return createdById; }
    public void setCreatedById(Long createdById) { this.createdById = createdById; }
    public String getCreatedByUsername() { return createdByUsername; }
    public void setCreatedByUsername(String createdByUsername) { this.createdByUsername = createdByUsername; }
}