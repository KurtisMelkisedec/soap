package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IResidentRepository extends JpaRepository<Resident,Long> {
}
