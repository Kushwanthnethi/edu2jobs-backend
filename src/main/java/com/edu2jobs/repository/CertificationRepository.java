package com.edu2jobs.repository;

import com.edu2jobs.entity.Certification;
import com.edu2jobs.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CertificationRepository extends JpaRepository<Certification, Integer> {

    List<Certification> findByUser(User user);

    Page<Certification> findByUser(User user, Pageable pageable);
}
