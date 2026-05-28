package com.lostfound.backend.controller;

import com.lostfound.backend.model.Claim;
import com.lostfound.backend.service.AdminService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor

public class AdminController {

    private final AdminService adminService;

    @GetMapping("/claims")
    public List<Claim> getPendingClaims() {

        return adminService.getPendingClaims();
    }

    @PutMapping("/claims/{id}/approve")
    public Claim approveClaim(
            @PathVariable String id
    ) {

        return adminService.approveClaim(id);
    }

    @PutMapping("/claims/{id}/reject")
    public Claim rejectClaim(
            @PathVariable String id
    ) {

        return adminService.rejectClaim(id);
    }
}