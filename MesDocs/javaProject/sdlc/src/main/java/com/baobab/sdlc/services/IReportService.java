package com.baobab.sdlc.services;

import com.baobab.sdlc.data.entities.Report;
import com.baobab.sdlc.web.dtos.ReportRequestDto;

import java.util.List;

public interface IReportService {

    Report save(ReportRequestDto report);

    List<Report>findAll();

    List<Report>findMyReport(Long idUser);
}
