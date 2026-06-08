package com.example.bai3.service;

import com.example.bai3.model.dto.request.AuthRequest;
import com.example.bai3.model.dto.response.JWTResponse;
import com.example.bai3.model.entity.AppUser;
import com.example.bai3.model.entity.Role;
import com.example.bai3.model.entity.UserToken;
import com.example.bai3.repository.AppUserRepository;
import com.example.bai3.repository.UserTokenRepository;
import com.example.bai3.security.jwt.JWTProvider;
import com.example.bai3.security.principal.AppUserPrincipal;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AppUserRepository appUserRepository;
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jWTProvider;
    private final UserTokenService userTokenService;
    private final PasswordEncoder passwordEncoder;
    private final UserTokenRepository userTokenRepository;

    public AppUser register(AuthRequest authRequest) {
        AppUser appUser = AppUser.builder()
                .username(authRequest.getUsername())
                .password(passwordEncoder.encode(authRequest.getPassword()))
                .role(Set.of(Role.builder().id(1L).build()))
                .isActive(true)
                .build();
        return appUserRepository.save(appUser);
    }

    public JWTResponse login(AuthRequest authRequest) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                authRequest.getUsername(),
                authRequest.getPassword()
        );
        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        String accessToken = jWTProvider.generateToken(authRequest.getUsername());
        UserToken refreshToken = userTokenService.generateTokenSession(authRequest.getUsername());
        return JWTResponse.builder().accessToken(accessToken).refreshToken(refreshToken.getRefreshTokenValue()).build();
    }

    @Transactional
    public void logout() {
        AppUserPrincipal appUserPrincipal = (AppUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = appUserPrincipal.getUsername();
        userTokenRepository.revokeAllTokenByUsername(username);
    }
}
