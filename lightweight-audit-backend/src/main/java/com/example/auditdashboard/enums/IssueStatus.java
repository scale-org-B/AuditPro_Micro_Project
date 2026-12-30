package com.example.auditdashboard.enums;  // ✅ must match folder path
 
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
 
public enum IssueStatus {
    OPEN,
    IN_PROGRESS,
    RESOLVED,
    CLOSED,
    BLOCKED;
 
    @JsonCreator
    public static IssueStatus fromValue(String value) {
        if (value == null) return OPEN;
        switch (value.toUpperCase().replace(" ", "_").replace("-", "_")) {
            case "OPEN":        return OPEN;
            case "IN_PROGRESS":
            case "INPROGRESS":  return IN_PROGRESS;
            case "RESOLVED":    return RESOLVED;
            case "CLOSED":      return CLOSED;
            case "BLOCKED":     return BLOCKED;
            default:
                throw new IllegalArgumentException(
                    "Invalid IssueStatus: " + value
                );
        }
    }
 
    @JsonValue
    public String toValue() {
        return this.name();
    }
}
 