package com.baobab.sdlc.data.repositories;

import com.baobab.sdlc.data.entities.Report;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IReportRepository extends JpaRepository<Report,Long> {

    List<Report>findAllByResident_Id(Long idResident);
}
