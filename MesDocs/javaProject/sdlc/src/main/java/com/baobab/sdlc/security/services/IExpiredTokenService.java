package com.baobab.sdlc.security.services;

import com.baobab.sdlc.data.entities.ExpiredToken;

public interface IExpiredTokenService {

    ExpiredToken blacklistToken(String token);

    Boolean isTokenExpired(String token);
}
