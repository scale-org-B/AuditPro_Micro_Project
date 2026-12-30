package com.example.auditdashboard.controller;
 
import com.example.auditdashboard.dto.AuditLogResponse;
import com.example.auditdashboard.enums.ActionType;
import com.example.auditdashboard.enums.RoleType;
import com.example.auditdashboard.service.AuditService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.test.context.support.WithMockUser;
 
import java.time.LocalDateTime;
import java.util.List;
 
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
 
class AuditorControllerTest extends BaseControllerTest {
 
    @MockBean
    private AuditService auditService;
 
    // ✅ Uses your exact Builder pattern
    private AuditLogResponse buildLog(String username, RoleType role, ActionType action) {
        return AuditLogResponse.builder()
                .id(1L)
                .userId(10L)
                .username(username)
                .role(role)
                .actionType(action)
                .entityType("AUTH")
                .entityReference(username)
                .metadata(null)
                .timestamp(LocalDateTime.of(2026, 4, 14, 10, 0, 0))
                .build();
    }
 
    @BeforeEach
    void setUp() {
        // default — audit service returns empty page unless overridden
        when(auditService.search(any(), any(), any(), any(), any(),
                anyInt(), anyInt(), any(), any()))
                .thenReturn(Page.empty());
    }
 
    // ════════════════════════════════════════════════════
    // Test 1 — GET /audit-logs success with paginated data
    // ════════════════════════════════════════════════════
 
    @Test
    @DisplayName("1. GET /audit-logs - returns paginated logs for AUDITOR")
    @WithMockUser(roles = "AUDITOR")
    void getAuditLogs_success_returnsPaginatedLogs() throws Exception {
        Page<AuditLogResponse> page = new PageImpl<>(List.of(
                buildLog("admin",    RoleType.ADMIN,   ActionType.LOGIN),
                buildLog("manager1", RoleType.MANAGER, ActionType.CREATE)
        ));
 
        when(auditService.search(
                isNull(), isNull(), isNull(),
                isNull(), isNull(),
                eq(0), eq(10),
                eq("timestamp"), eq("desc")))
                .thenReturn(page);
 
        mockMvc.perform(get("/api/auditor/audit-logs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].username").value("admin"))
                .andExpect(jsonPath("$.content[0].role").value("ADMIN"))
                .andExpect(jsonPath("$.content[0].actionType").value("LOGIN"))
                .andExpect(jsonPath("$.content[1].username").value("manager1"))
                .andExpect(jsonPath("$.content[1].actionType").value("CREATE"));
    }
 
    // ════════════════════════════════════════════════════
    // Test 2 — Filter by username
    // ════════════════════════════════════════════════════
 
    @Test
    @DisplayName("2. GET /audit-logs - filter by username returns matching logs")
    @WithMockUser(roles = "AUDITOR")
    void getAuditLogs_filterByUsername_returnsMatchingLogs() throws Exception {
        Page<AuditLogResponse> page = new PageImpl<>(List.of(
                buildLog("auditor1", RoleType.AUDITOR, ActionType.LOGIN)
        ));
 
        when(auditService.search(
                eq("auditor1"), isNull(), isNull(),
                isNull(), isNull(),
                eq(0), eq(10),
                eq("timestamp"), eq("desc")))
                .thenReturn(page);
 
        mockMvc.perform(get("/api/auditor/audit-logs")
                        .param("username", "auditor1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].username").value("auditor1"))
                .andExpect(jsonPath("$.content[0].role").value("AUDITOR"));
    }
 
    // ════════════════════════════════════════════════════
    // Test 3 — Filter by actionType
    // ════════════════════════════════════════════════════
 
    @Test
    @DisplayName("3. GET /audit-logs - filter by actionType LOGIN")
    @WithMockUser(roles = "AUDITOR")
    void getAuditLogs_filterByActionType_returnsMatchingLogs() throws Exception {
        Page<AuditLogResponse> page = new PageImpl<>(List.of(
                buildLog("admin",    RoleType.ADMIN,   ActionType.LOGIN),
                buildLog("auditor1", RoleType.AUDITOR, ActionType.LOGIN)
        ));
 
        when(auditService.search(
                isNull(), isNull(), eq("LOGIN"),
                isNull(), isNull(),
                eq(0), eq(10),
                eq("timestamp"), eq("desc")))
                .thenReturn(page);
 
        mockMvc.perform(get("/api/auditor/audit-logs")
                        .param("actionType", "LOGIN"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].actionType").value("LOGIN"))
                .andExpect(jsonPath("$.content[1].actionType").value("LOGIN"));
    }
 
    // ════════════════════════════════════════════════════
    // Test 4 — 403 for non-auditor role
    // ════════════════════════════════════════════════════
 
    @Test
    @DisplayName("4. GET /audit-logs - 403 forbidden for EMPLOYEE role")
    @WithMockUser(roles = "EMPLOYEE")
    void getAuditLogs_forbiddenForEmployee() throws Exception {
        mockMvc.perform(get("/api/auditor/audit-logs"))
                .andExpect(status().isForbidden());
    }
 
    // ════════════════════════════════════════════════════
    // Test 5 — 401 without authentication
    // ════════════════════════════════════════════════════
 
    @Test
    @DisplayName("5. GET /audit-logs - 401 unauthorized without login")
    void getAuditLogs_unauthorized_withoutAuth() throws Exception {
        mockMvc.perform(get("/api/auditor/audit-logs"))
                .andExpect(status().isUnauthorized());
    }
}
 