package com.baobab.sdlc.security.services.impl;

import com.baobab.sdlc.data.entities.ExpiredToken;
import com.baobab.sdlc.data.repositories.IExpiredTokenRepository;
import com.baobab.sdlc.security.services.IExpiredTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExpiredTokenServiceImpl implements IExpiredTokenService {
    private final IExpiredTokenRepository expiredTokenRepository;

    @Override
    public ExpiredToken blacklistToken(String token) {
        ExpiredToken expiredToken = new ExpiredToken();
        expiredToken.setToken(token);
        return expiredTokenRepository.save(expiredToken);
    }

    @Override
    public Boolean isTokenExpired(String token) {
        return expiredTokenRepository.findByToken(token) != null;
    }
}
