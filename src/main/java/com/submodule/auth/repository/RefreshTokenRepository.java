package com.submodule.auth.repository;

import com.submodule.auth.entity.RefreshToken;
import com.submodule.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByToken(String token);

    List<RefreshToken> findAllByUser(User user);

    void deleteByExpiresAtBefore(Instant now);

    List<RefreshToken> findByUserAndRevokedFalse(User user);
}
