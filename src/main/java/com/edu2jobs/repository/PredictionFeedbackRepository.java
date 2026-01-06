package com.edu2jobs.repository;

import com.edu2jobs.entity.PredictionFeedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PredictionFeedbackRepository
        extends JpaRepository<PredictionFeedback, Long> {

    // ✅ CORRECT PROPERTY PATH
    boolean existsByPrediction_PredictionIdAndUser_UserId(
            Integer predictionId,
            Integer userId
    );
}
