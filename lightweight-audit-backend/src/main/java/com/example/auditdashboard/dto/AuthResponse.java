package com.example.auditdashboard.dto;

public class AuthResponse {
    private String token;
    private boolean firstLogin;
    private String role;
	public AuthResponse(String token, boolean firstLogin, String role) {
		super();
		this.token = token;
		this.firstLogin = firstLogin;
		this.role = role;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public boolean isFirstLogin() {
		return firstLogin;
	}
	public void setFirstLogin(boolean firstLogin) {
		this.firstLogin = firstLogin;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
    
    
}
