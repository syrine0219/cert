package com.exemple.Cert.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import com.exemple.Cert.Entites.PasswordResetToken;

import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
}
