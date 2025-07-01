package com.baobab.sdlc.services;

import com.baobab.sdlc.data.entities.Report;
import com.baobab.sdlc.web.dtos.ReportRequestDto;

public interface IReportService {

    Report save(ReportRequestDto report);
}
