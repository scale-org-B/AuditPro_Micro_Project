package com.example.auditdashboard.dto;

import com.example.auditdashboard.enums.IssueStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class IssueRequest {
    @NotBlank(message = "Issue title is required")
    private String title;

    private String description;

    @NotNull(message = "Project id is required")
    private Long projectId;

    private Long employeeId;

    private IssueStatus status;

    private String progressDetails;

    private String currentTask;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public IssueStatus getStatus() {
		return status;
	}

	public void setStatus(IssueStatus status) {
		this.status = status;
	}

	public String getProgressDetails() {
		return progressDetails;
	}

	public void setProgressDetails(String progressDetails) {
		this.progressDetails = progressDetails;
	}

	public String getCurrentTask() {
		return currentTask;
	}

	public void setCurrentTask(String currentTask) {
		this.currentTask = currentTask;
	}
    
    
}
