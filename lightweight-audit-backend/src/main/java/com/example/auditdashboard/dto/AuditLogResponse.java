package com.example.auditdashboard.dto;

import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.enums.RoleType;

import java.time.LocalDateTime;

public class AuditLogResponse {

    private Long id;
    private Long userId;
    private String username;
    private RoleType role;
    private ActionType actionType;
    private String entityType;
    private String entityReference;
    private String metadata;
    private LocalDateTime timestamp;

    // ✅ No-args constructor
    public AuditLogResponse() {
    }

    // ✅ Private constructor used by Builder
    private AuditLogResponse(Builder builder) {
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

    // ✅ Builder entry point
    public static Builder builder() {
        return new Builder();
    }

    // ✅ Builder class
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

        public AuditLogResponse build() {
            return new AuditLogResponse(this);
        }
    }

    // ✅ Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public RoleType getRole() {
        return role;
    }

    public void setRole(RoleType role) {
        this.role = role;
    }

    public ActionType getActionType() {
        return actionType;
    }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public String getEntityReference() {
        return entityReference;
    }

    public void setEntityReference(String entityReference) {
        this.entityReference = entityReference;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}