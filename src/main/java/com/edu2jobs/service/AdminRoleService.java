package com.edu2jobs.service;

import com.edu2jobs.entity.AdminLog;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.AdminLogRepository;
import com.edu2jobs.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Set;

@Service
public class AdminRoleService {

    private static final Set<String> VALID_ROLES =
            Set.of("ROLE_ADMIN", "ROLE_USER");

    private final UserRepository userRepository;
    private final AdminLogRepository adminLogRepository;

    public AdminRoleService(
            UserRepository userRepository,
            AdminLogRepository adminLogRepository
    ) {
        this.userRepository = userRepository;
        this.adminLogRepository = adminLogRepository;
    }

    @Transactional
    public void updateUserRole(
            Integer targetUserId,
            String newRole,
            Authentication authentication
    ) {

        if (!VALID_ROLES.contains(newRole)) {
            throw new IllegalArgumentException("Invalid role");
        }

        String requesterEmail = authentication.getName();
        User requester = userRepository.findByEmail(requesterEmail)
                .orElseThrow(() -> new RuntimeException("Requester not found"));

        // ❌ Prevent self role modification
        if (requester.getUserId().equals(targetUserId)) {
            throw new IllegalStateException("Cannot change your own role");
        }

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String oldRole = targetUser.getRole();

        // No-op if same role
        if (oldRole.equals(newRole)) return;

        // 🔐 CRITICAL SAFETY: prevent last admin demotion
        if (oldRole.equals("ROLE_ADMIN") && newRole.equals("ROLE_USER")) {
            long adminCount = userRepository.countByRole("ROLE_ADMIN");
            if (adminCount <= 1) {
                throw new IllegalStateException("Cannot demote the last admin");
            }
        }

        targetUser.setRole(newRole);
        userRepository.save(targetUser);

        AdminLog log = new AdminLog();
        log.setActionType("ROLE_CHANGE");
        log.setDetails("Changed role from " + oldRole + " to " + newRole);
        log.setCreatedAt(LocalDateTime.now());
        log.setAdmin(requester);

        adminLogRepository.save(log);
    }
}
