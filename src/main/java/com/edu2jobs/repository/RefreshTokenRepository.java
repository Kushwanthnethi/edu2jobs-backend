package com.edu2jobs.repository;

import com.edu2jobs.entity.RefreshToken;
import com.edu2jobs.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByRefreshToken(String refreshToken);

    void deleteByUser(User user);
}
