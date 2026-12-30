package com.example.auditdashboard.repository;
 
import com.example.auditdashboard.entity.Project;
import com.example.auditdashboard.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
 
import java.util.List;
 
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByManager(User manager);
    boolean existsByNameAndManager(String name, User manager); // ✅
}
 