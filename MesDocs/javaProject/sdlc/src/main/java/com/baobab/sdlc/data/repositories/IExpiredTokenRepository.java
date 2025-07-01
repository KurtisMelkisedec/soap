package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.ExpiredToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IExpiredTokenRepository extends JpaRepository<ExpiredToken,Long> {

    ExpiredToken findByToken(String token);
}
