package com.example.auditdashboard.service;

import com.example.auditdashboard.dto.AuditLogResponse;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface AuditService {
    void log(User actor, ActionType actionType, String entityType, String entityReference, String metadata);

    Page<AuditLogResponse> search(String username, String role, String actionType,
                                  LocalDateTime startDate, LocalDateTime endDate,
                                  int page, int size, String sortBy, String direction);
}
