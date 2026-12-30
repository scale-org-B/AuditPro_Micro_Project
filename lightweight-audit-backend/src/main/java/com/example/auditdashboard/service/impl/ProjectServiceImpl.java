package com.example.auditdashboard.service.impl;
 
import com.example.auditdashboard.dto.ProjectRequest;
import com.example.auditdashboard.entity.Project;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.exception.BadRequestException;
import com.example.auditdashboard.exception.ResourceNotFoundException;
import com.example.auditdashboard.repository.ProjectRepository;
import com.example.auditdashboard.service.AuditService;
import com.example.auditdashboard.service.ProjectService;
import org.springframework.stereotype.Service;
 
import java.util.List;
 
@Service
public class ProjectServiceImpl implements ProjectService {
 
    private final ProjectRepository projectRepository;
    private final AuditService      auditService;
 
    public ProjectServiceImpl(ProjectRepository projectRepository,
                               AuditService auditService) {
        this.projectRepository = projectRepository;
        this.auditService      = auditService;
    }
 
    @Override
    public Project create(ProjectRequest request, User manager) {
        if (projectRepository.existsByNameAndManager(
                request.getName(), manager)) {
            throw new BadRequestException(
                "Project with this name already exists");
        }
 
        Project project = Project.builder()
            .name(request.getName())
            .description(request.getDescription())
            .manager(manager)
            .build();
 
        Project saved = projectRepository.save(project);
        auditService.log(manager, ActionType.CREATE,
            "PROJECT", saved.getName(), "Project created");
        return saved;
    }
 
    // ✅ UPDATE project
    @Override
    public Project update(Long id, ProjectRequest request, User manager) {
        Project project = getById(id);
 
        if (!project.getManager().getId().equals(manager.getId())) {
            throw new BadRequestException(
                "Project does not belong to this manager");
        }
 
        project.setName(request.getName());
        project.setDescription(request.getDescription());
 
        Project updated = projectRepository.save(project);
        auditService.log(manager, ActionType.UPDATE,
            "PROJECT", updated.getName(), "Project updated");
        return updated;
    }
 
    // DELETE project
    @Override
    public void delete(Long id, User manager) {
        Project project = getById(id);
 
        if (!project.getManager().getId().equals(manager.getId())) {
            throw new BadRequestException(
                "Project does not belong to this manager");
        }
 
        projectRepository.delete(project);
        auditService.log(manager, ActionType.DELETE,
            "PROJECT", project.getName(), "Project deleted");
    }
 
    @Override
    public Project getById(Long id) {
        return projectRepository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Project not found"));
    }
 
    @Override
    public List<Project> myProjects(User manager) {
        return projectRepository.findByManager(manager);
    }
}
 