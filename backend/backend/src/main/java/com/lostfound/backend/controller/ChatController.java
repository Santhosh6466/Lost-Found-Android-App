package com.lostfound.backend.controller;

import com.lostfound.backend.dto.SendMessageRequest;
import com.lostfound.backend.model.Message;
import com.lostfound.backend.service.ChatService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor

public class ChatController {

    private final ChatService chatService;

    @PostMapping("/send")
    public Message sendMessage(
            @RequestBody SendMessageRequest request
    ) {

        return chatService.sendMessage(request);
    }

    @GetMapping
    public List<Message> getConversation(

            @RequestParam String senderId,

            @RequestParam String receiverId
    ) {

        return chatService.getConversation(
                senderId,
                receiverId
        );
    }
}