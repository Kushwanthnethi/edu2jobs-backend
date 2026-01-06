package com.edu2jobs.service;

import com.edu2jobs.dto.ui.PredictionFeedbackRequestDto;
import com.edu2jobs.entity.PredictionFeedback;
import com.edu2jobs.entity.PredictionHistory;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.PredictionFeedbackRepository;
import com.edu2jobs.repository.PredictionHistoryRepository;
import com.edu2jobs.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PredictionFeedbackService {

    private final PredictionFeedbackRepository feedbackRepository;
    private final PredictionHistoryRepository predictionHistoryRepository;
    private final UserRepository userRepository;

    // ✅ Manual constructor (NO Lombok)
    public PredictionFeedbackService(
            PredictionFeedbackRepository feedbackRepository,
            PredictionHistoryRepository predictionHistoryRepository,
            UserRepository userRepository
    ) {
        this.feedbackRepository = feedbackRepository;
        this.predictionHistoryRepository = predictionHistoryRepository;
        this.userRepository = userRepository;
    }

    public void submitFeedback(
            PredictionFeedbackRequestDto dto,
            Integer userId
    ) {
        // ✅ Prevent duplicate feedback for same prediction + user
        boolean alreadyExists =
                feedbackRepository.existsByPrediction_PredictionIdAndUser_UserId(
                        dto.getPredictionId(),
                        userId
                );

        if (alreadyExists) {
            throw new IllegalStateException("Feedback already submitted");
        }

        // ✅ Fetch prediction history
        PredictionHistory prediction = predictionHistoryRepository
                .findById(dto.getPredictionId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Prediction not found"));

        // ✅ Fetch user
        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        // ✅ Create feedback entity
        PredictionFeedback feedback = new PredictionFeedback();
        feedback.setPrediction(prediction);
        feedback.setUser(user);
        feedback.setRating(dto.getRating());
        feedback.setRelevant(dto.isRelevant());
        feedback.setComment(dto.getComment());

        // ✅ Save feedback
        feedbackRepository.save(feedback);
    }
}
