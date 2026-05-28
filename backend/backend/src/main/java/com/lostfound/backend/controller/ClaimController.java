package com.lostfound.backend.controller;

import com.lostfound.backend.dto.CreateClaimRequest;
import com.lostfound.backend.model.Claim;
import com.lostfound.backend.service.ClaimService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/claims")
@RequiredArgsConstructor

public class ClaimController {

    private final ClaimService claimService;

    @PostMapping
    public Claim createClaim(
            @RequestBody CreateClaimRequest request
    ) {

        return claimService.createClaim(request);
    }


    @PutMapping("/{id}/handover")
    public Claim handoverClaim(
            @PathVariable String id
    ) {

        return claimService.handoverClaim(id);
    }
}