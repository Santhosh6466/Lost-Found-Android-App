package com.lostfound.backend.service;

import com.lostfound.backend.model.Notification;
import com.lostfound.backend.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor

public class NotificationService {

    private final NotificationRepository
            notificationRepository;

    public Notification createNotification(

            String userId,

            String title,

            String message,

            String relatedUserId,

            String relatedReportId
    ) {

        Notification notification =
                Notification.builder()

                        .userId(userId)

                        .title(title)

                        .message(message)

                        .relatedUserId(
                                relatedUserId
                        )

                        .relatedReportId(
                                relatedReportId
                        )

                        .isRead(false)

                        .createdAt(new Date())

                        .build();

        return notificationRepository.save(notification);
    }

    public List<Notification> getUserNotifications(
            String userId
    ) {

        return notificationRepository.findByUserId(userId);
    }

    public Notification markAsRead(String id) {

        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Notification not found"
                                ));

        notification.setIsRead(true);

        return notificationRepository.save(notification);
    }
}