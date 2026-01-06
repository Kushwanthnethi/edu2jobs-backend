package com.edu2jobs.service;

import com.edu2jobs.dto.admin.AdminStatsDto;
import com.edu2jobs.dto.admin.AdminUserDto;
import com.edu2jobs.repository.PredictionHistoryRepository;
import com.edu2jobs.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminDashboardService {

    private final UserRepository userRepository;
    private final PredictionHistoryRepository predictionHistoryRepository;

    public AdminDashboardService(
            UserRepository userRepository,
            PredictionHistoryRepository predictionHistoryRepository
    ) {
        this.userRepository = userRepository;
        this.predictionHistoryRepository = predictionHistoryRepository;
    }

    // =====================
    // 📊 ADMIN STATS
    // =====================
    public AdminStatsDto getStats() {

        long totalUsers = userRepository.count();
        long totalPredictions = predictionHistoryRepository.count();

        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);

        long activeUsers =
                predictionHistoryRepository.countDistinctUsersSince(sevenDaysAgo);

        double avgConfidence =
                predictionHistoryRepository.findAverageConfidence();

        return new AdminStatsDto(
                totalUsers,
                totalPredictions,
                activeUsers,
                avgConfidence
        );
    }

    // =====================
    // 👥 USERS LIST
    // =====================
    public List<AdminUserDto> getUsers() {

        return userRepository.findAll().stream().map(user -> {

            long predictions =
                    predictionHistoryRepository.countByUser(user);

            LocalDateTime lastActive =
                    predictionHistoryRepository.findLastPredictionTime(user);

            return new AdminUserDto(
                    user.getUserId().longValue(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole(),
                    predictions,
                    lastActive
            );
        }).toList();
    }
}
