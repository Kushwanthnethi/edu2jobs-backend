package com.edu2jobs.dto.ml;

import java.util.List;
import java.util.Map;

public class MlPredictionRequestDto {

    private List<Map<String, Object>> educations;
    private List<Map<String, Object>> certifications;

    public List<Map<String, Object>> getEducations() {
        return educations;
    }

    public void setEducations(List<Map<String, Object>> educations) {
        this.educations = educations;
    }

    public List<Map<String, Object>> getCertifications() {
        return certifications;
    }

    public void setCertifications(List<Map<String, Object>> certifications) {
        this.certifications = certifications;
    }
}
