package com.example.auditdashboard.entity;

import com.example.auditdashboard.enums.RoleType;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleType role;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false)
    private boolean firstLogin = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private User manager;

   
    public User() {}


    private User(Builder builder) {
        this.username = builder.username;
        this.email = builder.email;
        this.password = builder.password;
        this.role = builder.role;
        this.active = builder.active;
        this.firstLogin = builder.firstLogin;
        this.manager = builder.manager;
    }


    public static Builder builder() {
        return new Builder();
    }


    public static class Builder {

        private String username;
        private String email;
        private String password;
        private RoleType role;
        private boolean active = true;
        private boolean firstLogin = true;
        private User manager;

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder role(RoleType role) {
            this.role = role;
            return this;
        }

        public Builder active(boolean active) {
            this.active = active;
            return this;
        }

        public Builder firstLogin(boolean firstLogin) {
            this.firstLogin = firstLogin;
            return this;
        }

        public Builder manager(User manager) {
            this.manager = manager;
            return this;
        }

        // ✅ FINAL BUILD METHOD
        public User build() {
            if (username == null || email == null || password == null || role == null) {
                throw new IllegalStateException("Required fields are missing");
            }
            return new User(this);
        }
    }

    // ✅ GETTERS & SETTERS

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

    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
    }

    public RoleType getRole() {
        return role;
    }

    public void setRole(RoleType role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }
 
    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isFirstLogin() {
        return firstLogin;
    }
 
    public void setFirstLogin(boolean firstLogin) {
        this.firstLogin = firstLogin;
    }

    public User getManager() {
        return manager;
    }
 
    public void setManager(User manager) {
        this.manager = manager;
    }
}