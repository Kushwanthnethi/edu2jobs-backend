package com.edu2jobs.service;

import com.edu2jobs.entity.Certification;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.CertificationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CertificationService {

    private final CertificationRepository certificationRepository;

    public CertificationService(CertificationRepository certificationRepository) {
        this.certificationRepository = certificationRepository;
    }

    @Transactional(readOnly = true)
    public List<Certification> getCertificationsForUser(User user) {
        return certificationRepository.findByUser(user);
    }

    @Transactional(readOnly = true)
    public Page<Certification> getCertificationsForUser(User user, Pageable pageable) {
        return certificationRepository.findByUser(user, pageable);
    }

    public Certification addCertification(User user, Certification certification) {
        certification.setUser(user);
        return certificationRepository.save(certification);
    }

    public Certification updateCertification(User user, Integer certId, Certification updatedCert) {
        Certification existing = certificationRepository.findById(certId)
                .orElseThrow(() -> new RuntimeException("Certification not found"));

        if (!existing.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized to update this certification");
        }

        existing.setCertName(updatedCert.getCertName());
        existing.setIssuingOrganization(updatedCert.getIssuingOrganization());
        existing.setIssueDate(updatedCert.getIssueDate());

        return certificationRepository.save(existing);
    }

    public void deleteCertification(User user, Integer certId) {
        Certification existing = certificationRepository.findById(certId)
                .orElseThrow(() -> new RuntimeException("Certification not found"));

        if (!existing.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized to delete this certification");
        }

        certificationRepository.delete(existing);
    }
}
