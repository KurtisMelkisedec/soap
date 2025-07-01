package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAppUserRepository extends JpaRepository<AppUser,Long>{

    AppUser findByLogin(String login);
}
