package com.lostfound.backend.model;

import lombok.*;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "messages")

public class Message {

    @Id
    private String id;

    private String senderId;

    private String receiverId;

    private String reportId;

    private String message;

    private Date createdAt;
}