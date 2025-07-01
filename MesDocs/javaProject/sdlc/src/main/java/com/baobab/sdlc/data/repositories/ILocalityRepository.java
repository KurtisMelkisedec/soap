package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.Locality;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ILocalityRepository extends JpaRepository<Locality,Locality> {

    Locality findByName(String name);
}
