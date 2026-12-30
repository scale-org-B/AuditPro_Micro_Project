package com.example.auditdashboard.service;

import com.example.auditdashboard.dto.ProjectRequest;
import com.example.auditdashboard.entity.Project;
import com.example.auditdashboard.entity.User;

import java.util.List;

public interface ProjectService {
	Project create(ProjectRequest request, User manager);

	Project update(Long id, ProjectRequest request, User manager); // ✅

	void delete(Long id, User manager); // ✅

	Project getById(Long id);

	List<Project> myProjects(User manager);
}