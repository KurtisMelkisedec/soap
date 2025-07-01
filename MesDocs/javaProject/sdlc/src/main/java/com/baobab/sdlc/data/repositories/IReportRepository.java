package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IReportRepository extends JpaRepository<Report,Long> {
}
