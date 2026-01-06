package com.edu2jobs.dto.admin;

import jakarta.validation.constraints.NotBlank;

public class RoleUpdateRequest {

    @NotBlank
    private String role; // ROLE_ADMIN or ROLE_USER

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
