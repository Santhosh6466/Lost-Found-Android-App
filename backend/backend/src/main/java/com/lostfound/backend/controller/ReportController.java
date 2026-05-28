package com.lostfound.backend.controller;

import com.lostfound.backend.dto.CreateReportRequest;
import com.lostfound.backend.model.Report;
import com.lostfound.backend.model.enums.ReportType;
import com.lostfound.backend.service.ReportService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor

public class ReportController {

    private final ReportService reportService;

    @PostMapping
    public Report createReport(
            @RequestBody CreateReportRequest request
    ) {

        return reportService.createReport(request);
    }

    @GetMapping
    public List<Report> getAllReports(
            @RequestParam(required = false)
            ReportType type
    ) {

        if (type != null) {
            return reportService.getReportsByType(type);
        }

        return reportService.getAllReports();
    }

    @GetMapping("/{id}")
    public Report getReportById(
            @PathVariable String id
    ) {

        return reportService.getReportById(id);
    }
}