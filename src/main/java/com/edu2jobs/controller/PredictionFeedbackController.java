package com.edu2jobs.controller;

import com.edu2jobs.dto.ui.PredictionFeedbackRequestDto;
import com.edu2jobs.entity.User;
import com.edu2jobs.service.PredictionFeedbackService;
import com.edu2jobs.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/predictions")
@CrossOrigin(origins = "http://localhost:3000")
public class PredictionFeedbackController {

    private final PredictionFeedbackService feedbackService;
    private final UserService userService;

    public PredictionFeedbackController(
            PredictionFeedbackService feedbackService,
            UserService userService
    ) {
        this.feedbackService = feedbackService;
        this.userService = userService;
    }

    @PostMapping("/feedback")
    public ResponseEntity<Void> submitFeedback(
            @RequestBody PredictionFeedbackRequestDto request,
            Authentication authentication
    ) {
        // ✅ Get logged-in user email from JWT
        String email = authentication.getName();

        // ✅ Fetch User safely
        User user = userService.getCurrentUserProfile(email);

        // ✅ Submit feedback with correct userId
        feedbackService.submitFeedback(request, user.getUserId());

        return ResponseEntity.ok().build();
    }
}
