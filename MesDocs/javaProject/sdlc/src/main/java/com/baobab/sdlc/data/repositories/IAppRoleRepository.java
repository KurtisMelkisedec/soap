package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAppRoleRepository extends JpaRepository<AppRole,Long> {

    AppRole findByRoleName(String role);
}
