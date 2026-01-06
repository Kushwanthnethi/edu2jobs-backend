package com.edu2jobs.repository;

import com.edu2jobs.entity.AdminLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminLogRepository extends JpaRepository<AdminLog, Integer> {

    /**
     * Fetch latest admin logs with admin + targetUser eagerly loaded
     * to avoid LazyInitializationException.
     */
    @Query("""
        SELECT al
        FROM AdminLog al
        LEFT JOIN FETCH al.admin
        LEFT JOIN FETCH al.targetUser
        ORDER BY al.createdAt DESC
    """)
    List<AdminLog> findLatestLogs();
}
