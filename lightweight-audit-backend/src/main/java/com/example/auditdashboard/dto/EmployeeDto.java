package com.example.auditdashboard.dto;

import com.example.auditdashboard.entity.User;
import java.util.Objects;

public class EmployeeDto {

    private Long id;
    private String username;
    private String email;
    private String role;
    private boolean active;

    // ✅ No-args constructor
    public EmployeeDto() {
    }

    // ✅ All-args constructor
    public EmployeeDto(Long id, String username, String email, String role, boolean active) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.active = active;
    }

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // ✅ Static Builder entry point (replacement for @Builder)
    public static Builder builder() {
        return new Builder();
    }

    // ✅ Manual Builder class
    public static class Builder {
        private Long id;
        private String username;
        private String email;
        private String role;
        private boolean active;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder role(String role) {
            this.role = role;
            return this;
        }

        public Builder active(boolean active) {
            this.active = active;
            return this;
        }

        public EmployeeDto build() {
            return new EmployeeDto(id, username, email, role, active);
        }
    }

    // ✅ Safe mapping — no lazy loaded fields
    public static EmployeeDto fromEntity(User user) {
        if (user == null) {
            return null;
        }

        return EmployeeDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole() != null ? user.getRole().name() : null)
                .active(user.isActive())
                .build();
    }

    // ✅ toString
    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", active=" + active +
                '}';
    }

    // ✅ equals
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmployeeDto)) return false;
        EmployeeDto that = (EmployeeDto) o;
        return active == that.active &&
                Objects.equals(id, that.id) &&
                Objects.equals(username, that.username) &&
                Objects.equals(email, that.email) &&
                Objects.equals(role, that.role);
    }

    // ✅ hashCode
    @Override
    public int hashCode() {
        return Objects.hash(id, username, email, role, active);
    }
}