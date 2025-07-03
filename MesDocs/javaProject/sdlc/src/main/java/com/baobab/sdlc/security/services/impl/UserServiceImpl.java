package com.baobab.sdlc.security.services.impl;

import com.baobab.sdlc.data.entities.AppUser;
import com.baobab.sdlc.data.repositories.IAppUserRepository;
import com.baobab.sdlc.security.services.IExpiredTokenService;
import com.baobab.sdlc.security.services.IJwtService;
import com.baobab.sdlc.security.services.IUserService;
import com.baobab.sdlc.web.dtos.LoginRequestDto;
import com.baobab.sdlc.web.dtos.TokenResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {
    private final AuthenticationManager authenticationManager;
    private final IJwtService jwtService;
    private final IExpiredTokenService expiredTokenService;

    private final IAppUserRepository userRepository;
    @Override
    public AppUser findUserByLogin(String email) {
        return userRepository.findByLogin(email);
    }

    @Override
    public TokenResponseDto login(LoginRequestDto user) {
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getLogin(),user.getPassword())
        );
        if (authentication.isAuthenticated()){
            String token=jwtService.createToken(user.getLogin());
            if (!expiredTokenService.isTokenExpired(token)){
                AppUser user1=findUserByLogin(user.getLogin());
                return TokenResponseDto.builder()
                        .login(user.getLogin())
                        .token(token)
                        .roles(authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                        .username(user1.getFullName())
                        .build();
            }

        }
        return null;

    }

    @Override
    public List<AppUser> findAll() {
        return userRepository.findAll();
    }
}
