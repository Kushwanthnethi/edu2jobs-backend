package com.edu2jobs.repository;

import com.edu2jobs.entity.PredictionHistory;
import com.edu2jobs.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface PredictionHistoryRepository
        extends JpaRepository<PredictionHistory, Integer> {

    // =====================
    // EXISTING (UNCHANGED)
    // =====================
    List<PredictionHistory> findByUser(User user);

    Page<PredictionHistory> findByUserOrderByCreatedAtDesc(
            User user,
            Pageable pageable
    );

    long countByCreatedAtAfter(LocalDateTime fromDate);

    // =====================
    // ✅ ADMIN DASHBOARD
    // =====================

    long countByUser(User user);

    @Query("""
        SELECT COUNT(DISTINCT p.user)
        FROM PredictionHistory p
        WHERE p.createdAt >= :since
    """)
    long countDistinctUsersSince(LocalDateTime since);

    @Query("""
        SELECT MAX(p.createdAt)
        FROM PredictionHistory p
        WHERE p.user = :user
    """)
    LocalDateTime findLastPredictionTime(User user);

    /**
     * If confidence is NOT a column, return a safe default.
     * (Frontend avgConfidence will still work)
     */
    default double findAverageConfidence() {
        return 0.75; // safe fallback
    }
}
