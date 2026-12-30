package com.example.auditdashboard.service;

import com.example.auditdashboard.dto.IssueRequest;
import com.example.auditdashboard.dto.IssueResponse;
import com.example.auditdashboard.dto.IssueStatusUpdateRequest;
import com.example.auditdashboard.entity.User;

import java.util.List;

public interface IssueService {
	IssueResponse create(IssueRequest request, User manager);

	IssueResponse update(Long id, IssueRequest request, User manager);

	IssueResponse updateStatus(Long id, IssueStatusUpdateRequest request, User employee);

	IssueResponse assignEmployee(Long issueId, Long employeeId, User manager);

	void deleteIssue(Long id, User manager);

	List<IssueResponse> myIssues(User employee);

	List<IssueResponse> getAllIssuesByManager(User manager);
}