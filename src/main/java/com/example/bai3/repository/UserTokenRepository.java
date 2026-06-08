package com.example.bai3.repository;

import com.example.bai3.model.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    Optional<UserToken> findByRefreshTokenValue(String refreshTokenValue);

    Optional<UserToken> findByUsername(String username);

    @Modifying
    @Query("""
            update UserToken userToken
            set userToken.isRevoked = true
            where userToken.username = :username
            """)
    void revokeAllTokenByUsername(@Param("username") String username);
}
