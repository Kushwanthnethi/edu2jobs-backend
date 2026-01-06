package com.edu2jobs.repository;

import com.edu2jobs.entity.Education;
import com.edu2jobs.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education, Integer> {

    List<Education> findByUser(User user);

    Page<Education> findByUser(User user, Pageable pageable);
}
