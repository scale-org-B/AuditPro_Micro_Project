package com.example.auditdashboard.entity;
 
import com.example.auditdashboard.enums.IssueStatus;
 import jakarta.persistence.*;
 
@Entity
 @Table(name = "issues")
 public class Issue extends BaseEntity {
 
 @Column(nullable = false, length = 150)
 private String title;
 
 @Column(length = 2000)
 private String description;
 
 @Enumerated(EnumType.STRING)
 @Column(nullable = false, length = 30)
 private IssueStatus status;
 
 @Column(length = 1000)
 private String progressDetails;
 
 @Column(length = 255)
 private String currentTask;
 
 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "project_id", nullable = false)
 private Project project;
 
 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "employee_id")
 private User assignedEmployee;
 
 @ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "created_by", nullable = false)
 private User createdBy;
 
 // ✅ Required by JPA
 protected Issue() {}
 
 // ✅ Private constructor for Builder
 private Issue(Builder builder) {
 this.title = builder.title;
 this.description = builder.description;
 this.status = builder.status;
 this.progressDetails = builder.progressDetails;
 this.currentTask = builder.currentTask;
 this.project = builder.project;
 this.assignedEmployee = builder.assignedEmployee;
 this.createdBy = builder.createdBy;
 }
 
 // ✅ Builder entry point
 public static Builder builder() {
 return new Builder();
 }
 
 // ✅ STATIC BUILDER CLASS
 public static class Builder {
 
 private String title;
 private String description;
 private IssueStatus status;
 private String progressDetails;
 private String currentTask;
 private Project project;
 private User assignedEmployee;
 private User createdBy;
 
 public Builder title(String title) {
 this.title = title;
 return this;
 }
 
 public Builder description(String description) {
 this.description = description;
 return this;
 }
 
 public Builder status(IssueStatus status) {
 this.status = status;
 return this;
 }
 
 public Builder progressDetails(String progressDetails) {
 this.progressDetails = progressDetails;
 return this;
 }
 
 public Builder currentTask(String currentTask) {
 this.currentTask = currentTask;
 return this;
 }
 
 public Builder project(Project project) {
 this.project = project;
 return this;
 }
 
 public Builder assignedEmployee(User assignedEmployee) {
 this.assignedEmployee = assignedEmployee;
 return this;
 }
 
 public Builder createdBy(User createdBy) {
 this.createdBy = createdBy;
 return this;
 }
 
 //  Validation + object creation
 public Issue build() {
 if (title == null || status == null || project == null || createdBy == null) {
 throw new IllegalStateException(
 "Issue title, status, project, and createdBy are required"
 );
 }
 return new Issue(this);
 }
 }
 
 //  GETTERS & SETTERS
 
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
 
 public Project getProject() {
 return project;
 }
 
 public void setProject(Project project) {
 this.project = project;
 }
 
 public User getAssignedEmployee() {
 return assignedEmployee;
 }
 
 public void setAssignedEmployee(User assignedEmployee) {
 this.assignedEmployee = assignedEmployee;
 }
 
 public User getCreatedBy() {
 return createdBy;
 }
 
 public void setCreatedBy(User createdBy) {
 this.createdBy = createdBy;
 }
 }
 