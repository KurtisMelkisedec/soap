package com.baobab.sdlc.web.controllers.impl;

import com.baobab.sdlc.data.entities.ExpiredToken;
import com.baobab.sdlc.data.entities.Report;
import com.baobab.sdlc.services.IReportService;
import com.baobab.sdlc.web.controllers.IReportRestController;
import com.baobab.sdlc.web.dtos.RestResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReportRestController implements IReportRestController {
    private final IReportService reportService;
    @Override
    public ResponseEntity<?> findAll() {
        List<Report> reports= reportService.findAll();

        return new ResponseEntity<>(RestResponseDto.response(reports, HttpStatus.OK),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> findMyReport(Long id) {
        List<Report> reports= reportService.findMyReport(id);

        return new ResponseEntity<>(RestResponseDto.response(reports, HttpStatus.CREATED),HttpStatus.OK);
    }
}
