package com.example.auditdashboard.dto;

import com.example.auditdashboard.enums.IssueStatus;

import jakarta.validation.constraints.NotNull;

public class IssueStatusUpdateRequest {
    @NotNull(message = "Status is required")
    private IssueStatus status;

    private String progressDetails;

    private String currentTask;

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
