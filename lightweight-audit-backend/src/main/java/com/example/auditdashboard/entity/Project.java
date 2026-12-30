package com.example.auditdashboard.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project extends BaseEntity {

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 1000)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;

    //  Required by JPA
    public Project() {}

    // Private constructor for Builder
    private Project(Builder builder) {
        this.name = builder.name;
        this.description = builder.description;
        this.manager = builder.manager;
    }

    //  Builder entry point
    public static Builder builder() {
        return new Builder();
    }

    // STATIC BUILDER CLASS
    public static class Builder {

        private String name;
        private String description;
        private User manager;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder manager(User manager) {
            this.manager = manager;
            return this;
        }

        // Validation + object creation
        public Project build() {
            if (name == null || manager == null) {
                throw new IllegalStateException("Project name and manager are required");
            }
            return new Project(this);
        }
    }

    // ✅ GETTERS & SETTERS

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
 
    public void setDescription(String description) {
        this.description = description;
    }

    public User getManager() {
        return manager;
    }
 
    public void setManager(User manager) {
        this.manager = manager;
    }
}