package com.lostfound.backend.repository;

import com.lostfound.backend.model.Message;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MessageRepository
        extends MongoRepository<Message, String> {

    List<Message> findBySenderIdAndReceiverId(
            String senderId,
            String receiverId
    );

    List<Message> findByReceiverIdAndSenderId(
            String receiverId,
            String senderId
    );
}