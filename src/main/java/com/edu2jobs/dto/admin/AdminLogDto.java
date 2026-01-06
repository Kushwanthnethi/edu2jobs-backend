package com.edu2jobs.dto.admin;

import com.edu2jobs.entity.AdminLog;

import java.time.LocalDateTime;

public class AdminLogDto {

    private Long id;
    private String action;
    private String adminEmail;
    private String targetUserEmail;
    private String details;
    private LocalDateTime timestamp;

    // =========================================================
    // ENTITY → DTO MAPPER (SAFE)
    // =========================================================
    public static AdminLogDto fromEntity(AdminLog log) {
        AdminLogDto dto = new AdminLogDto();

        dto.id = log.getLogId() != null ? log.getLogId().longValue() : null;
        dto.action = log.getActionType();
        dto.details = log.getDetails();
        dto.timestamp = log.getCreatedAt();

        dto.adminEmail =
                log.getAdmin() != null
                        ? log.getAdmin().getEmail()
                        : "SYSTEM";

        dto.targetUserEmail =
                log.getTargetUser() != null
                        ? log.getTargetUser().getEmail()
                        : "-";

        return dto;
    }

    // =========================================================
    // GETTERS
    // =========================================================
    public Long getId() {
        return id;
    }

    public String getAction() {
        return action;
    }

    public String getAdminEmail() {
        return adminEmail;
    }

    public String getTargetUserEmail() {
        return targetUserEmail;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
