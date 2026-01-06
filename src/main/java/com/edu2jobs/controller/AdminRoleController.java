
package com.edu2jobs.controller;

import com.edu2jobs.dto.admin.RoleUpdateRequest;
import com.edu2jobs.service.AdminRoleService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
public class AdminRoleController {

    private final AdminRoleService adminRoleService;

    public AdminRoleController(AdminRoleService adminRoleService) {
        this.adminRoleService = adminRoleService;
    }

    @PutMapping("/{userId}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public void updateUserRole(
            @PathVariable Integer userId,
            @Valid @RequestBody RoleUpdateRequest request,
            Authentication authentication
    ) {
        adminRoleService.updateUserRole(
                userId,
                request.getRole(),
                authentication
        );
    }
}
