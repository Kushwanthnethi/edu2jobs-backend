package com.edu2jobs.controller;
import com.edu2jobs.dto.admin.AdminLogDto;
import com.edu2jobs.dto.admin.AdminStatsDto;
import com.edu2jobs.dto.admin.AdminUserDto;
import com.edu2jobs.entity.User;
import com.edu2jobs.service.AdminDashboardService;
import com.edu2jobs.service.AdminLogService;
import com.edu2jobs.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final AdminDashboardService dashboardService;
    private final AdminLogService adminLogService;
    private final UserService userService;

    public AdminController(
            AdminDashboardService dashboardService,
            AdminLogService adminLogService,
            UserService userService
    ) {
        this.dashboardService = dashboardService;
        this.adminLogService = adminLogService;
        this.userService = userService;
    }

    // =====================
    // 📊 ADMIN STATS
    // =====================
    @GetMapping("/stats")
    public AdminStatsDto getStats() {
        return dashboardService.getStats();
    }

    // =====================
    // 👥 USERS LIST
    // =====================
    @GetMapping("/users")
    public List<AdminUserDto> getUsers() {
        return dashboardService.getUsers();
    }

    // =====================
    // 🧾 RECENT ADMIN LOGS
    // =====================
    @GetMapping("/logs")
    public List<AdminLogDto> getLogs(Authentication authentication) {

        String email = authentication.getName();
        User admin = userService.getCurrentUserProfile(email);

        return adminLogService.getRecentLogs()
                .stream()
                .map(AdminLogDto::fromEntity)
                .toList();
    }
}
