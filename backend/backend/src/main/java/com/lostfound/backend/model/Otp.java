package com.lostfound.backend.model;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "otps")

public class Otp {

    @Id
    private String id;

    private String email;

    private String otp;

    private Date createdAt;
}