package com.example.auditdashboard.entity;

import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.enums.RoleType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, length = 50)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleType role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ActionType actionType;

    @Column(nullable = false, length = 50)
    private String entityType;

    @Column(nullable = false, length = 150)
    private String entityReference;

    @Column(length = 1000)
    private String metadata;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    // No-args constructor (required by JPA)
    public AuditLog() {
    }

    //  All-args constructor
    private AuditLog(Builder builder) {
        this.id = builder.id;
        this.userId = builder.userId;
        this.username = builder.username;
        this.role = builder.role;
        this.actionType = builder.actionType;
        this.entityType = builder.entityType;
        this.entityReference = builder.entityReference;
        this.metadata = builder.metadata;
        this.timestamp = builder.timestamp;
    }

    @PrePersist
    public void prePersist() {
        this.timestamp = LocalDateTime.now();
    }

    // Builder entry point
    public static Builder builder() {
        return new Builder();
    }

    //  Builder class
    public static class Builder {
        private Long id;
        private Long userId;
        private String username;
        private RoleType role;
        private ActionType actionType;
        private String entityType;
        private String entityReference;
        private String metadata;
        private LocalDateTime timestamp;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder role(RoleType role) {
            this.role = role;
            return this;
        }

        public Builder actionType(ActionType actionType) {
            this.actionType = actionType;
            return this;
        }

        public Builder entityType(String entityType) {
            this.entityType = entityType;
            return this;
        }

        public Builder entityReference(String entityReference) {
            this.entityReference = entityReference;
            return this;
        }

        public Builder metadata(String metadata) {
            this.metadata = metadata;
            return this;
        }

        public Builder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public AuditLog build() {
            return new AuditLog(this);
        }
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public RoleType getRole() {
        return role;
    }

    public ActionType getActionType() {
        return actionType;
    }

    public String getEntityType() {
        return entityType;
    }

    public String getEntityReference() {
        return entityReference;
    }

    public String getMetadata() {
        return metadata;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(RoleType role) {
        this.role = role;
    }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setEntityReference(String entityReference) {
        this.entityReference = entityReference;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}