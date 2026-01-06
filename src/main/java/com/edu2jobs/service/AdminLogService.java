package com.edu2jobs.service;

import com.edu2jobs.entity.AdminLog;
import com.edu2jobs.repository.AdminLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AdminLogService {

    private final AdminLogRepository adminLogRepository;

    public AdminLogService(AdminLogRepository adminLogRepository) {
        this.adminLogRepository = adminLogRepository;
    }

    // =========================================================
    // CREATE ADMIN LOG
    // =========================================================
    public AdminLog logAdminAction(
            com.edu2jobs.entity.User admin,
            com.edu2jobs.entity.User targetUser,
            String actionType,
            String details
    ) {
        AdminLog log = new AdminLog();
        log.setAdmin(admin);
        log.setTargetUser(targetUser);
        log.setActionType(actionType);
        log.setDetails(details);
        log.setCreatedAt(LocalDateTime.now());

        return adminLogRepository.save(log);
    }

    // =========================================================
    // FETCH LATEST LOGS FOR ADMIN DASHBOARD
    // =========================================================
    @Transactional(readOnly = true)
    public List<AdminLog> getRecentLogs() {
        return adminLogRepository.findLatestLogs();
    }
}
