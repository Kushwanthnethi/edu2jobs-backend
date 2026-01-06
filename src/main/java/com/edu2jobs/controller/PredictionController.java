package com.edu2jobs.controller;

import com.edu2jobs.dto.ml.MlPredictionRequestDto;
import com.edu2jobs.dto.ml.MlPredictionResponseDto;
import com.edu2jobs.dto.ui.EducationFormDto;
import com.edu2jobs.dto.ui.PredictionUiResponseDto;
import com.edu2jobs.entity.PredictionHistory;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.PredictionHistoryRepository;
import com.edu2jobs.service.PredictionService;
import com.edu2jobs.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/predict")
@CrossOrigin(origins = "http://localhost:3000")
public class PredictionController {

    private static final Logger log =
            LoggerFactory.getLogger(PredictionController.class);

    private final PredictionService predictionService;
    private final UserService userService;
    private final PredictionHistoryRepository predictionHistoryRepository;

    public PredictionController(
            PredictionService predictionService,
            UserService userService,
            PredictionHistoryRepository predictionHistoryRepository
    ) {
        this.predictionService = predictionService;
        this.userService = userService;
        this.predictionHistoryRepository = predictionHistoryRepository;
    }

    @PostMapping
    public PredictionUiResponseDto predict(
            @RequestBody EducationFormDto form,
            Authentication authentication
    ) {
        log.info(">>> /api/predict called");

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Unauthorized");
        }

        String email = authentication.getName();
        User user = userService.getCurrentUserProfile(email);

        // ===============================
        // Build ML Request (UNCHANGED)
        // ===============================
        MlPredictionRequestDto mlRequest = new MlPredictionRequestDto();

        Map<String, Object> edu = new HashMap<>();
        edu.put("degree", form.getDegree());
        edu.put("specialization", form.getSpecialization());
        edu.put("cgpa", form.getCgpa());

        mlRequest.setEducations(List.of(edu));

        List<Map<String, Object>> certs = new ArrayList<>();
        if (form.getCertifications() != null) {
            for (String cert : form.getCertifications()) {
                Map<String, Object> c = new HashMap<>();
                c.put("certName", cert);
                c.put("organization", "SELF");
                certs.add(c);
            }
        }
        mlRequest.setCertifications(certs);

        // ===============================
        // Call ML (SAVES HISTORY INTERNALLY)
        // ===============================
        MlPredictionResponseDto mlResponse =
                predictionService.generatePredictionFromForm(mlRequest, user);

        // ===============================
        // 🔥 FETCH LATEST PREDICTION ID
        // ===============================
        // 🔥 FETCH LATEST PREDICTION HISTORY ID (SAFE)
        Integer predictionHistoryId =
                predictionHistoryRepository
                        .findByUser(user)
                        .stream()
                        .max(Comparator.comparing(PredictionHistory::getPredictionId))
                        .map(PredictionHistory::getPredictionId)
                        .orElse(null);


        // ===============================
        // Build UI Response (UNCHANGED)
        // ===============================
        List<PredictionUiResponseDto.PredictionItem> predictions =
                mlResponse.getPredictedRoles()
                        .entrySet()
                        .stream()
                        .map(entry -> new PredictionUiResponseDto.PredictionItem(
                                UUID.randomUUID().toString(),
                                entry.getKey(),
                                entry.getValue(),
                                Instant.now().toString(),
                                user.getEmail(),
                                buildExplanation(entry.getKey(), form)
                        ))
                        .toList();

        return new PredictionUiResponseDto(
                predictionHistoryId,
                predictions
        );
    }

    private List<String> buildExplanation(
            String role,
            EducationFormDto form
    ) {
        List<String> reasons = new ArrayList<>();

        reasons.add("Based on your degree in " + form.getDegree());
        reasons.add("Your specialization in " + form.getSpecialization()
                + " aligns with the role of " + role);

        if (form.getCgpa() != null && form.getCgpa() >= 7.5) {
            reasons.add("Strong academic performance (CGPA " + form.getCgpa() + ")");
        }

        if (form.getCertifications() != null && !form.getCertifications().isEmpty()) {
            reasons.add("Relevant skills and certifications strengthen this role match");
        }

        reasons.add("ML model confidence derived from similar successful profiles");

        return reasons;
    }
}
