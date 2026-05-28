package com.lostfound.backend.service;

import com.lostfound.backend.dto.CreateClaimRequest;
import com.lostfound.backend.model.Claim;
import com.lostfound.backend.model.Report;
import com.lostfound.backend.model.enums.ClaimStatus;
import com.lostfound.backend.model.enums.ReportStatus;
import com.lostfound.backend.repository.ClaimRepository;
import com.lostfound.backend.repository.ReportRepository;
import com.lostfound.backend.utils.AuthUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class ClaimService {

    private final AuthUtil authUtil;

    private final ClaimRepository claimRepository;

    private final ReportRepository reportRepository;

    public Claim createClaim(
            CreateClaimRequest request
    ) {

        Report report =
                reportRepository.findById(
                        request.getReportId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Report not found"
                        ));

        String currentUserId =
                authUtil.getCurrentUser().getId();

        // Cannot claim own report
        if (report.getReportedBy()
                .equals(currentUserId)) {

            throw new RuntimeException(
                    "Cannot claim your own report"
            );
        }

        // Already claimed
        if (report.getStatus()
                == ReportStatus.CLAIMED) {

            throw new RuntimeException(
                    "Report already claimed"
            );
        }

        // Cannot interact with returned report
        if (report.getStatus()
                == ReportStatus.RETURNED) {

            throw new RuntimeException(
                    "Report already returned"
            );
        }

        String secretCode =
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        Claim claim = Claim.builder()

                .reportId(
                        request.getReportId()
                )

                .ownerId(currentUserId)

                .founderId(
                        report.getReportedBy()
                )

                .proofText(
                        request.getProofText()
                )

                .proofImages(
                        request.getProofImages()
                )

                .secretCode(secretCode)

                .status(
                        ClaimStatus.PENDING
                )

                .createdAt(new Date())

                .build();

        report.setStatus(
                ReportStatus.CLAIMED
        );

        reportRepository.save(report);

        return claimRepository.save(claim);
    }

    public Claim approveClaim(String claimId) {

        Claim claim =
                claimRepository.findById(claimId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Claim not found"
                                ));

        claim.setStatus(
                ClaimStatus.APPROVED
        );

        return claimRepository.save(claim);
    }

    public Claim rejectClaim(String claimId) {

        Claim claim =
                claimRepository.findById(claimId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Claim not found"
                                ));

        claim.setStatus(
                ClaimStatus.REJECTED
        );

        Report report =
                reportRepository.findById(
                        claim.getReportId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Report not found"
                        ));

        report.setStatus(
                ReportStatus.OPEN
        );

        reportRepository.save(report);

        return claimRepository.save(claim);
    }

    public Claim handoverClaim(String claimId) {

        Claim claim =
                claimRepository.findById(claimId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Claim not found"
                                ));

        claim.setStatus(
                ClaimStatus.HANDED_OVER
        );

        Report report =
                reportRepository.findById(
                        claim.getReportId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Report not found"
                        ));

        report.setStatus(
                ReportStatus.RETURNED
        );

        reportRepository.save(report);

        return claimRepository.save(claim);
    }
}