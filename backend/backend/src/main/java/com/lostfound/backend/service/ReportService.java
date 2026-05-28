package com.lostfound.backend.service;

import com.lostfound.backend.dto.CreateReportRequest;
import com.lostfound.backend.model.Report;
import com.lostfound.backend.model.enums.ReportStatus;
import com.lostfound.backend.model.enums.ReportType;
import com.lostfound.backend.repository.ReportRepository;

import com.lostfound.backend.utils.AuthUtil;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ReportService {

    private final AuthUtil authUtil;

    private final ReportRepository reportRepository;

    public Report createReport(
            CreateReportRequest request
    ) {

        Report report = Report.builder()

                .title(request.getTitle())
                .description(request.getDescription())
                .privateDescription(
                        request.getPrivateDescription()
                )

                .category(request.getCategory())

                .type(request.getType())

                .status(ReportStatus.OPEN)

                .imageUrls(request.getImageUrls())

                .reportDate(request.getReportDate())

                .location(request.getLocation())

                .hideContact(request.getHideContact())

                .reportedBy(authUtil.getCurrentUser().getId())

                .createdAt(new Date())

                .build();

        return reportRepository.save(report);
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public List<Report> getReportsByType(
            ReportType type
    ) {
        return reportRepository.findByType(type);
    }

    public Report getReportById(String id) {

        return reportRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Report not found"));
    }
}