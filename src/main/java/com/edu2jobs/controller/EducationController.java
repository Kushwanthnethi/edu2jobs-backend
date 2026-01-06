package com.edu2jobs.controller;

import com.edu2jobs.dto.ui.EducationFormDto;
import com.edu2jobs.dto.ui.EducationResponseDto;
import com.edu2jobs.entity.Education;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.UserRepository;
import com.edu2jobs.service.EducationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/education")
public class EducationController {

    private final EducationService educationService;
    private final UserRepository userRepository;

    public EducationController(
            EducationService educationService,
            UserRepository userRepository
    ) {
        this.educationService = educationService;
        this.userRepository = userRepository;
    }

    // =========================
    // ADD EDUCATION
    // =========================
    @PostMapping
    public ResponseEntity<EducationResponseDto> addEducation(
            @RequestBody EducationFormDto dto,
            Authentication authentication
    ) {
        // 🔐 Get authenticated user
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🧠 Build entity
        Education education = new Education();
        education.setUser(user);
        education.setDegree(dto.getDegree());
        education.setSpecialization(dto.getSpecialization());
        education.setCgpa(BigDecimal.valueOf(dto.getCgpa()));
        education.setYearOfCompletion(dto.getYearOfCompletion());
        education.setCreatedAt(LocalDateTime.now());

        // 💾 Save
        Education saved = educationService.addEducation(user, education);

        // 🎯 DTO response (NO ENTITY LEAK)
        EducationResponseDto response = new EducationResponseDto();
        response.setEducationId(saved.getEducationId());
        response.setDegree(saved.getDegree());
        response.setSpecialization(saved.getSpecialization());
        response.setCgpa(saved.getCgpa());
        response.setYearOfCompletion(saved.getYearOfCompletion());
        response.setCreatedAt(saved.getCreatedAt());

        return ResponseEntity.ok(response);
    }
}
