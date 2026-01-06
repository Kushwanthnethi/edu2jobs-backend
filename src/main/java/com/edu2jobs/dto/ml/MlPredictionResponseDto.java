package com.edu2jobs.dto.ml;

import java.util.Map;

public class MlPredictionResponseDto {

    private Map<String, Double> predictedRoles;

    public Map<String, Double> getPredictedRoles() {
        return predictedRoles;
    }

    public void setPredictedRoles(Map<String, Double> predictedRoles) {
        this.predictedRoles = predictedRoles;
    }
}
