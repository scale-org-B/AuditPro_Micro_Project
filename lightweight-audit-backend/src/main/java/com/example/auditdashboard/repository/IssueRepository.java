package com.example.auditdashboard.repository;
 
import com.example.auditdashboard.entity.Issue;
import com.example.auditdashboard.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
 
import java.util.List;
 
public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByAssignedEmployee(User employee);
    List<Issue> findByCreatedBy(User manager);
}