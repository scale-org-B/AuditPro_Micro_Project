package com.example.auditdashboard.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.auditdashboard.dto.AuditLogResponse;
import com.example.auditdashboard.entity.AuditLog;
import com.example.auditdashboard.entity.User;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.repository.AuditLogRepository;
import com.example.auditdashboard.service.AuditService;

import jakarta.persistence.criteria.Predicate;

@Service
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditLogRepository;
    
    

    public AuditServiceImpl(AuditLogRepository auditLogRepository) {
		super();
		this.auditLogRepository = auditLogRepository;
	}

	@Override
    public void log(User actor, ActionType actionType, String entityType, String entityReference, String metadata) {
        auditLogRepository.save(AuditLog.builder()
                .userId(actor.getId())
                .username(actor.getUsername())
                .role(actor.getRole())
                .actionType(actionType)
                .entityType(entityType)
                .entityReference(entityReference)
                .metadata(metadata)
                .build());
    }

    @Override
    public Page<AuditLogResponse> search(String username, String role, String actionType,
                                         LocalDateTime startDate, LocalDateTime endDate,
                                         int page, int size, String sortBy, String direction) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        PageRequest pageable = PageRequest.of(page, size, sort);

        return auditLogRepository.findAll((root, query, cb) -> {
            var predicates = new ArrayList<Predicate>();

            if (username != null && !username.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("username")), "%" + username.toLowerCase() + "%"));
            }
            if (role != null && !role.isBlank()) {
                predicates.add(cb.equal(root.get("role").as(String.class), role));
            }
            if (actionType != null && !actionType.isBlank()) {
                predicates.add(cb.equal(root.get("actionType").as(String.class), actionType));
            }
            if (startDate != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("timestamp"), startDate));
            }
            if (endDate != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("timestamp"), endDate));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable).map(log -> AuditLogResponse.builder()
                .id(log.getId())
                .userId(log.getUserId())
                .username(log.getUsername())
                .role(log.getRole())
                .actionType(log.getActionType())
                .entityType(log.getEntityType())
                .entityReference(log.getEntityReference())
                .metadata(log.getMetadata())
                .timestamp(log.getTimestamp())
                .build());
    }
}
