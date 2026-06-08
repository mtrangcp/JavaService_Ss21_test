package com.example.base_spring_boot.models.services;

import com.example.base_spring_boot.models.entities.RefreshToken;

public interface IRefreshTokenService {
    RefreshToken createRefreshToken(Long userId);
    RefreshToken verifyExpiration(RefreshToken token);
    void deleteByUserId(Long userId);
}
