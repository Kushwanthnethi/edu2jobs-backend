package com.edu2jobs.service.ml;

import com.edu2jobs.dto.ml.MlPredictionRequestDto;
import com.edu2jobs.dto.ml.MlPredictionResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MlClientService {

    private final RestTemplate restTemplate;
    private final String mlServiceUrl;

    public MlClientService(
            RestTemplate restTemplate,
            @Value("${ml.service.url}") String mlServiceUrl
    ) {
        this.restTemplate = restTemplate;
        this.mlServiceUrl = mlServiceUrl;
    }

    /**
     * Calls FastAPI ML service
     * POST http://localhost:8000/predict
     */
    public MlPredictionResponseDto requestPrediction(
            MlPredictionRequestDto request
    ) {
        try {
            return restTemplate.postForObject(
                    mlServiceUrl + "/predict",
                    request,
                    MlPredictionResponseDto.class
            );
        } catch (Exception ex) {
            throw new RuntimeException(
                    "Failed to call ML service at " + mlServiceUrl + "/predict",
                    ex
            );
        }
    }
}
