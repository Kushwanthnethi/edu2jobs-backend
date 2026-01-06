package com.edu2jobs.dto.admin;

import java.time.LocalDateTime;

public class AdminUserDto {

    private Long id;
    private String name;
    private String email;
    private String role;
    private long predictions;
    private LocalDateTime lastActive;

    public AdminUserDto(
            Long id,
            String name,
            String email,
            String role,
            long predictions,
            LocalDateTime lastActive
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.predictions = predictions;
        this.lastActive = lastActive;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public long getPredictions() { return predictions; }
    public LocalDateTime getLastActive() { return lastActive; }
}
