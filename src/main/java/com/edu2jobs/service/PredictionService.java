package com.edu2jobs.service;

import com.edu2jobs.dto.ml.MlPredictionRequestDto;
import com.edu2jobs.dto.ml.MlPredictionResponseDto;
import com.edu2jobs.entity.PredictionHistory;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.PredictionHistoryRepository;
import com.edu2jobs.service.ml.MlClientService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PredictionService {

    private final PredictionHistoryRepository predictionHistoryRepository;
    private final MlClientService mlClientService;
    private final ObjectMapper objectMapper;

    public PredictionService(
            PredictionHistoryRepository predictionHistoryRepository,
            MlClientService mlClientService,
            ObjectMapper objectMapper
    ) {
        this.predictionHistoryRepository = predictionHistoryRepository;
        this.mlClientService = mlClientService;
        this.objectMapper = objectMapper;
    }

    /**
     * ==========================================
     * FRONTEND FORM-BASED PREDICTION
     * Endpoint: POST /api/predict
     * ==========================================
     */
    @Transactional
    public MlPredictionResponseDto generatePredictionFromForm(
            MlPredictionRequestDto request,
            User user
    ) {

        // 1️⃣ Call ML service
        MlPredictionResponseDto response =
                mlClientService.requestPrediction(request);

        if (response == null || response.getPredictedRoles() == null) {
            throw new RuntimeException("ML service returned empty response");
        }

        // 2️⃣ Convert prediction map → JSON (CRITICAL FIX)
        String predictedRolesJson;
        try {
            predictedRolesJson =
                    objectMapper.writeValueAsString(
                            response.getPredictedRoles()
                    );
        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to serialize prediction result",
                    e
            );
        }

        // 3️⃣ Save prediction history
        PredictionHistory history = new PredictionHistory();
        history.setUser(user);
        history.setPredictedRoles(predictedRolesJson);
        history.setCreatedAt(LocalDateTime.now());

        predictionHistoryRepository.save(history);

        // 4️⃣ Return ML response
        return response;
    }
}
