package com.edu2jobs.dto.ui;

public class PredictionFeedbackRequestDto {

    // 🔑 MUST match PredictionHistory.predictionId type
    private Integer predictionId;

    // ⭐ Rating from 1 to 5
    private int rating;

    // 👍 Whether the prediction is relevant
    private boolean relevant;

    // 💬 Optional user comment
    private String comment;

    // ---------- Getters & Setters ----------

    public Integer getPredictionId() {
        return predictionId;
    }

    public void setPredictionId(Integer predictionId) {
        this.predictionId = predictionId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public boolean isRelevant() {
        return relevant;
    }

    public void setRelevant(boolean relevant) {
        this.relevant = relevant;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
