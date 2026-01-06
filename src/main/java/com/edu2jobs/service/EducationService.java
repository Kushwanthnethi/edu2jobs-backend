package com.edu2jobs.service;

import com.edu2jobs.entity.Education;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.EducationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EducationService {

    private final EducationRepository educationRepository;

    public EducationService(EducationRepository educationRepository) {
        this.educationRepository = educationRepository;
    }

    // =========================
    // GET EDUCATIONS (LIST)
    // =========================
    @Transactional(readOnly = true)
    public List<Education> getEducationsForUser(User user) {
        return educationRepository.findByUser(user);
    }

    // =========================
    // GET EDUCATIONS (PAGED)
    // =========================
    @Transactional(readOnly = true)
    public Page<Education> getEducationsForUser(User user, Pageable pageable) {
        return educationRepository.findByUser(user, pageable);
    }

    // =========================
    // ADD EDUCATION
    // =========================
    public Education addEducation(User user, Education education) {
        education.setUser(user);
        return educationRepository.save(education);
    }

    // =========================
    // UPDATE EDUCATION
    // =========================
    public Education updateEducation(
            User user,
            Integer educationId,
            Education updatedEducation
    ) {
        Education existing = educationRepository.findById(educationId)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        if (!existing.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized to update this education");
        }

        existing.setDegree(updatedEducation.getDegree());
        existing.setSpecialization(updatedEducation.getSpecialization());
        existing.setCgpa(updatedEducation.getCgpa());
        existing.setYearOfCompletion(updatedEducation.getYearOfCompletion());

        return educationRepository.save(existing);
    }

    // =========================
    // DELETE EDUCATION
    // =========================
    public void deleteEducation(User user, Integer educationId) {
        Education existing = educationRepository.findById(educationId)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        if (!existing.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized to delete this education");
        }

        educationRepository.delete(existing);
    }
}
