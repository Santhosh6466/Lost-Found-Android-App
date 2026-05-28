package com.lostfound.backend.model;

import com.lostfound.backend.model.enums.ClaimStatus;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "claims")

public class Claim {

    @Id
    private String id;

    private String reportId;


    private String ownerId;

    private String founderId;

    private String proofText;

    private List<String> proofImages;

    private String secretCode;

    private ClaimStatus status;

    private Date createdAt;
}