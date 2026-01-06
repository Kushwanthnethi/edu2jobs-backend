package com.edu2jobs.dto.ui;

import java.util.List;

public class PredictionUiResponseDto {

    private Integer predictionHistoryId; // ✅ ADD THIS
    private List<PredictionItem> predictions;

    public PredictionUiResponseDto() {}

    public PredictionUiResponseDto(
            Integer predictionHistoryId,
            List<PredictionItem> predictions
    ) {
        this.predictionHistoryId = predictionHistoryId;
        this.predictions = predictions;
    }

    public Integer getPredictionHistoryId() {
        return predictionHistoryId;
    }

    public void setPredictionHistoryId(Integer predictionHistoryId) {
        this.predictionHistoryId = predictionHistoryId;
    }

    public List<PredictionItem> getPredictions() {
        return predictions;
    }

    public void setPredictions(List<PredictionItem> predictions) {
        this.predictions = predictions;
    }

    public static class PredictionItem {
        public String id;
        public String role;
        public Double confidence;
        public String timestamp;
        public String userId;
        public List<String> explanation;

        public PredictionItem(
                String id,
                String role,
                Double confidence,
                String timestamp,
                String userId,
                List<String> explanation
        ) {
            this.id = id;
            this.role = role;
            this.confidence = confidence;
            this.timestamp = timestamp;
            this.userId = userId;
            this.explanation = explanation;
        }
    }
}
