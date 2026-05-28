package com.lostfound.backend.service;

import com.lostfound.backend.dto.SendMessageRequest;
import com.lostfound.backend.model.Message;
import com.lostfound.backend.repository.MessageRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ChatService {

    private final MessageRepository messageRepository;

    public Message sendMessage(
            SendMessageRequest request
    ) {

        Message message = Message.builder()

                .senderId(request.getSenderId())

                .receiverId(request.getReceiverId())

                .reportId(request.getReportId())

                .message(request.getMessage())

                .createdAt(new Date())

                .build();

        return messageRepository.save(message);
    }

    public List<Message> getConversation(
            String senderId,
            String receiverId
    ) {

        List<Message> sentMessages =
                messageRepository
                        .findBySenderIdAndReceiverId(
                                senderId,
                                receiverId
                        );

        List<Message> receivedMessages =
                messageRepository
                        .findByReceiverIdAndSenderId(
                                senderId,
                                receiverId
                        );

        List<Message> allMessages =
                new ArrayList<>();

        allMessages.addAll(sentMessages);

        allMessages.addAll(receivedMessages);

        return allMessages;
    }
}