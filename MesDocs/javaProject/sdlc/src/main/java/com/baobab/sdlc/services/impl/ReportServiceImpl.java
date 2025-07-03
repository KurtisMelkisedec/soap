package com.baobab.sdlc.services.impl;

import com.baobab.sdlc.data.entities.Report;
import com.baobab.sdlc.data.entities.Resident;
import com.baobab.sdlc.data.repositories.IReportRepository;
import com.baobab.sdlc.data.repositories.IResidentRepository;
import com.baobab.sdlc.services.IReportService;
import com.baobab.sdlc.web.dtos.ReportRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements IReportService {
    private final IReportRepository reportRepository;
    private final IResidentRepository residentRepository;
    @Override
    public Report save(ReportRequestDto report) {
        Resident resident=residentRepository.findById(report.getId()).get();
        Report report1=new Report();
        report1.setDate(LocalDate.now());
        report1.setDescription(report.getDescription());
        report1.setTitle(report.getTitle());
        return null;
    }

    @Override
    public List<Report> findAll() {
        return reportRepository.findAll();
    }

    @Override
    public List<Report> findMyReport(Long idUser) {
        return reportRepository.findAllByResident_Id(idUser);
    }
}
