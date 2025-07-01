package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.Elected;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IElectedRepository extends JpaRepository<Elected,Long> {
}
