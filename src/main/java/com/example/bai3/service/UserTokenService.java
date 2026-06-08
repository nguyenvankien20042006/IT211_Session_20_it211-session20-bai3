package com.example.bai3.service;

import com.example.bai3.model.dto.response.JWTResponse;
import com.example.bai3.model.entity.UserToken;
import com.example.bai3.repository.UserTokenRepository;
import com.example.bai3.security.jwt.JWTProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserTokenService {
    @Value("${jwt.refresh-expiration}")
    private Long refreshExpiration;
    private final UserTokenRepository userTokenRepository;
    private final JWTProvider jWTProvider;

    public UserToken generateTokenSession(String username) {
        UserToken userToken = UserToken.builder()
                .refreshTokenValue(UUID.randomUUID().toString())
                .username(username)
                .isExpired(new Date(new Date().getTime() + refreshExpiration))
                .isRevoked(false)
                .build();
        return userTokenRepository.save(userToken);
    }

    public UserToken getTokenSession(String token) {
        return userTokenRepository.findByRefreshTokenValue(token).orElseThrow(() -> new RuntimeException("Token not found"));
    }

    public boolean verifyToken(String token) {
        UserToken userToken = getTokenSession(token);
        if (userToken.getIsRevoked() || userToken.getIsExpired().before(new Date())) {
            return false;
        }
        return true;
    }

    public UserToken revokeToken(String token) {
        UserToken userToken = getTokenSession(token);
        return userTokenRepository.save(userToken);
    }

    public JWTResponse refreshToken(String token) {
        UserToken userToken = getTokenSession(token);
        if (!verifyToken(token)) {
            throw new RuntimeException("Invalid refresh token");
        }
        String newToken = jWTProvider.generateToken(userToken.getUsername());
        return JWTResponse.builder().accessToken(newToken).refreshToken(token).build();
    }
}
