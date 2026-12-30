package com.example.auditdashboard.service;

import com.example.auditdashboard.dto.CreateUserRequest;
import com.example.auditdashboard.dto.EmployeeDto;
import com.example.auditdashboard.entity.User;

import java.util.List;

public interface UserService {
	List<User> getAllUsers();

	List<User> getUsersByRole(String role);

	List<EmployeeDto> getEmployeesDto(); // ✅ Safe DTO version

	void deleteUser(Long id, User adminActor);

	User createUser(CreateUserRequest request, User adminActor);

	User getByUsername(String username);

	User getById(Long id);

	List<User> getEmployees();

	User resetPassword(User user, String newPassword);

	User updateStatus(Long id, boolean active, User adminActor);
}